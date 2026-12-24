package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Corporate 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_corporate:*）。
 */
@Component
public class CorporateApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /corporate/page", "hotel_management_corporate:list");
        m.put("GET /corporate/tree", "hotel_management_corporate:list");
        m.put("GET /corporate/options", "hotel_management_corporate:list");
        m.put("GET /corporate/bind-values", "hotel_management_corporate:list");
        m.put("GET /corporate/{id}", "hotel_management_corporate:list");
        m.put("GET /corporate/{id}/with-children", "hotel_management_corporate:list");
        m.put("POST /corporate/export", "hotel_management_corporate:list");
        m.put("GET /corporate/import-template", "hotel_management_corporate:list");
        m.put("GET /corporate/import/failed", "hotel_management_corporate:list");
        m.put("POST /corporate", "hotel_management_corporate:add");
        m.put("PUT /corporate", "hotel_management_corporate:edit");
        m.put("POST /corporate/import", "hotel_management_corporate:add");
        m.put("POST /corporate/save-with-children", "hotel_management_corporate:edit");
        m.put("DELETE /corporate/{id}", "hotel_management_corporate:remove");
        return m;
    }
}
