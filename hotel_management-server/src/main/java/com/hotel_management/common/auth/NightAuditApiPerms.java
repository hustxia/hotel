package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * NightAudit 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_night_audit:*）。
 */
@Component
public class NightAuditApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /night_audit/page", "hotel_management_night_audit:list");
        m.put("GET /night_audit/tree", "hotel_management_night_audit:list");
        m.put("GET /night_audit/options", "hotel_management_night_audit:list");
        m.put("GET /night_audit/bind-values", "hotel_management_night_audit:list");
        m.put("GET /night_audit/{id}", "hotel_management_night_audit:list");
        m.put("GET /night_audit/{id}/with-children", "hotel_management_night_audit:list");
        m.put("POST /night_audit/export", "hotel_management_night_audit:list");
        m.put("GET /night_audit/import-template", "hotel_management_night_audit:list");
        m.put("GET /night_audit/import/failed", "hotel_management_night_audit:list");
        m.put("POST /night_audit", "hotel_management_night_audit:add");
        m.put("PUT /night_audit", "hotel_management_night_audit:edit");
        m.put("POST /night_audit/import", "hotel_management_night_audit:add");
        m.put("POST /night_audit/save-with-children", "hotel_management_night_audit:edit");
        m.put("DELETE /night_audit/{id}", "hotel_management_night_audit:remove");
        return m;
    }
}
