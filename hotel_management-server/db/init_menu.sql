-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-20 18:15:19
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】酒店管理系统
SET @dir_sys_hotel_management = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = '酒店管理系统' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, '酒店管理系统', '/hotel_management', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_hotel_management IS NULL;
SET @dir_sys_hotel_management = COALESCE(@dir_sys_hotel_management, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '其他', '/hotel_management/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】基础资料
SET @dir_grp_base = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '基础资料' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '基础资料', '/hotel_management/base', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_base IS NULL;
SET @dir_grp_base = COALESCE(@dir_grp_base, LAST_INSERT_ID());

-- 【二级】计费管理
SET @dir_grp_charge = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '计费管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '计费管理', '/hotel_management/charge', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_charge IS NULL;
SET @dir_grp_charge = COALESCE(@dir_grp_charge, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '调度作业', '/hotel_management/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- 【二级】订单管理
SET @dir_grp_order = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '订单管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '订单管理', '/hotel_management/order', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_order IS NULL;
SET @dir_grp_order = COALESCE(@dir_grp_order, LAST_INSERT_ID());

-- 【二级】产品管理
SET @dir_grp_product = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_hotel_management AND name = '产品管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_hotel_management, '产品管理', '/hotel_management/product', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_product IS NULL;
SET @dir_grp_product = COALESCE(@dir_grp_product, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- 酒店管理系统 / 其他 / 酒店信息（hotel_info）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '酒店信息', '/hotel_management/other/hotel_info/list', 'hotel_info/index', 'hotel_management_hotel_info:list', 2, 1, 1, 0);
SET @menu_hotel_info = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_info, '新增', NULL, NULL, 'hotel_management_hotel_info:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_info, '修改', NULL, NULL, 'hotel_management_hotel_info:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_info, '删除', NULL, NULL, 'hotel_management_hotel_info:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_hotel_info, 0);

-- 酒店管理系统 / 其他 / 酒店楼栋（hotel_building）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '酒店楼栋', '/hotel_management/other/hotel_building/list', 'hotel_building/index', 'hotel_management_hotel_building:list', 2, 1, 1, 0);
SET @menu_hotel_building = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_building, '新增', NULL, NULL, 'hotel_management_hotel_building:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_building, '修改', NULL, NULL, 'hotel_management_hotel_building:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_hotel_building, '删除', NULL, NULL, 'hotel_management_hotel_building:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_hotel_building, 0);

-- 酒店管理系统 / 基础资料 / 房型（room_type）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '房型', '/hotel_management/base/room_type/list', 'room_type/index', 'hotel_management_room_type:list', 2, 1, 1, 0);
SET @menu_room_type = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_type, '新增', NULL, NULL, 'hotel_management_room_type:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_type, '修改', NULL, NULL, 'hotel_management_room_type:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_type, '删除', NULL, NULL, 'hotel_management_room_type:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_room_type, 0);

-- 酒店管理系统 / 其他 / 客房房间（room）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '客房房间', '/hotel_management/other/room/list', 'room/index', 'hotel_management_room:list', 2, 1, 1, 0);
SET @menu_room = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room, '新增', NULL, NULL, 'hotel_management_room:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room, '修改', NULL, NULL, 'hotel_management_room:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room, '删除', NULL, NULL, 'hotel_management_room:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_room, 0);

-- 酒店管理系统 / 计费管理 / 房价日历（room_price）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '房价日历', '/hotel_management/charge/room_price/list', 'room_price/index', 'hotel_management_room_price:list', 2, 1, 1, 0);
SET @menu_room_price = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_price, '新增', NULL, NULL, 'hotel_management_room_price:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_price, '修改', NULL, NULL, 'hotel_management_room_price:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_price, '删除', NULL, NULL, 'hotel_management_room_price:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_room_price, 0);

-- 酒店管理系统 / 其他 / 客人档案（guest）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '客人档案', '/hotel_management/other/guest/list', 'guest/index', 'hotel_management_guest:list', 2, 1, 1, 0);
SET @menu_guest = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_guest, '新增', NULL, NULL, 'hotel_management_guest:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_guest, '修改', NULL, NULL, 'hotel_management_guest:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_guest, '删除', NULL, NULL, 'hotel_management_guest:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_guest, 0);

