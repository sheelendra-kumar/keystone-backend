package com.zidio.security;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class RoleBasedPermissions {
    private RoleBasedPermissions() {
    }
    private static final Map<Role, Set<Permission>> ROLE_PERMISSIONS = new EnumMap<>(Role.class);

    static {
        ROLE_PERMISSIONS.put(Role.ADMIN, EnumSet.allOf(Permission.class));

        ROLE_PERMISSIONS.put(Role.MANAGER, EnumSet.of(
                        Permission.LOGIN,
                        Permission.LOGOUT,

                        Permission.CREATE_USER,
                        Permission.UPDATE_USER,
                        Permission.VIEW_USER,

                        Permission.CREATE_CUSTOMER,
                        Permission.UPDATE_CUSTOMER,
                        Permission.VIEW_CUSTOMER,
                        Permission.DELETE_CUSTOMER,

                        Permission.CREATE_SITE,
                        Permission.UPDATE_SITE,
                        Permission.VIEW_SITE,
                        Permission.DELETE_SITE,

                        Permission.CREATE_WO,
                        Permission.UPDATE_WO,
                        Permission.VIEW_WO,
                        Permission.ASSIGN_WO,
                        Permission.CANCEL_WO,
                        Permission.CLOSE_WO,
                        Permission.DELETE_WO,

                        Permission.ADD_PARTS,
                        Permission.UPDATE_PARTS,
                        Permission.VIEW_PARTS,
                        Permission.USE_PARTS,
                        Permission.DELETE_PARTS,

                        Permission.ADD_TIME_LOGS,
                        Permission.VIEW_TIME_LOGS,

                        Permission.VIEW_DASHBOARD,
                        Permission.VIEW_RECORD,

                        Permission.SEND_NOTIFICATION,

                        Permission.RAISE_REQUEST,
                        Permission.VIEW_OWN_REQUEST
                )
        );

        ROLE_PERMISSIONS.put(Role.DISPATCHER, EnumSet.of(
                        Permission.LOGIN,
                        Permission.LOGOUT,

                        Permission.VIEW_CUSTOMER,

                        Permission.VIEW_SITE,

                        Permission.CREATE_WO,
                        Permission.UPDATE_WO,
                        Permission.VIEW_WO,
                        Permission.ASSIGN_WO,
                        Permission.CANCEL_WO,
                        Permission.CLOSE_WO,

                        Permission.VIEW_PARTS,

                        Permission.VIEW_DASHBOARD,
                        Permission.VIEW_RECORD,

                        Permission.SEND_NOTIFICATION
                )
        );

        ROLE_PERMISSIONS.put(Role.TECHNICIAN, EnumSet.of(
                        Permission.LOGIN,
                        Permission.LOGOUT,

                        Permission.VIEW_CUSTOMER,
                        Permission.VIEW_SITE,

                        Permission.VIEW_WO,
                        Permission.UPDATE_WO,

                        Permission.VIEW_PARTS,
                        Permission.USE_PARTS,

                        Permission.ADD_TIME_LOGS,
                        Permission.VIEW_TIME_LOGS,

                        Permission.VIEW_OWN_REQUEST,
                        Permission.RAISE_REQUEST
                )
        );

        ROLE_PERMISSIONS.put(Role.CUSTOMER, EnumSet.of(
                        Permission.LOGIN,
                        Permission.LOGOUT,

                        Permission.VIEW_OWN_REQUEST,
                        Permission.RAISE_REQUEST,

                        Permission.VIEW_RECORD
                )
        );
    }

    public static Set<Permission> getPermissions(Role role) {
        return ROLE_PERMISSIONS.getOrDefault(role, EnumSet.noneOf(Permission.class)
        );
    }

    public static boolean hasPermission(Role role, Permission permission) {
        return getPermissions(role).contains(permission);
    }
}