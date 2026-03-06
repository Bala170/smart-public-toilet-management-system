package com.smarttoilet.app.domain.model;

/**
 * Type of alert indicating what triggered it.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Lcom/smarttoilet/app/domain/model/AlertType;", "", "(Ljava/lang/String;I)V", "HYGIENE_LOW", "ODOR_HIGH", "USAGE_HIGH", "HUMIDITY_HIGH", "MAINTENANCE", "EMERGENCY", "app_debug"})
public enum AlertType {
    /*public static final*/ HYGIENE_LOW /* = new HYGIENE_LOW() */,
    /*public static final*/ ODOR_HIGH /* = new ODOR_HIGH() */,
    /*public static final*/ USAGE_HIGH /* = new USAGE_HIGH() */,
    /*public static final*/ HUMIDITY_HIGH /* = new HUMIDITY_HIGH() */,
    /*public static final*/ MAINTENANCE /* = new MAINTENANCE() */,
    /*public static final*/ EMERGENCY /* = new EMERGENCY() */;
    
    AlertType() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.smarttoilet.app.domain.model.AlertType> getEntries() {
        return null;
    }
}