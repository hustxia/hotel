package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Bill 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_bill:*）。
 */
@Component
public class BillApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /bill/page", "hotel_management_bill:list");
        m.put("GET /bill/tree", "hotel_management_bill:list");
        m.put("GET /bill/options", "hotel_management_bill:list");
        m.put("GET /bill/bind-values", "hotel_management_bill:list");
        m.put("GET /bill/{id}", "hotel_management_bill:list");
        m.put("GET /bill/{id}/with-children", "hotel_management_bill:list");
        m.put("POST /bill/export", "hotel_management_bill:list");
        m.put("GET /bill/import-template", "hotel_management_bill:list");
        m.put("GET /bill/import/failed", "hotel_management_bill:list");
        m.put("POST /bill", "hotel_management_bill:add");
        m.put("PUT /bill", "hotel_management_bill:edit");
        m.put("POST /bill/import", "hotel_management_bill:add");
        m.put("POST /bill/save-with-children", "hotel_management_bill:edit");
        m.put("DELETE /bill/{id}", "hotel_management_bill:remove");
        return m;
    }
}
