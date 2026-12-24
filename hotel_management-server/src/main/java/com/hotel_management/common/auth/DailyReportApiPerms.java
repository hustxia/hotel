package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * DailyReport 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_daily_report:*）。
 */
@Component
public class DailyReportApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /daily_report/page", "hotel_management_daily_report:list");
        m.put("GET /daily_report/tree", "hotel_management_daily_report:list");
        m.put("GET /daily_report/options", "hotel_management_daily_report:list");
        m.put("GET /daily_report/bind-values", "hotel_management_daily_report:list");
        m.put("GET /daily_report/{id}", "hotel_management_daily_report:list");
        m.put("GET /daily_report/{id}/with-children", "hotel_management_daily_report:list");
        m.put("POST /daily_report/export", "hotel_management_daily_report:list");
        m.put("GET /daily_report/import-template", "hotel_management_daily_report:list");
        m.put("GET /daily_report/import/failed", "hotel_management_daily_report:list");
        m.put("POST /daily_report", "hotel_management_daily_report:add");
        m.put("PUT /daily_report", "hotel_management_daily_report:edit");
        m.put("POST /daily_report/import", "hotel_management_daily_report:add");
        m.put("POST /daily_report/save-with-children", "hotel_management_daily_report:edit");
        m.put("DELETE /daily_report/{id}", "hotel_management_daily_report:remove");
        return m;
    }
}
