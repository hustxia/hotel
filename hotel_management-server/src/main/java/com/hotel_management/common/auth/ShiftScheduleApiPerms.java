package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ShiftSchedule 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_shift_schedule:*）。
 */
@Component
public class ShiftScheduleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /shift_schedule/page", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/tree", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/options", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/bind-values", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/{id}", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/{id}/with-children", "hotel_management_shift_schedule:list");
        m.put("POST /shift_schedule/export", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/import-template", "hotel_management_shift_schedule:list");
        m.put("GET /shift_schedule/import/failed", "hotel_management_shift_schedule:list");
        m.put("POST /shift_schedule", "hotel_management_shift_schedule:add");
        m.put("PUT /shift_schedule", "hotel_management_shift_schedule:edit");
        m.put("POST /shift_schedule/import", "hotel_management_shift_schedule:add");
        m.put("POST /shift_schedule/save-with-children", "hotel_management_shift_schedule:edit");
        m.put("DELETE /shift_schedule/{id}", "hotel_management_shift_schedule:remove");
        return m;
    }
}
