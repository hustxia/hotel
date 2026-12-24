package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Room 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_room:*）。
 */
@Component
public class RoomApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /room/page", "hotel_management_room:list");
        m.put("GET /room/tree", "hotel_management_room:list");
        m.put("GET /room/options", "hotel_management_room:list");
        m.put("GET /room/bind-values", "hotel_management_room:list");
        m.put("GET /room/{id}", "hotel_management_room:list");
        m.put("GET /room/{id}/with-children", "hotel_management_room:list");
        m.put("POST /room/export", "hotel_management_room:list");
        m.put("GET /room/import-template", "hotel_management_room:list");
        m.put("GET /room/import/failed", "hotel_management_room:list");
        m.put("POST /room", "hotel_management_room:add");
        m.put("PUT /room", "hotel_management_room:edit");
        m.put("POST /room/import", "hotel_management_room:add");
        m.put("POST /room/save-with-children", "hotel_management_room:edit");
        m.put("DELETE /room/{id}", "hotel_management_room:remove");
        return m;
    }
}
