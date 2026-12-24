package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * LostFound 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_lost_found:*）。
 */
@Component
public class LostFoundApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /lost_found/page", "hotel_management_lost_found:list");
        m.put("GET /lost_found/tree", "hotel_management_lost_found:list");
        m.put("GET /lost_found/options", "hotel_management_lost_found:list");
        m.put("GET /lost_found/bind-values", "hotel_management_lost_found:list");
        m.put("GET /lost_found/{id}", "hotel_management_lost_found:list");
        m.put("GET /lost_found/{id}/with-children", "hotel_management_lost_found:list");
        m.put("POST /lost_found/export", "hotel_management_lost_found:list");
        m.put("GET /lost_found/import-template", "hotel_management_lost_found:list");
        m.put("GET /lost_found/import/failed", "hotel_management_lost_found:list");
        m.put("POST /lost_found", "hotel_management_lost_found:add");
        m.put("PUT /lost_found", "hotel_management_lost_found:edit");
        m.put("POST /lost_found/import", "hotel_management_lost_found:add");
        m.put("POST /lost_found/save-with-children", "hotel_management_lost_found:edit");
        m.put("DELETE /lost_found/{id}", "hotel_management_lost_found:remove");
        return m;
    }
}
