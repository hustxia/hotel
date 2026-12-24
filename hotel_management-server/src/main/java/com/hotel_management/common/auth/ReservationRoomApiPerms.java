package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ReservationRoom 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_reservation_room:*）。
 */
@Component
public class ReservationRoomApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /reservation_room/page", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/tree", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/options", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/bind-values", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/{id}", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/{id}/with-children", "hotel_management_reservation_room:list");
        m.put("POST /reservation_room/export", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/import-template", "hotel_management_reservation_room:list");
        m.put("GET /reservation_room/import/failed", "hotel_management_reservation_room:list");
        m.put("POST /reservation_room", "hotel_management_reservation_room:add");
        m.put("PUT /reservation_room", "hotel_management_reservation_room:edit");
        m.put("POST /reservation_room/import", "hotel_management_reservation_room:add");
        m.put("POST /reservation_room/save-with-children", "hotel_management_reservation_room:edit");
        m.put("DELETE /reservation_room/{id}", "hotel_management_reservation_room:remove");
        return m;
    }
}
