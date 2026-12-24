package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * HousekeepingTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_housekeeping_task:*）。
 */
@Component
public class HousekeepingTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /housekeeping_task/page", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/tree", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/options", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/bind-values", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/{id}", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/{id}/with-children", "hotel_management_housekeeping_task:list");
        m.put("POST /housekeeping_task/export", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/import-template", "hotel_management_housekeeping_task:list");
        m.put("GET /housekeeping_task/import/failed", "hotel_management_housekeeping_task:list");
        m.put("POST /housekeeping_task", "hotel_management_housekeeping_task:add");
        m.put("PUT /housekeeping_task", "hotel_management_housekeeping_task:edit");
        m.put("POST /housekeeping_task/import", "hotel_management_housekeeping_task:add");
        m.put("POST /housekeeping_task/save-with-children", "hotel_management_housekeeping_task:edit");
        m.put("DELETE /housekeeping_task/{id}", "hotel_management_housekeeping_task:remove");
        return m;
    }
}
