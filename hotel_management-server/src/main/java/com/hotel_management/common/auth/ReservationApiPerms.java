package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Reservation 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_reservation:*）。
 */
@Component
public class ReservationApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /reservation/page", "hotel_management_reservation:list");
        m.put("GET /reservation/tree", "hotel_management_reservation:list");
        m.put("GET /reservation/options", "hotel_management_reservation:list");
        m.put("GET /reservation/bind-values", "hotel_management_reservation:list");
        m.put("GET /reservation/{id}", "hotel_management_reservation:list");
        m.put("GET /reservation/{id}/with-children", "hotel_management_reservation:list");
        m.put("POST /reservation/export", "hotel_management_reservation:list");
        m.put("GET /reservation/import-template", "hotel_management_reservation:list");
        m.put("GET /reservation/import/failed", "hotel_management_reservation:list");
        m.put("POST /reservation", "hotel_management_reservation:add");
        m.put("PUT /reservation", "hotel_management_reservation:edit");
        m.put("POST /reservation/import", "hotel_management_reservation:add");
        m.put("POST /reservation/save-with-children", "hotel_management_reservation:edit");
        m.put("DELETE /reservation/{id}", "hotel_management_reservation:remove");
        return m;
    }
}
