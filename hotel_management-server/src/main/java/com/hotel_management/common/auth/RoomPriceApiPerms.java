package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RoomPrice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_room_price:*）。
 */
@Component
public class RoomPriceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /room_price/page", "hotel_management_room_price:list");
        m.put("GET /room_price/tree", "hotel_management_room_price:list");
        m.put("GET /room_price/options", "hotel_management_room_price:list");
        m.put("GET /room_price/bind-values", "hotel_management_room_price:list");
        m.put("GET /room_price/{id}", "hotel_management_room_price:list");
        m.put("GET /room_price/{id}/with-children", "hotel_management_room_price:list");
        m.put("POST /room_price/export", "hotel_management_room_price:list");
        m.put("GET /room_price/import-template", "hotel_management_room_price:list");
        m.put("GET /room_price/import/failed", "hotel_management_room_price:list");
        m.put("POST /room_price", "hotel_management_room_price:add");
        m.put("PUT /room_price", "hotel_management_room_price:edit");
        m.put("POST /room_price/import", "hotel_management_room_price:add");
        m.put("POST /room_price/save-with-children", "hotel_management_room_price:edit");
        m.put("DELETE /room_price/{id}", "hotel_management_room_price:remove");
        return m;
    }
}
