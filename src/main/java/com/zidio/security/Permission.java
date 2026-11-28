package com.zidio.security;

public enum Permission {
    // Authentication
    LOGIN,
    LOGOUT,

    // User
    CREATE_USER,
    UPDATE_USER,
    DELETE_USER,
    VIEW_USER,

    // Customer
    CREATE_CUSTOMER,
    UPDATE_CUSTOMER,
    VIEW_CUSTOMER,
    DELETE_CUSTOMER,

    // Site
    CREATE_SITE,
    UPDATE_SITE,
    VIEW_SITE,
    DELETE_SITE,

    // Work Order
    CREATE_WO,
    UPDATE_WO,
    VIEW_WO,
    ASSIGN_WO,
    CANCEL_WO,
    CLOSE_WO,
    DELETE_WO,

    // Parts
    ADD_PARTS,
    UPDATE_PARTS,
    VIEW_PARTS,
    USE_PARTS,
    DELETE_PARTS,

    // Time Logs
    ADD_TIME_LOGS,
    VIEW_TIME_LOGS,

    // Dashboard / Records
    VIEW_DASHBOARD,
    VIEW_RECORD,

    // Notification
    SEND_NOTIFICATION,

    // Request
    RAISE_REQUEST,
    VIEW_OWN_REQUEST
}
