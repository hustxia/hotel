package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * HotelInfo 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_hotel_info:*）。
 */
@Component
public class HotelInfoApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /hotel_info/page", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/tree", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/options", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/bind-values", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/{id}", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/{id}/with-children", "hotel_management_hotel_info:list");
        m.put("POST /hotel_info/export", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/import-template", "hotel_management_hotel_info:list");
        m.put("GET /hotel_info/import/failed", "hotel_management_hotel_info:list");
        m.put("POST /hotel_info", "hotel_management_hotel_info:add");
        m.put("PUT /hotel_info", "hotel_management_hotel_info:edit");
        m.put("POST /hotel_info/import", "hotel_management_hotel_info:add");
        m.put("POST /hotel_info/save-with-children", "hotel_management_hotel_info:edit");
        m.put("DELETE /hotel_info/{id}", "hotel_management_hotel_info:remove");
        return m;
    }
}