-- 酒店管理系统 / 其他 / 会员等级（member_level）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '会员等级', '/hotel_management/other/member_level/list', 'member_level/index', 'hotel_management_member_level:list', 2, 1, 1, 0);
SET @menu_member_level = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member_level, '新增', NULL, NULL, 'hotel_management_member_level:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member_level, '修改', NULL, NULL, 'hotel_management_member_level:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member_level, '删除', NULL, NULL, 'hotel_management_member_level:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_member_level, 0);

-- 酒店管理系统 / 其他 / 会员信息（member）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '会员信息', '/hotel_management/other/member/list', 'member/index', 'hotel_management_member:list', 2, 1, 1, 0);
SET @menu_member = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member, '新增', NULL, NULL, 'hotel_management_member:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member, '修改', NULL, NULL, 'hotel_management_member:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_member, '删除', NULL, NULL, 'hotel_management_member:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_member, 0);

-- 酒店管理系统 / 基础资料 / 协议单位（corporate）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_base, '协议单位', '/hotel_management/base/corporate/list', 'corporate/index', 'hotel_management_corporate:list', 2, 1, 1, 0);
SET @menu_corporate = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_corporate, '新增', NULL, NULL, 'hotel_management_corporate:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_corporate, '修改', NULL, NULL, 'hotel_management_corporate:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_corporate, '删除', NULL, NULL, 'hotel_management_corporate:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_corporate, 0);

-- 酒店管理系统 / 其他 / 预订渠道（channel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '预订渠道', '/hotel_management/other/channel/list', 'channel/index', 'hotel_management_channel:list', 2, 1, 1, 0);
SET @menu_channel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_channel, '新增', NULL, NULL, 'hotel_management_channel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_channel, '修改', NULL, NULL, 'hotel_management_channel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_channel, '删除', NULL, NULL, 'hotel_management_channel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_channel, 0);

-- 酒店管理系统 / 其他 / 客房预订（reservation）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '客房预订', '/hotel_management/other/reservation/list', 'reservation/index', 'hotel_management_reservation:list', 2, 1, 1, 0);
SET @menu_reservation = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation, '新增', NULL, NULL, 'hotel_management_reservation:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation, '修改', NULL, NULL, 'hotel_management_reservation:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation, '删除', NULL, NULL, 'hotel_management_reservation:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_reservation, 0);

-- 酒店管理系统 / 其他 / 预订房间明细（reservation_room）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '预订房间明细', '/hotel_management/other/reservation_room/list', 'reservation_room/index', 'hotel_management_reservation_room:list', 2, 1, 1, 0);
SET @menu_reservation_room = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation_room, '新增', NULL, NULL, 'hotel_management_reservation_room:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation_room, '修改', NULL, NULL, 'hotel_management_reservation_room:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_reservation_room, '删除', NULL, NULL, 'hotel_management_reservation_room:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_reservation_room, 0);

-- 酒店管理系统 / 其他 / 入住登记单（check_in）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '入住登记单', '/hotel_management/other/check_in/list', 'check_in/index', 'hotel_management_check_in:list', 2, 1, 1, 0);
SET @menu_check_in = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in, '新增', NULL, NULL, 'hotel_management_check_in:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in, '修改', NULL, NULL, 'hotel_management_check_in:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in, '删除', NULL, NULL, 'hotel_management_check_in:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_check_in, 0);

-- 酒店管理系统 / 其他 / 同住人登记（check_in_guest）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '同住人登记', '/hotel_management/other/check_in_guest/list', 'check_in_guest/index', 'hotel_management_check_in_guest:list', 2, 1, 1, 0);
SET @menu_check_in_guest = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in_guest, '新增', NULL, NULL, 'hotel_management_check_in_guest:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in_guest, '修改', NULL, NULL, 'hotel_management_check_in_guest:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_check_in_guest, '删除', NULL, NULL, 'hotel_management_check_in_guest:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_check_in_guest, 0);

