package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Employee 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_employee:*）。
 */
@Component
public class EmployeeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /employee/page", "hotel_management_employee:list");
        m.put("GET /employee/tree", "hotel_management_employee:list");
        m.put("GET /employee/options", "hotel_management_employee:list");
        m.put("GET /employee/bind-values", "hotel_management_employee:list");
        m.put("GET /employee/{id}", "hotel_management_employee:list");
        m.put("GET /employee/{id}/with-children", "hotel_management_employee:list");
        m.put("POST /employee/export", "hotel_management_employee:list");
        m.put("GET /employee/import-template", "hotel_management_employee:list");
        m.put("GET /employee/import/failed", "hotel_management_employee:list");
        m.put("POST /employee", "hotel_management_employee:add");
        m.put("PUT /employee", "hotel_management_employee:edit");
        m.put("POST /employee/import", "hotel_management_employee:add");
        m.put("POST /employee/save-with-children", "hotel_management_employee:edit");
        m.put("DELETE /employee/{id}", "hotel_management_employee:remove");
        return m;
    }
}
