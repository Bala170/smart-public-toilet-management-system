package com.smarttoilet.app.data.remote.dto;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.PropertyName;

/**
 * Firestore DTO for Toilet documents.
 * Contains both toilet metadata and real-time sensor readings.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b>\b\u0086\b\u0018\u00002\u00020\u0001B\u00b1\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0018J\t\u0010>\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012H\u00c6\u0003J\t\u0010B\u001a\u00020\u0003H\u00c6\u0003J\t\u0010C\u001a\u00020\u0015H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\t\u0010F\u001a\u00020\u0003H\u00c6\u0003J\t\u0010G\u001a\u00020\u0003H\u00c6\u0003J\t\u0010H\u001a\u00020\u0003H\u00c6\u0003J\t\u0010I\u001a\u00020\bH\u00c6\u0003J\t\u0010J\u001a\u00020\bH\u00c6\u0003J\t\u0010K\u001a\u00020\u000bH\u00c6\u0003J\t\u0010L\u001a\u00020\u000bH\u00c6\u0003J\t\u0010M\u001a\u00020\u000bH\u00c6\u0003J\u00b5\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010O\u001a\u00020\u00152\b\u0010P\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010Q\u001a\u00020\bH\u00d6\u0001J\t\u0010R\u001a\u00020\u0003H\u00d6\u0001R$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00128\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\u0007\u001a\u00020\b8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010\u0014\u001a\u00020\u00158\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\'\"\u0004\b(\u0010)R \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001e\"\u0004\b+\u0010 R\u001e\u0010\u0010\u001a\u00020\u00038\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010-R\u001e\u0010\n\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b1\u0010&\"\u0004\b2\u00103R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010-R\u001e\u0010\u0013\u001a\u00020\u00038\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b5\u0010-\"\u0004\b6\u0010/R\u0011\u0010\r\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010-R \u0010\u0017\u001a\u0004\u0018\u00010\u000f8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001e\"\u0004\b:\u0010 R\u001e\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010-\u00a8\u0006S"}, d2 = {"Lcom/smarttoilet/app/data/remote/dto/ToiletDto;", "", "toiletId", "", "name", "zone", "status", "currentHygieneScore", "", "usageCountToday", "odorPpm", "", "humidity", "temperature", "lastCleanedAt", "Lcom/google/firebase/Timestamp;", "lastCleanedBy", "assignedStaff", "", "supervisorId", "isActive", "", "createdAt", "updatedAt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIDDDLcom/google/firebase/Timestamp;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZLcom/google/firebase/Timestamp;Lcom/google/firebase/Timestamp;)V", "getAssignedStaff", "()Ljava/util/List;", "setAssignedStaff", "(Ljava/util/List;)V", "getCreatedAt", "()Lcom/google/firebase/Timestamp;", "setCreatedAt", "(Lcom/google/firebase/Timestamp;)V", "getCurrentHygieneScore", "()I", "setCurrentHygieneScore", "(I)V", "getHumidity", "()D", "()Z", "setActive", "(Z)V", "getLastCleanedAt", "setLastCleanedAt", "getLastCleanedBy", "()Ljava/lang/String;", "setLastCleanedBy", "(Ljava/lang/String;)V", "getName", "getOdorPpm", "setOdorPpm", "(D)V", "getStatus", "getSupervisorId", "setSupervisorId", "getTemperature", "getToiletId", "getUpdatedAt", "setUpdatedAt", "getUsageCountToday", "setUsageCountToday", "getZone", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class ToiletDto {
    @com.google.firebase.firestore.DocumentId()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String toiletId = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String name = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String zone = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String status = null;
    private int currentHygieneScore;
    private int usageCountToday;
    private double odorPpm;
    private final double humidity = 0.0;
    private final double temperature = 0.0;
    @org.jetbrains.annotations.Nullable()
    private com.google.firebase.Timestamp lastCleanedAt;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String lastCleanedBy;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<java.lang.String> assignedStaff;
    @org.jetbrains.annotations.NotNull()
    private java.lang.String supervisorId;
    private boolean isActive;
    @org.jetbrains.annotations.Nullable()
    private com.google.firebase.Timestamp createdAt;
    @org.jetbrains.annotations.Nullable()
    private com.google.firebase.Timestamp updatedAt;
    
    public ToiletDto(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String status, int currentHygieneScore, int usageCountToday, double odorPpm, double humidity, double temperature, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp lastCleanedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String lastCleanedBy, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> assignedStaff, @org.jetbrains.annotations.NotNull()
    java.lang.String supervisorId, boolean isActive, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp createdAt, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp updatedAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getToiletId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getZone() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStatus() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "currentHygieneScore")
    public final int getCurrentHygieneScore() {
        return 0;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "currentHygieneScore")
    public final void setCurrentHygieneScore(int p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "usageCountToday")
    public final int getUsageCountToday() {
        return 0;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "usageCountToday")
    public final void setUsageCountToday(int p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "odorPpm")
    public final double getOdorPpm() {
        return 0.0;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "odorPpm")
    public final void setOdorPpm(double p0) {
    }
    
    public final double getHumidity() {
        return 0.0;
    }
    
    public final double getTemperature() {
        return 0.0;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "lastCleanedAt")
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp getLastCleanedAt() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "lastCleanedAt")
    public final void setLastCleanedAt(@org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "lastCleanedBy")
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLastCleanedBy() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "lastCleanedBy")
    public final void setLastCleanedBy(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "assignedStaff")
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getAssignedStaff() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "assignedStaff")
    public final void setAssignedStaff(@org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "supervisorId")
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSupervisorId() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "supervisorId")
    public final void setSupervisorId(@org.jetbrains.annotations.NotNull()
    java.lang.String p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "isActive")
    public final boolean isActive() {
        return false;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "isActive")
    public final void setActive(boolean p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "createdAt")
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp getCreatedAt() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "createdAt")
    public final void setCreatedAt(@org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp p0) {
    }
    
    @com.google.firebase.firestore.PropertyName(value = "updatedAt")
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp getUpdatedAt() {
        return null;
    }
    
    @com.google.firebase.firestore.PropertyName(value = "updatedAt")
    public final void setUpdatedAt(@org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp p0) {
    }
    
    public ToiletDto() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component13() {
        return null;
    }
    
    public final boolean component14() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.google.firebase.Timestamp component16() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final double component7() {
        return 0.0;
    }
    
    public final double component8() {
        return 0.0;
    }
    
    public final double component9() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.smarttoilet.app.data.remote.dto.ToiletDto copy(@org.jetbrains.annotations.NotNull()
    java.lang.String toiletId, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String zone, @org.jetbrains.annotations.NotNull()
    java.lang.String status, int currentHygieneScore, int usageCountToday, double odorPpm, double humidity, double temperature, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp lastCleanedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String lastCleanedBy, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> assignedStaff, @org.jetbrains.annotations.NotNull()
    java.lang.String supervisorId, boolean isActive, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp createdAt, @org.jetbrains.annotations.Nullable()
    com.google.firebase.Timestamp updatedAt) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}