-- 酒店管理系统 / 其他 / 换房记录（room_change）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '换房记录', '/hotel_management/other/room_change/list', 'room_change/index', 'hotel_management_room_change:list', 2, 1, 1, 0);
SET @menu_room_change = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_change, '新增', NULL, NULL, 'hotel_management_room_change:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_change, '修改', NULL, NULL, 'hotel_management_room_change:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_room_change, '删除', NULL, NULL, 'hotel_management_room_change:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_room_change, 0);

-- 酒店管理系统 / 计费管理 / 客人账单（bill）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '客人账单', '/hotel_management/charge/bill/list', 'bill/index', 'hotel_management_bill:list', 2, 1, 1, 0);
SET @menu_bill = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill, '新增', NULL, NULL, 'hotel_management_bill:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill, '修改', NULL, NULL, 'hotel_management_bill:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill, '删除', NULL, NULL, 'hotel_management_bill:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_bill, 0);

-- 酒店管理系统 / 计费管理 / 账单消费明细（bill_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '账单消费明细', '/hotel_management/charge/bill_item/list', 'bill_item/index', 'hotel_management_bill_item:list', 2, 1, 1, 0);
SET @menu_bill_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill_item, '新增', NULL, NULL, 'hotel_management_bill_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill_item, '修改', NULL, NULL, 'hotel_management_bill_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_bill_item, '删除', NULL, NULL, 'hotel_management_bill_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_bill_item, 0);

-- 酒店管理系统 / 计费管理 / 收款单（payment）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_charge, '收款单', '/hotel_management/charge/payment/list', 'payment/index', 'hotel_management_payment:list', 2, 1, 1, 0);
SET @menu_payment = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_payment, '新增', NULL, NULL, 'hotel_management_payment:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_payment, '修改', NULL, NULL, 'hotel_management_payment:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_payment, '删除', NULL, NULL, 'hotel_management_payment:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_payment, 0);

-- 酒店管理系统 / 其他 / 退款单（refund）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '退款单', '/hotel_management/other/refund/list', 'refund/index', 'hotel_management_refund:list', 2, 1, 1, 0);
SET @menu_refund = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_refund, '新增', NULL, NULL, 'hotel_management_refund:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_refund, '修改', NULL, NULL, 'hotel_management_refund:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_refund, '删除', NULL, NULL, 'hotel_management_refund:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_refund, 0);

-- 酒店管理系统 / 调度作业 / 客房清洁任务（housekeeping_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '客房清洁任务', '/hotel_management/dispatch/housekeeping_task/list', 'housekeeping_task/index', 'hotel_management_housekeeping_task:list', 2, 1, 1, 0);
SET @menu_housekeeping_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_housekeeping_task, '新增', NULL, NULL, 'hotel_management_housekeeping_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_housekeeping_task, '修改', NULL, NULL, 'hotel_management_housekeeping_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_housekeeping_task, '删除', NULL, NULL, 'hotel_management_housekeeping_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_housekeeping_task, 0);

-- 酒店管理系统 / 订单管理 / 维修工单（maintenance_order）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '维修工单', '/hotel_management/order/maintenance_order/list', 'maintenance_order/index', 'hotel_management_maintenance_order:list', 2, 1, 1, 0);
SET @menu_maintenance_order = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_maintenance_order, '新增', NULL, NULL, 'hotel_management_maintenance_order:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_maintenance_order, '修改', NULL, NULL, 'hotel_management_maintenance_order:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_maintenance_order, '删除', NULL, NULL, 'hotel_management_maintenance_order:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_maintenance_order, 0);

-- 酒店管理系统 / 其他 / 失物招领（lost_found）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '失物招领', '/hotel_management/other/lost_found/list', 'lost_found/index', 'hotel_management_lost_found:list', 2, 1, 1, 0);
SET @menu_lost_found = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_lost_found, '新增', NULL, NULL, 'hotel_management_lost_found:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_lost_found, '修改', NULL, NULL, 'hotel_management_lost_found:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_lost_found, '删除', NULL, NULL, 'hotel_management_lost_found:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_lost_found, 0);

