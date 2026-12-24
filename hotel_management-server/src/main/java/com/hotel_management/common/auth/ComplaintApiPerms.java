package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Complaint 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_complaint:*）。
 */
@Component
public class ComplaintApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /complaint/page", "hotel_management_complaint:list");
        m.put("GET /complaint/tree", "hotel_management_complaint:list");
        m.put("GET /complaint/options", "hotel_management_complaint:list");
        m.put("GET /complaint/bind-values", "hotel_management_complaint:list");
        m.put("GET /complaint/{id}", "hotel_management_complaint:list");
        m.put("GET /complaint/{id}/with-children", "hotel_management_complaint:list");
        m.put("POST /complaint/export", "hotel_management_complaint:list");
        m.put("GET /complaint/import-template", "hotel_management_complaint:list");
        m.put("GET /complaint/import/failed", "hotel_management_complaint:list");
        m.put("POST /complaint", "hotel_management_complaint:add");
        m.put("PUT /complaint", "hotel_management_complaint:edit");
        m.put("POST /complaint/import", "hotel_management_complaint:add");
        m.put("POST /complaint/save-with-children", "hotel_management_complaint:edit");
        m.put("DELETE /complaint/{id}", "hotel_management_complaint:remove");
        return m;
    }
}
