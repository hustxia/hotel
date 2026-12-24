package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RoomType 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_room_type:*）。
 */
@Component
public class RoomTypeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /room_type/page", "hotel_management_room_type:list");
        m.put("GET /room_type/tree", "hotel_management_room_type:list");
        m.put("GET /room_type/options", "hotel_management_room_type:list");
        m.put("GET /room_type/bind-values", "hotel_management_room_type:list");
        m.put("GET /room_type/{id}", "hotel_management_room_type:list");
        m.put("GET /room_type/{id}/with-children", "hotel_management_room_type:list");
        m.put("POST /room_type/export", "hotel_management_room_type:list");
        m.put("GET /room_type/import-template", "hotel_management_room_type:list");
        m.put("GET /room_type/import/failed", "hotel_management_room_type:list");
        m.put("POST /room_type", "hotel_management_room_type:add");
        m.put("PUT /room_type", "hotel_management_room_type:edit");
        m.put("POST /room_type/import", "hotel_management_room_type:add");
        m.put("POST /room_type/save-with-children", "hotel_management_room_type:edit");
        m.put("DELETE /room_type/{id}", "hotel_management_room_type:remove");
        return m;
    }
}
