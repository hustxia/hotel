package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Refund 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_refund:*）。
 */
@Component
public class RefundApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /refund/page", "hotel_management_refund:list");
        m.put("GET /refund/tree", "hotel_management_refund:list");
        m.put("GET /refund/options", "hotel_management_refund:list");
        m.put("GET /refund/bind-values", "hotel_management_refund:list");
        m.put("GET /refund/{id}", "hotel_management_refund:list");
        m.put("GET /refund/{id}/with-children", "hotel_management_refund:list");
        m.put("POST /refund/export", "hotel_management_refund:list");
        m.put("GET /refund/import-template", "hotel_management_refund:list");
        m.put("GET /refund/import/failed", "hotel_management_refund:list");
        m.put("POST /refund", "hotel_management_refund:add");
        m.put("PUT /refund", "hotel_management_refund:edit");
        m.put("POST /refund/import", "hotel_management_refund:add");
        m.put("POST /refund/save-with-children", "hotel_management_refund:edit");
        m.put("DELETE /refund/{id}", "hotel_management_refund:remove");
        return m;
    }
}
