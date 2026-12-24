package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * BillItem 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_bill_item:*）。
 */
@Component
public class BillItemApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /bill_item/page", "hotel_management_bill_item:list");
        m.put("GET /bill_item/tree", "hotel_management_bill_item:list");
        m.put("GET /bill_item/options", "hotel_management_bill_item:list");
        m.put("GET /bill_item/bind-values", "hotel_management_bill_item:list");
        m.put("GET /bill_item/{id}", "hotel_management_bill_item:list");
        m.put("GET /bill_item/{id}/with-children", "hotel_management_bill_item:list");
        m.put("POST /bill_item/export", "hotel_management_bill_item:list");
        m.put("GET /bill_item/import-template", "hotel_management_bill_item:list");
        m.put("GET /bill_item/import/failed", "hotel_management_bill_item:list");
        m.put("POST /bill_item", "hotel_management_bill_item:add");
        m.put("PUT /bill_item", "hotel_management_bill_item:edit");
        m.put("POST /bill_item/import", "hotel_management_bill_item:add");
        m.put("POST /bill_item/save-with-children", "hotel_management_bill_item:edit");
        m.put("DELETE /bill_item/{id}", "hotel_management_bill_item:remove");
        return m;
    }
}
