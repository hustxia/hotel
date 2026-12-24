package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * HotelBuilding 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_hotel_building:*）。
 */
@Component
public class HotelBuildingApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /hotel_building/page", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/tree", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/options", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/bind-values", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/{id}", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/{id}/with-children", "hotel_management_hotel_building:list");
        m.put("POST /hotel_building/export", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/import-template", "hotel_management_hotel_building:list");
        m.put("GET /hotel_building/import/failed", "hotel_management_hotel_building:list");
        m.put("POST /hotel_building", "hotel_management_hotel_building:add");
        m.put("PUT /hotel_building", "hotel_management_hotel_building:edit");
        m.put("POST /hotel_building/import", "hotel_management_hotel_building:add");
        m.put("POST /hotel_building/save-with-children", "hotel_management_hotel_building:edit");
        m.put("DELETE /hotel_building/{id}", "hotel_management_hotel_building:remove");
        return m;
    }
}
