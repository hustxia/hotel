package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RoomChange 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_room_change:*）。
 */
@Component
public class RoomChangeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /room_change/page", "hotel_management_room_change:list");
        m.put("GET /room_change/tree", "hotel_management_room_change:list");
        m.put("GET /room_change/options", "hotel_management_room_change:list");
        m.put("GET /room_change/bind-values", "hotel_management_room_change:list");
        m.put("GET /room_change/{id}", "hotel_management_room_change:list");
        m.put("GET /room_change/{id}/with-children", "hotel_management_room_change:list");
        m.put("POST /room_change/export", "hotel_management_room_change:list");
        m.put("GET /room_change/import-template", "hotel_management_room_change:list");
        m.put("GET /room_change/import/failed", "hotel_management_room_change:list");
        m.put("POST /room_change", "hotel_management_room_change:add");
        m.put("PUT /room_change", "hotel_management_room_change:edit");
        m.put("POST /room_change/import", "hotel_management_room_change:add");
        m.put("POST /room_change/save-with-children", "hotel_management_room_change:edit");
        m.put("DELETE /room_change/{id}", "hotel_management_room_change:remove");
        return m;
    }
}
