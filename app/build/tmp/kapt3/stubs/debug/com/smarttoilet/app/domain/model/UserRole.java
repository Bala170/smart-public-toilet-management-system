package com.smarttoilet.app.domain.model;

/**
 * Enum representing the three user roles in the system.
 * Each role has different access levels and dashboard views.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/smarttoilet/app/domain/model/UserRole;", "", "(Ljava/lang/String;I)V", "STAFF", "SUPERVISOR", "ADMIN", "app_debug"})
public enum UserRole {
    /*public static final*/ STAFF /* = new STAFF() */,
    /*public static final*/ SUPERVISOR /* = new SUPERVISOR() */,
    /*public static final*/ ADMIN /* = new ADMIN() */;
    
    UserRole() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.smarttoilet.app.domain.model.UserRole> getEntries() {
        return null;
    }
}