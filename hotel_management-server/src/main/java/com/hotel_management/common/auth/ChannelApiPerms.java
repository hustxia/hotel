package com.hotel_management.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * Channel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（hotel_management_channel:*）。
 */
@Component
public class ChannelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /channel/page", "hotel_management_channel:list");
        m.put("GET /channel/tree", "hotel_management_channel:list");
        m.put("GET /channel/options", "hotel_management_channel:list");
        m.put("GET /channel/bind-values", "hotel_management_channel:list");
        m.put("GET /channel/{id}", "hotel_management_channel:list");
        m.put("GET /channel/{id}/with-children", "hotel_management_channel:list");
        m.put("POST /channel/export", "hotel_management_channel:list");
        m.put("GET /channel/import-template", "hotel_management_channel:list");
        m.put("GET /channel/import/failed", "hotel_management_channel:list");
        m.put("POST /channel", "hotel_management_channel:add");
        m.put("PUT /channel", "hotel_management_channel:edit");
        m.put("POST /channel/import", "hotel_management_channel:add");
        m.put("POST /channel/save-with-children", "hotel_management_channel:edit");
        m.put("DELETE /channel/{id}", "hotel_management_channel:remove");
        return m;
    }
}
