"use strict";
/**
 * Cloud Functions for Smart Public Toilet Management System
 *
 * Functions:
 * 1. onAlertCreated — sends FCM notification when a new alert is created
 * 2. onToiletStatusChanged — sends FCM notification on status change to RED
 * 3. escalateUnacknowledgedAlerts — scheduled function to escalate alerts
 * 4. calculateDailyReport — scheduled function for daily report generation
 */
Object.defineProperty(exports, "__esModule", { value: true });
exports.calculateDailyReport = exports.escalateUnacknowledgedAlerts = exports.onToiletStatusChanged = exports.onAlertCreated = void 0;
const functions = require("firebase-functions");
const admin = require("firebase-admin");
admin.initializeApp();
const db = admin.firestore();
const messaging = admin.messaging();
/**
 * Helper: Send FCM notification to a topic using the modern send() API.
 */
async function sendToTopic(topic, notification, data) {
    await messaging.send({
        topic,
        notification,
        data,
    });
}
/**
 * Helper: Send FCM notification to a specific device token using the modern send() API.
 */
async function sendToToken(token, notification, data) {
    try {
        await messaging.send({
            token,
            notification,
            data,
        });
    }
    catch (error) {
        // Token may be invalid/expired — log and continue
        if (error.code === "messaging/registration-token-not-registered" ||
            error.code === "messaging/invalid-registration-token") {
            functions.logger.warn(`Invalid FCM token: ${token}`);
        }
        else {
            throw error;
        }
    }
}
// ============================================================
// 1. Alert Created — Send push notification to supervisor/staff
// ============================================================
exports.onAlertCreated = functions.firestore
    .document("alerts/{alertId}")
    .onCreate(async (snapshot, context) => {
    const alert = snapshot.data();
    if (!alert)
        return;
    const toiletId = alert.toiletId;
    const alertType = alert.type;
    const severity = alert.severity;
    const description = alert.description;
    // Get the toilet info
    const toiletDoc = await db.collection("toilets").doc(toiletId).get();
    const toilet = toiletDoc.data();
    const toiletName = (toilet === null || toilet === void 0 ? void 0 : toilet.name) || toiletId;
    const notification = {
        title: `⚠️ ${severity} Alert: ${toiletName}`,
        body: description,
    };
    const data = {
        toiletId: toiletId,
        alertType: alertType,
        severity: severity,
        alertId: context.params.alertId,
    };
    try {
        if (severity === "CRITICAL" || severity === "HIGH") {
            // Send to all supervisors and admins
            await sendToTopic("supervisor_alerts", notification, data);
            await sendToTopic("admin_alerts", notification, data);
        }
        // Send to assigned staff
        if (toilet === null || toilet === void 0 ? void 0 : toilet.assignedStaff) {
            for (const staffId of toilet.assignedStaff) {
                const staffDoc = await db.collection("users").doc(staffId).get();
                const staffData = staffDoc.data();
                if (staffData === null || staffData === void 0 ? void 0 : staffData.fcmToken) {
                    await sendToToken(staffData.fcmToken, notification, data);
                }
            }
        }
        functions.logger.info(`Alert notification sent for ${toiletName}`, {
            alertId: context.params.alertId,
            severity,
        });
    }
    catch (error) {
        functions.logger.error("Error sending alert notification:", error);
    }
});
// ============================================================
// 2. Toilet Status Changed — Notify on RED status
// ============================================================
exports.onToiletStatusChanged = functions.firestore
    .document("toilets/{toiletId}")
    .onUpdate(async (change, context) => {
    const before = change.before.data();
    const after = change.after.data();
    if (!before || !after)
        return;
    const oldStatus = before.status;
    const newStatus = after.status;
    // Only notify when status changes to RED
    if (oldStatus === newStatus || newStatus !== "RED")
        return;
    const toiletName = after.name;
    const hygieneScore = after.currentHygieneScore;
    const notification = {
        title: `🔴 Critical: ${toiletName}`,
        body: `Hygiene score dropped to ${hygieneScore}%. Immediate cleaning required.`,
    };
    const data = {
        toiletId: context.params.toiletId,
        alertType: "STATUS_RED",
        severity: "CRITICAL",
    };
    try {
        await sendToTopic("supervisor_alerts", notification, data);
        await sendToTopic("admin_alerts", notification, data);
        // Notify assigned staff
        if (after.assignedStaff) {
            for (const staffId of after.assignedStaff) {
                const staffDoc = await db.collection("users").doc(staffId).get();
                const staffData = staffDoc.data();
                if (staffData === null || staffData === void 0 ? void 0 : staffData.fcmToken) {
                    await sendToToken(staffData.fcmToken, notification, data);
                }
            }
        }
        functions.logger.info(`RED status notification sent for ${toiletName}`);
    }
    catch (error) {
        functions.logger.error("Error sending status notification:", error);
    }
});
// ============================================================
// 3. Escalate Unacknowledged Alerts (runs every 15 minutes)
// ============================================================
exports.escalateUnacknowledgedAlerts = functions.pubsub
    .schedule("every 15 minutes")
    .onRun(async () => {
    const fifteenMinutesAgo = admin.firestore.Timestamp.fromMillis(Date.now() - 15 * 60 * 1000);
    const thirtyMinutesAgo = admin.firestore.Timestamp.fromMillis(Date.now() - 30 * 60 * 1000);
    try {
        // Level 1 escalation: OPEN alerts older than 15 minutes
        const level1Alerts = await db
            .collection("alerts")
            .where("status", "==", "OPEN")
            .where("createdAt", "<", fifteenMinutesAgo)
            .where("escalationLevel", "==", 0)
            .get();
        for (const doc of level1Alerts.docs) {
            await doc.ref.update({
                escalationLevel: 1,
                status: "ESCALATED",
                escalatedAt: admin.firestore.FieldValue.serverTimestamp(),
            });
            const alert = doc.data();
            const notification = {
                title: `⬆️ Escalated: ${alert.toiletName || alert.toiletId}`,
                body: `Alert has been unacknowledged for 15+ minutes. Escalating to supervisor.`,
            };
            const data = {
                toiletId: alert.toiletId,
                alertType: "ESCALATION",
                severity: "HIGH",
                alertId: doc.id,
            };
            await sendToTopic("supervisor_alerts", notification, data);
        }
        // Level 2 escalation: Still ESCALATED after 30 minutes
        const level2Alerts = await db
            .collection("alerts")
            .where("status", "==", "ESCALATED")
            .where("createdAt", "<", thirtyMinutesAgo)
            .where("escalationLevel", "==", 1)
            .get();
        for (const doc of level2Alerts.docs) {
            await doc.ref.update({
                escalationLevel: 2,
                escalatedAt: admin.firestore.FieldValue.serverTimestamp(),
            });
            const alert = doc.data();
            const notification = {
                title: `🚨 Critical Escalation: ${alert.toiletName || alert.toiletId}`,
                body: `Alert unresolved for 30+ minutes. Admin attention required.`,
            };
            const data = {
                toiletId: alert.toiletId,
                alertType: "CRITICAL_ESCALATION",
                severity: "CRITICAL",
                alertId: doc.id,
            };
            await sendToTopic("admin_alerts", notification, data);
        }
        functions.logger.info(`Escalation check complete. L1: ${level1Alerts.size}, L2: ${level2Alerts.size}`);
    }
    catch (error) {
        functions.logger.error("Error in escalation function:", error);
    }
});
// ============================================================
// 4. Daily Report Generation (runs every day at midnight)
// ============================================================
exports.calculateDailyReport = functions.pubsub
    .schedule("every day 00:00")
    .timeZone("Asia/Kolkata")
    .onRun(async () => {
    const startOfDay = new Date();
    startOfDay.setHours(0, 0, 0, 0);
    const startTimestamp = admin.firestore.Timestamp.fromDate(startOfDay);
    const endOfDay = new Date();
    endOfDay.setHours(23, 59, 59, 999);
    try {
        // Get all toilets
        const toiletsSnapshot = await db.collection("toilets").get();
        const toilets = toiletsSnapshot.docs.map((doc) => (Object.assign({ id: doc.id }, doc.data())));
        // Get today's cleaning logs
        const cleaningLogsSnapshot = await db
            .collection("cleaning_logs")
            .where("cleanedAt", ">=", startTimestamp)
            .get();
        // Get today's alerts
        const alertsSnapshot = await db
            .collection("alerts")
            .where("createdAt", ">=", startTimestamp)
            .get();
        // Calculate metrics
        const totalCleanings = cleaningLogsSnapshot.size;
        const alertsRaised = alertsSnapshot.size;
        const alertsResolved = alertsSnapshot.docs.filter((d) => d.data().status === "RESOLVED").length;
        const avgHygieneScore = toilets.length > 0
            ? Math.round(toilets.reduce((sum, t) => sum + (t.currentHygieneScore || 0), 0) / toilets.length * 100) / 100
            : 0;
        // Calculate avg response time for resolved alerts
        let totalResponseTime = 0;
        let resolvedCount = 0;
        for (const doc of alertsSnapshot.docs) {
            const data = doc.data();
            if (data.status === "RESOLVED" && data.resolvedAt && data.createdAt) {
                const created = data.createdAt.toMillis();
                const resolved = data.resolvedAt.toMillis();
                totalResponseTime += (resolved - created) / 60000; // minutes
                resolvedCount++;
            }
        }
        const avgResponseTime = resolvedCount > 0
            ? Math.round((totalResponseTime / resolvedCount) * 100) / 100
            : 0;
        const complianceRate = alertsRaised > 0
            ? Math.round((alertsResolved / alertsRaised) * 10000) / 100
            : 100;
        // Build per-toilet breakdown (matches Kotlin ToiletMetrics field names)
        const toiletBreakdown = toilets.map((t) => {
            const toiletCleaningLogs = cleaningLogsSnapshot.docs.filter((d) => d.data().toiletId === t.id);
            const toiletAlertDocs = alertsSnapshot.docs.filter((d) => d.data().toiletId === t.id);
            // Per-toilet avg response time
            let toiletResponseTime = 0;
            let toiletResolvedCount = 0;
            for (const alertDoc of toiletAlertDocs) {
                const ad = alertDoc.data();
                if (ad.status === "RESOLVED" && ad.resolvedAt && ad.createdAt) {
                    toiletResponseTime +=
                        (ad.resolvedAt.toMillis() - ad.createdAt.toMillis()) / 60000;
                    toiletResolvedCount++;
                }
            }
            return {
                toiletId: t.id,
                toiletName: t.name || t.id,
                cleaningCount: toiletCleaningLogs.length,
                avgHygieneScore: t.currentHygieneScore || 0,
                alertCount: toiletAlertDocs.length,
                avgResponseTimeMinutes: toiletResolvedCount > 0
                    ? Math.round((toiletResponseTime / toiletResolvedCount) * 100) /
                        100
                    : 0,
                totalUsage: t.usageCountToday || 0,
            };
        });
        const reportId = `daily_${startOfDay.toISOString().split("T")[0]}`;
        // Save daily report — flat field structure matching Kotlin ReportRepositoryImpl
        const report = {
            type: "DAILY",
            zone: null,
            generatedBy: "system",
            periodStart: startTimestamp,
            periodEnd: admin.firestore.Timestamp.fromDate(endOfDay),
            totalCleanings,
            avgHygieneScore,
            alertsRaised,
            alertsResolved,
            avgResponseTime,
            complianceRate,
            toiletBreakdown,
            createdAt: admin.firestore.FieldValue.serverTimestamp(),
            status: "READY",
        };
        await db.collection("reports").doc(reportId).set(report);
        functions.logger.info("Daily report generated successfully", {
            reportId,
            totalCleanings,
            alertsRaised,
            avgHygieneScore,
        });
    }
    catch (error) {
        functions.logger.error("Error generating daily report:", error);
    }
});
//# sourceMappingURL=index.js.map