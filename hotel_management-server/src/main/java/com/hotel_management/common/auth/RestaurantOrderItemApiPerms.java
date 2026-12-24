package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RestaurantOrderItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_restaurant_order_item:*）。
 */
@Component
public class RestaurantOrderItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /restaurant_order_item/page", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/tree", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/options", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/bind-values", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/{id}", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/{id}/with-children", "hotel_management_restaurant_order_item:list");
        m.put("POST /restaurant_order_item/export", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/import-template", "hotel_management_restaurant_order_item:list");
        m.put("GET /restaurant_order_item/import/failed", "hotel_management_restaurant_order_item:list");
        m.put("POST /restaurant_order_item", "hotel_management_restaurant_order_item:add");
        m.put("PUT /restaurant_order_item", "hotel_management_restaurant_order_item:edit");
        m.put("POST /restaurant_order_item/import", "hotel_management_restaurant_order_item:add");
        m.put("POST /restaurant_order_item/save-with-children", "hotel_management_restaurant_order_item:edit");
        m.put("DELETE /restaurant_order_item/{id}", "hotel_management_restaurant_order_item:remove");
        return m;
    }
}
