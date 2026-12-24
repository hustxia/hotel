package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Guest 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_guest:*）。
 */
@Component
public class GuestApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /guest/page", "hotel_management_guest:list");
        m.put("GET /guest/tree", "hotel_management_guest:list");
        m.put("GET /guest/options", "hotel_management_guest:list");
        m.put("GET /guest/bind-values", "hotel_management_guest:list");
        m.put("GET /guest/{id}", "hotel_management_guest:list");
        m.put("GET /guest/{id}/with-children", "hotel_management_guest:list");
        m.put("POST /guest/export", "hotel_management_guest:list");
        m.put("GET /guest/import-template", "hotel_management_guest:list");
        m.put("GET /guest/import/failed", "hotel_management_guest:list");
        m.put("POST /guest", "hotel_management_guest:add");
        m.put("PUT /guest", "hotel_management_guest:edit");
        m.put("POST /guest/import", "hotel_management_guest:add");
        m.put("POST /guest/save-with-children", "hotel_management_guest:edit");
        m.put("DELETE /guest/{id}", "hotel_management_guest:remove");
        return m;
    }
}
