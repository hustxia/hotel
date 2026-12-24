package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Payment 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_payment:*）。
 */
@Component
public class PaymentApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /payment/page", "hotel_management_payment:list");
        m.put("GET /payment/tree", "hotel_management_payment:list");
        m.put("GET /payment/options", "hotel_management_payment:list");
        m.put("GET /payment/bind-values", "hotel_management_payment:list");
        m.put("GET /payment/{id}", "hotel_management_payment:list");
        m.put("GET /payment/{id}/with-children", "hotel_management_payment:list");
        m.put("POST /payment/export", "hotel_management_payment:list");
        m.put("GET /payment/import-template", "hotel_management_payment:list");
        m.put("GET /payment/import/failed", "hotel_management_payment:list");
        m.put("POST /payment", "hotel_management_payment:add");
        m.put("PUT /payment", "hotel_management_payment:edit");
        m.put("POST /payment/import", "hotel_management_payment:add");
        m.put("POST /payment/save-with-children", "hotel_management_payment:edit");
        m.put("DELETE /payment/{id}", "hotel_management_payment:remove");
        return m;
    }
}
