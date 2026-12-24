package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CheckIn 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_check_in:*）。
 */
@Component
public class CheckInApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /check_in/page", "hotel_management_check_in:list");
        m.put("GET /check_in/tree", "hotel_management_check_in:list");
        m.put("GET /check_in/options", "hotel_management_check_in:list");
        m.put("GET /check_in/bind-values", "hotel_management_check_in:list");
        m.put("GET /check_in/{id}", "hotel_management_check_in:list");
        m.put("GET /check_in/{id}/with-children", "hotel_management_check_in:list");
        m.put("POST /check_in/export", "hotel_management_check_in:list");
        m.put("GET /check_in/import-template", "hotel_management_check_in:list");
        m.put("GET /check_in/import/failed", "hotel_management_check_in:list");
        m.put("POST /check_in", "hotel_management_check_in:add");
        m.put("PUT /check_in", "hotel_management_check_in:edit");
        m.put("POST /check_in/import", "hotel_management_check_in:add");
        m.put("POST /check_in/save-with-children", "hotel_management_check_in:edit");
        m.put("DELETE /check_in/{id}", "hotel_management_check_in:remove");
        return m;
    }
}
