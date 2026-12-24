package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RestaurantOrder 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_restaurant_order:*）。
 */
@Component
public class RestaurantOrderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /restaurant_order/page", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/tree", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/options", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/bind-values", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/{id}", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/{id}/with-children", "hotel_management_restaurant_order:list");
        m.put("POST /restaurant_order/export", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/import-template", "hotel_management_restaurant_order:list");
        m.put("GET /restaurant_order/import/failed", "hotel_management_restaurant_order:list");
        m.put("POST /restaurant_order", "hotel_management_restaurant_order:add");
        m.put("PUT /restaurant_order", "hotel_management_restaurant_order:edit");
        m.put("POST /restaurant_order/import", "hotel_management_restaurant_order:add");
        m.put("POST /restaurant_order/save-with-children", "hotel_management_restaurant_order:edit");
        m.put("DELETE /restaurant_order/{id}", "hotel_management_restaurant_order:remove");
        return m;
    }
}
