package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * MaintenanceOrder 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_maintenance_order:*）。
 */
@Component
public class MaintenanceOrderApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /maintenance_order/page", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/tree", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/options", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/bind-values", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/{id}", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/{id}/with-children", "hotel_management_maintenance_order:list");
        m.put("POST /maintenance_order/export", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/import-template", "hotel_management_maintenance_order:list");
        m.put("GET /maintenance_order/import/failed", "hotel_management_maintenance_order:list");
        m.put("POST /maintenance_order", "hotel_management_maintenance_order:add");
        m.put("PUT /maintenance_order", "hotel_management_maintenance_order:edit");
        m.put("POST /maintenance_order/import", "hotel_management_maintenance_order:add");
        m.put("POST /maintenance_order/save-with-children", "hotel_management_maintenance_order:edit");
        m.put("DELETE /maintenance_order/{id}", "hotel_management_maintenance_order:remove");
        return m;
    }
}
