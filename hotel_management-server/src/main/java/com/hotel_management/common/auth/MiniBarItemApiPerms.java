package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * MiniBarItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_mini_bar_item:*）。
 */
@Component
public class MiniBarItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /mini_bar_item/page", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/tree", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/options", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/bind-values", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/{id}", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/{id}/with-children", "hotel_management_mini_bar_item:list");
        m.put("POST /mini_bar_item/export", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/import-template", "hotel_management_mini_bar_item:list");
        m.put("GET /mini_bar_item/import/failed", "hotel_management_mini_bar_item:list");
        m.put("POST /mini_bar_item", "hotel_management_mini_bar_item:add");
        m.put("PUT /mini_bar_item", "hotel_management_mini_bar_item:edit");
        m.put("POST /mini_bar_item/import", "hotel_management_mini_bar_item:add");
        m.put("POST /mini_bar_item/save-with-children", "hotel_management_mini_bar_item:edit");
        m.put("DELETE /mini_bar_item/{id}", "hotel_management_mini_bar_item:remove");
        return m;
    }
}