-- 酒店管理系统 / 其他 / 客人投诉（complaint）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '客人投诉', '/hotel_management/other/complaint/list', 'complaint/index', 'hotel_management_complaint:list', 2, 1, 1, 0);
SET @menu_complaint = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_complaint, '新增', NULL, NULL, 'hotel_management_complaint:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_complaint, '修改', NULL, NULL, 'hotel_management_complaint:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_complaint, '删除', NULL, NULL, 'hotel_management_complaint:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_complaint, 0);

-- 酒店管理系统 / 产品管理 / 迷你吧商品（mini_bar_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_product, '迷你吧商品', '/hotel_management/product/mini_bar_item/list', 'mini_bar_item/index', 'hotel_management_mini_bar_item:list', 2, 1, 1, 0);
SET @menu_mini_bar_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mini_bar_item, '新增', NULL, NULL, 'hotel_management_mini_bar_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mini_bar_item, '修改', NULL, NULL, 'hotel_management_mini_bar_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_mini_bar_item, '删除', NULL, NULL, 'hotel_management_mini_bar_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_mini_bar_item, 0);

-- 酒店管理系统 / 订单管理 / 餐饮消费单（restaurant_order）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '餐饮消费单', '/hotel_management/order/restaurant_order/list', 'restaurant_order/index', 'hotel_management_restaurant_order:list', 2, 1, 1, 0);
SET @menu_restaurant_order = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order, '新增', NULL, NULL, 'hotel_management_restaurant_order:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order, '修改', NULL, NULL, 'hotel_management_restaurant_order:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order, '删除', NULL, NULL, 'hotel_management_restaurant_order:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_restaurant_order, 0);

-- 酒店管理系统 / 订单管理 / 餐饮消费明细（restaurant_order_item）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_order, '餐饮消费明细', '/hotel_management/order/restaurant_order_item/list', 'restaurant_order_item/index', 'hotel_management_restaurant_order_item:list', 2, 1, 1, 0);
SET @menu_restaurant_order_item = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order_item, '新增', NULL, NULL, 'hotel_management_restaurant_order_item:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order_item, '修改', NULL, NULL, 'hotel_management_restaurant_order_item:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_restaurant_order_item, '删除', NULL, NULL, 'hotel_management_restaurant_order_item:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_restaurant_order_item, 0);

-- 酒店管理系统 / 其他 / 员工信息（employee）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '员工信息', '/hotel_management/other/employee/list', 'employee/index', 'hotel_management_employee:list', 2, 1, 1, 0);
SET @menu_employee = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_employee, '新增', NULL, NULL, 'hotel_management_employee:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_employee, '修改', NULL, NULL, 'hotel_management_employee:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_employee, '删除', NULL, NULL, 'hotel_management_employee:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_employee, 0);

-- 酒店管理系统 / 其他 / 员工排班（shift_schedule）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '员工排班', '/hotel_management/other/shift_schedule/list', 'shift_schedule/index', 'hotel_management_shift_schedule:list', 2, 1, 1, 0);
SET @menu_shift_schedule = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_shift_schedule, '新增', NULL, NULL, 'hotel_management_shift_schedule:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_shift_schedule, '修改', NULL, NULL, 'hotel_management_shift_schedule:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_shift_schedule, '删除', NULL, NULL, 'hotel_management_shift_schedule:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_shift_schedule, 0);

-- 酒店管理系统 / 其他 / 夜审记录（night_audit）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '夜审记录', '/hotel_management/other/night_audit/list', 'night_audit/index', 'hotel_management_night_audit:list', 2, 1, 1, 0);
SET @menu_night_audit = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_night_audit, '新增', NULL, NULL, 'hotel_management_night_audit:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_night_audit, '修改', NULL, NULL, 'hotel_management_night_audit:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_night_audit, '删除', NULL, NULL, 'hotel_management_night_audit:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_night_audit, 0);

-- 酒店管理系统 / 其他 / 营业日报（daily_report）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '营业日报', '/hotel_management/other/daily_report/list', 'daily_report/index', 'hotel_management_daily_report:list', 2, 1, 1, 0);
SET @menu_daily_report = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_daily_report, '新增', NULL, NULL, 'hotel_management_daily_report:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_daily_report, '修改', NULL, NULL, 'hotel_management_daily_report:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_daily_report, '删除', NULL, NULL, 'hotel_management_daily_report:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_daily_report, 0);

COMMIT;
