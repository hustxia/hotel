package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Member 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_member:*）。
 */
@Component
public class MemberApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /member/page", "hotel_management_member:list");
        m.put("GET /member/tree", "hotel_management_member:list");
        m.put("GET /member/options", "hotel_management_member:list");
        m.put("GET /member/bind-values", "hotel_management_member:list");
        m.put("GET /member/{id}", "hotel_management_member:list");
        m.put("GET /member/{id}/with-children", "hotel_management_member:list");
        m.put("POST /member/export", "hotel_management_member:list");
        m.put("GET /member/import-template", "hotel_management_member:list");
        m.put("GET /member/import/failed", "hotel_management_member:list");
        m.put("POST /member", "hotel_management_member:add");
        m.put("PUT /member", "hotel_management_member:edit");
        m.put("POST /member/import", "hotel_management_member:add");
        m.put("POST /member/save-with-children", "hotel_management_member:edit");
        m.put("DELETE /member/{id}", "hotel_management_member:remove");
        return m;
    }
}
