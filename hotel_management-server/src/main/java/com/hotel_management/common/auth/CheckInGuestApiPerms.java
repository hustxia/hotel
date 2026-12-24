package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CheckInGuest 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_check_in_guest:*）。
 */
@Component
public class CheckInGuestApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /check_in_guest/page", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/tree", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/options", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/bind-values", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/{id}", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/{id}/with-children", "hotel_management_check_in_guest:list");
        m.put("POST /check_in_guest/export", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/import-template", "hotel_management_check_in_guest:list");
        m.put("GET /check_in_guest/import/failed", "hotel_management_check_in_guest:list");
        m.put("POST /check_in_guest", "hotel_management_check_in_guest:add");
        m.put("PUT /check_in_guest", "hotel_management_check_in_guest:edit");
        m.put("POST /check_in_guest/import", "hotel_management_check_in_guest:add");
        m.put("POST /check_in_guest/save-with-children", "hotel_management_check_in_guest:edit");
        m.put("DELETE /check_in_guest/{id}", "hotel_management_check_in_guest:remove");
        return m;
    }
}
