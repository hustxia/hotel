package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * MemberLevel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_member_level:*）。
 */
@Component
public class MemberLevelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /member_level/page", "hotel_management_member_level:list");
        m.put("GET /member_level/tree", "hotel_management_member_level:list");
        m.put("GET /member_level/options", "hotel_management_member_level:list");
        m.put("GET /member_level/bind-values", "hotel_management_member_level:list");
        m.put("GET /member_level/{id}", "hotel_management_member_level:list");
        m.put("GET /member_level/{id}/with-children", "hotel_management_member_level:list");
        m.put("POST /member_level/export", "hotel_management_member_level:list");
        m.put("GET /member_level/import-template", "hotel_management_member_level:list");
        m.put("GET /member_level/import/failed", "hotel_management_member_level:list");
        m.put("POST /member_level", "hotel_management_member_level:add");
        m.put("PUT /member_level", "hotel_management_member_level:edit");
        m.put("POST /member_level/import", "hotel_management_member_level:add");
        m.put("POST /member_level/save-with-children", "hotel_management_member_level:edit");
        m.put("DELETE /member_level/{id}", "hotel_management_member_level:remove");
        return m;
    }
}
