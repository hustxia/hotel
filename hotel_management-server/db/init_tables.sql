-- init_tables.sql 由代码生成器 V7.3 自动生成（源库：hotel_management）
SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS `hotel_management` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `hotel_management`;

CREATE TABLE `hotel_info` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `hotel_name` varchar(100) NOT NULL COMMENT '酒店名称',
  `hotel_code` varchar(32) NOT NULL COMMENT '酒店编码',
  `star_level` varchar(16) DEFAULT NULL COMMENT '星级:五星=5,四星=4,三星=3,精品=7',
  `address` varchar(255) DEFAULT NULL COMMENT '酒店地址',
  `contact_phone` varchar(32) DEFAULT NULL COMMENT '联系电话',
  `open_date` date DEFAULT NULL COMMENT '开业日期',
  `room_total` int DEFAULT NULL COMMENT '客房总数',
  `intro` varchar(500) DEFAULT NULL COMMENT '酒店简介',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:营业中=1,停业=0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_hotel_code` (`hotel_code`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='酒店信息';

CREATE TABLE `hotel_building` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `hotel_id` bigint DEFAULT NULL COMMENT '所属酒店',
  `building_name` varchar(64) NOT NULL COMMENT '楼栋名称',
  `building_code` varchar(32) DEFAULT NULL COMMENT '楼栋编码',
  `floor_count` int DEFAULT NULL COMMENT '楼层数',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='酒店楼栋';

CREATE TABLE `room_type` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `hotel_id` bigint DEFAULT NULL COMMENT '所属酒店',
  `type_code` varchar(32) NOT NULL COMMENT '房型编码',
  `type_name` varchar(64) NOT NULL COMMENT '房型名称',
  `bed_type` varchar(16) DEFAULT NULL COMMENT '床型:大床=1,双床=2,单床=3,亲子=4',
  `area` decimal(6,2) DEFAULT NULL COMMENT '面积（平方米）',
  `max_guest` int DEFAULT NULL COMMENT '可住人数',
  `window_flag` varchar(8) DEFAULT NULL COMMENT '有无窗:有窗=1,无窗=0',
  `list_price` decimal(10,2) DEFAULT NULL COMMENT '挂牌价',
  `description` varchar(500) DEFAULT NULL COMMENT '房型说明',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='房型';

CREATE TABLE `room` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `building_id` bigint DEFAULT NULL COMMENT '所属楼栋',
  `room_type_id` bigint DEFAULT NULL COMMENT '所属房型',
  `room_no` varchar(32) NOT NULL COMMENT '房号',
  `floor_no` int DEFAULT NULL COMMENT '楼层',
  `orientation` varchar(16) DEFAULT NULL COMMENT '朝向:朝南=1,朝北=2,朝东=3,朝西=4',
  `room_status` varchar(16) DEFAULT NULL COMMENT '房态:空净=1,已住=2,待清洁=3,维修中=4,自用房=5',
  `sale_flag` varchar(8) DEFAULT NULL COMMENT '可售标记:可售=1,不可售=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_room_no` (`room_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客房房间';

CREATE TABLE `room_price` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `room_type_id` bigint DEFAULT NULL COMMENT '房型',
  `price_date` date NOT NULL COMMENT '价格日期',
  `sale_price` decimal(10,2) DEFAULT NULL COMMENT '售价',
  `room_count` int DEFAULT NULL COMMENT '可售房量',
  `price_type` varchar(16) DEFAULT NULL COMMENT '价格类型:平日=1,周末=2,节假日=3,协议=4',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:生效=1,失效=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='房价日历';

CREATE TABLE `guest` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `guest_name` varchar(64) NOT NULL COMMENT '客人姓名',
  `gender` varchar(8) DEFAULT NULL COMMENT '性别:男=1,女=2',
  `id_card_type` varchar(16) DEFAULT NULL COMMENT '证件类型:身份证=1,护照=2,港澳通行证=3,台胞证=4',
  `id_card_no` varchar(64) DEFAULT NULL COMMENT '证件号码',
  `mobile` varchar(32) DEFAULT NULL COMMENT '手机号码',
  `birthday` date DEFAULT NULL COMMENT '出生日期',
  `address` varchar(255) DEFAULT NULL COMMENT '联系地址',
  `guest_source` varchar(16) DEFAULT NULL COMMENT '客源类型:散客=1,会员=2,协议单位=3,团队=4',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客人档案';

CREATE TABLE `member_level` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `level_name` varchar(64) NOT NULL COMMENT '等级名称',
  `level_code` varchar(32) DEFAULT NULL COMMENT '等级编码',
  `discount_rate` decimal(5,2) DEFAULT NULL COMMENT '折扣率（如 0.90）',
  `point_threshold` int DEFAULT NULL COMMENT '积分门槛',
  `benefit` varchar(500) DEFAULT NULL COMMENT '会员权益',
  `sort_no` int DEFAULT NULL COMMENT '排序号',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='会员等级';

CREATE TABLE `member` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `guest_id` bigint DEFAULT NULL COMMENT '客人档案',
  `level_id` bigint DEFAULT NULL COMMENT '会员等级',
  `card_no` varchar(64) NOT NULL COMMENT '会员卡号',
  `points` int DEFAULT NULL COMMENT '积分余额',
  `balance` decimal(12,2) DEFAULT NULL COMMENT '储值余额',
  `join_date` date DEFAULT NULL COMMENT '入会日期',
  `expire_date` date DEFAULT NULL COMMENT '有效期至',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:正常=1,冻结=2,注销=3',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_card_no` (`card_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='会员信息';

CREATE TABLE `corporate` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `corp_name` varchar(128) NOT NULL COMMENT '协议单位名称',
  `contact_name` varchar(64) DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(32) DEFAULT NULL COMMENT '联系电话',
  `discount_rate` decimal(5,2) DEFAULT NULL COMMENT '协议折扣（如 0.85）',
  `settle_type` varchar(16) DEFAULT NULL COMMENT '结算方式:现结=1,月结=2,季结=3',
  `credit_limit` decimal(12,2) DEFAULT NULL COMMENT '授信额度',
  `start_date` date DEFAULT NULL COMMENT '协议开始日期',
  `end_date` date DEFAULT NULL COMMENT '协议结束日期',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:有效=1,失效=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='协议单位';

CREATE TABLE `channel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `channel_name` varchar(64) NOT NULL COMMENT '渠道名称',
  `channel_type` varchar(16) DEFAULT NULL COMMENT '渠道类型:直客=1,OTA=2,旅行社=3,协议单位=4',
  `commission_rate` decimal(5,2) DEFAULT NULL COMMENT '佣金比例（如 0.15）',
  `contact_phone` varchar(32) DEFAULT NULL COMMENT '联系电话',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='预订渠道';

CREATE TABLE `reservation` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `reservation_no` varchar(32) NOT NULL COMMENT '预订号',
  `guest_id` bigint DEFAULT NULL COMMENT '客人',
  `room_type_id` bigint DEFAULT NULL COMMENT '房型',
  `channel_id` bigint DEFAULT NULL COMMENT '预订渠道',
  `corporate_id` bigint DEFAULT NULL COMMENT '协议单位',
  `room_count` int DEFAULT NULL COMMENT '预订间数',
  `arrive_date` date DEFAULT NULL COMMENT '预计到店日期',
  `leave_date` date DEFAULT NULL COMMENT '预计离店日期',
  `daily_price` decimal(10,2) DEFAULT NULL COMMENT '预订房价',
  `deposit` decimal(10,2) DEFAULT NULL COMMENT '预订定金',
  `reserve_status` varchar(16) DEFAULT NULL COMMENT '预订状态:待确认=1,已确认=2,已入住=3,已取消=4,未到=5',
  `contact_phone` varchar(32) DEFAULT NULL COMMENT '联系电话',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_reservation_no` (`reservation_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客房预订';

CREATE TABLE `reservation_room` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `reservation_id` bigint DEFAULT NULL COMMENT '预订',
  `room_id` bigint DEFAULT NULL COMMENT '房间',
  `room_type_id` bigint DEFAULT NULL COMMENT '房型',
  `daily_price` decimal(10,2) DEFAULT NULL COMMENT '房价',
  `lock_flag` varchar(8) DEFAULT NULL COMMENT '是否锁定:锁房=1,不锁=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='预订房间明细';

CREATE TABLE `check_in` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `checkin_no` varchar(32) NOT NULL COMMENT '入住单号',
  `reservation_id` bigint DEFAULT NULL COMMENT '关联预订',
  `guest_id` bigint DEFAULT NULL COMMENT '主客人',
  `room_id` bigint DEFAULT NULL COMMENT '房间',
  `room_type_id` bigint DEFAULT NULL COMMENT '房型',
  `arrive_time` datetime DEFAULT NULL COMMENT '入住时间',
  `leave_time` datetime DEFAULT NULL COMMENT '实际离店时间',
  `plan_leave_time` datetime DEFAULT NULL COMMENT '预计离店时间',
  `guest_count` int DEFAULT NULL COMMENT '入住人数',
  `daily_price` decimal(10,2) DEFAULT NULL COMMENT '房价',
  `deposit` decimal(10,2) DEFAULT NULL COMMENT '押金',
  `checkin_status` varchar(16) DEFAULT NULL COMMENT '入住状态:在住=1,已离店=2,已退房=3,已取消=4',
  `operator_name` varchar(64) DEFAULT NULL COMMENT '办理人',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_checkin_no` (`checkin_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='入住登记单';

CREATE TABLE `check_in_guest` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `check_in_id` bigint DEFAULT NULL COMMENT '入住单',
  `guest_id` bigint DEFAULT NULL COMMENT '同住客人',
  `guest_name` varchar(64) DEFAULT NULL COMMENT '姓名',
  `id_card_no` varchar(64) DEFAULT NULL COMMENT '证件号码',
  `relation` varchar(32) DEFAULT NULL COMMENT '与主客关系',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='同住人登记';

CREATE TABLE `room_change` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `check_in_id` bigint DEFAULT NULL COMMENT '入住单',
  `old_room_id` bigint DEFAULT NULL COMMENT '原房间',
  `new_room_id` bigint DEFAULT NULL COMMENT '新房间',
  `change_type` varchar(16) DEFAULT NULL COMMENT '换房类型:升级=1,降级=2,维修=3,其他=4',
  `change_time` datetime DEFAULT NULL COMMENT '换房时间',
  `price_diff` decimal(10,2) DEFAULT NULL COMMENT '差价',
  `operator_name` varchar(64) DEFAULT NULL COMMENT '经办人',
  `change_reason` varchar(255) DEFAULT NULL COMMENT '换房原因',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='换房记录';

CREATE TABLE `bill` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `bill_no` varchar(32) NOT NULL COMMENT '账单号',
  `check_in_id` bigint DEFAULT NULL COMMENT '入住单',
  `guest_id` bigint DEFAULT NULL COMMENT '客人',
  `total_amount` decimal(12,2) DEFAULT NULL COMMENT '应收金额',
  `paid_amount` decimal(12,2) DEFAULT NULL COMMENT '已收金额',
  `discount_amount` decimal(12,2) DEFAULT NULL COMMENT '优惠金额',
  `bill_status` varchar(16) DEFAULT NULL COMMENT '账单状态:未结=1,已结=2,挂账=3,已作废=4',
  `settle_time` datetime DEFAULT NULL COMMENT '结账时间',
  `cashier_name` varchar(64) DEFAULT NULL COMMENT '收银员',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_bill_no` (`bill_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客人账单';

CREATE TABLE `bill_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `bill_id` bigint DEFAULT NULL COMMENT '账单',
  `item_type` varchar(16) DEFAULT NULL COMMENT '项目类型:房费=1,餐饮=2,迷你吧=3,洗衣=4,赔偿=5,其他=6',
  `item_name` varchar(128) DEFAULT NULL COMMENT '项目名称',
  `quantity` decimal(10,2) DEFAULT NULL COMMENT '数量',
  `unit_price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `amount` decimal(12,2) DEFAULT NULL COMMENT '金额',
  `post_time` datetime DEFAULT NULL COMMENT '入账时间',
  `operator_name` varchar(64) DEFAULT NULL COMMENT '入账人',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='账单消费明细';

CREATE TABLE `payment` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `payment_no` varchar(32) NOT NULL COMMENT '收款单号',
  `bill_id` bigint DEFAULT NULL COMMENT '账单',
  `pay_type` varchar(16) DEFAULT NULL COMMENT '收款方式:现金=1,微信=2,支付宝=3,银行卡=4,挂账=5,储值=6',
  `pay_amount` decimal(12,2) DEFAULT NULL COMMENT '收款金额',
  `pay_time` datetime DEFAULT NULL COMMENT '收款时间',
  `trade_no` varchar(64) DEFAULT NULL COMMENT '交易流水号',
  `cashier_name` varchar(64) DEFAULT NULL COMMENT '收款人',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_payment_no` (`payment_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='收款单';

CREATE TABLE `refund` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `refund_no` varchar(32) NOT NULL COMMENT '退款单号',
  `bill_id` bigint DEFAULT NULL COMMENT '账单',
  `refund_type` varchar(16) DEFAULT NULL COMMENT '退款方式:现金=1,微信=2,支付宝=3,银行卡=4',
  `refund_amount` decimal(12,2) DEFAULT NULL COMMENT '退款金额',
  `refund_time` datetime DEFAULT NULL COMMENT '退款时间',
  `audit_status` varchar(16) DEFAULT NULL COMMENT '审核状态:待审核=1,已通过=2,已驳回=3',
  `refund_reason` varchar(255) DEFAULT NULL COMMENT '退款原因',
  `operator_name` varchar(64) DEFAULT NULL COMMENT '经办人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_refund_no` (`refund_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='退款单';

CREATE TABLE `housekeeping_task` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `room_id` bigint DEFAULT NULL COMMENT '房间',
  `task_type` varchar(16) DEFAULT NULL COMMENT '任务类型:退房清洁=1,日常打扫=2,深度保洁=3,布草更换=4',
  `priority` varchar(16) DEFAULT NULL COMMENT '优先级:普通=1,加急=2,特急=3',
  `task_status` varchar(16) DEFAULT NULL COMMENT '任务状态:待处理=1,处理中=2,已完成=3,已取消=4',
  `assign_employee_id` bigint DEFAULT NULL COMMENT '指派员工',
  `plan_time` datetime DEFAULT NULL COMMENT '计划时间',
  `finish_time` datetime DEFAULT NULL COMMENT '完成时间',
  `check_result` varchar(16) DEFAULT NULL COMMENT '检查结果:合格=1,不合格=2',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客房清洁任务';

CREATE TABLE `maintenance_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_no` varchar(32) NOT NULL COMMENT '工单号',
  `room_id` bigint DEFAULT NULL COMMENT '房间',
  `fault_type` varchar(16) DEFAULT NULL COMMENT '故障类型:水电=1,空调=2,家具=3,门锁=4,网络=5,其他=6',
  `fault_desc` varchar(500) DEFAULT NULL COMMENT '故障描述',
  `report_name` varchar(64) DEFAULT NULL COMMENT '报修人',
  `report_time` datetime DEFAULT NULL COMMENT '报修时间',
  `maintain_employee_id` bigint DEFAULT NULL COMMENT '维修员工',
  `order_status` varchar(16) DEFAULT NULL COMMENT '工单状态:待派单=1,维修中=2,已完成=3,已关闭=4',
  `finish_time` datetime DEFAULT NULL COMMENT '完成时间',
  `cost_amount` decimal(10,2) DEFAULT NULL COMMENT '维修费用',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='维修工单';

CREATE TABLE `lost_found` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `item_name` varchar(128) NOT NULL COMMENT '物品名称',
  `found_place` varchar(128) DEFAULT NULL COMMENT '拾获地点',
  `room_id` bigint DEFAULT NULL COMMENT '所在房间',
  `found_time` datetime DEFAULT NULL COMMENT '拾获时间',
  `found_by` varchar(64) DEFAULT NULL COMMENT '拾获人',
  `item_status` varchar(16) DEFAULT NULL COMMENT '物品状态:待认领=1,已认领=2,已上交=3,已处理=4',
  `claim_name` varchar(64) DEFAULT NULL COMMENT '认领人',
  `claim_phone` varchar(32) DEFAULT NULL COMMENT '认领电话',
  `claim_time` datetime DEFAULT NULL COMMENT '认领时间',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='失物招领';

CREATE TABLE `complaint` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `complaint_no` varchar(32) DEFAULT NULL COMMENT '投诉单号',
  `guest_id` bigint DEFAULT NULL COMMENT '客人',
  `check_in_id` bigint DEFAULT NULL COMMENT '入住单',
  `complaint_type` varchar(16) DEFAULT NULL COMMENT '投诉类型:服务态度=1,卫生=2,噪音=3,设施=4,收费=5,其他=6',
  `content` varchar(1000) DEFAULT NULL COMMENT '投诉内容',
  `handle_status` varchar(16) DEFAULT NULL COMMENT '处理状态:待处理=1,处理中=2,已解决=3,已关闭=4',
  `handle_employee_id` bigint DEFAULT NULL COMMENT '处理员工',
  `handle_result` varchar(500) DEFAULT NULL COMMENT '处理结果',
  `handle_time` datetime DEFAULT NULL COMMENT '处理时间',
  `satisfaction` varchar(16) DEFAULT NULL COMMENT '满意度:满意=1,一般=2,不满意=3',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='客人投诉';

CREATE TABLE `mini_bar_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `item_name` varchar(128) NOT NULL COMMENT '商品名称',
  `item_type` varchar(16) DEFAULT NULL COMMENT '商品类型:饮料=1,零食=2,酒水=3,日用品=4',
  `unit` varchar(16) DEFAULT NULL COMMENT '单位',
  `sale_price` decimal(10,2) DEFAULT NULL COMMENT '销售价',
  `cost_price` decimal(10,2) DEFAULT NULL COMMENT '成本价',
  `stock_qty` int DEFAULT NULL COMMENT '库存数量',
  `status` varchar(16) DEFAULT NULL COMMENT '状态:上架=1,下架=0',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='迷你吧商品';

CREATE TABLE `restaurant_order` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_no` varchar(32) NOT NULL COMMENT '餐饮单号',
  `check_in_id` bigint DEFAULT NULL COMMENT '入住单',
  `room_id` bigint DEFAULT NULL COMMENT '房间',
  `guest_id` bigint DEFAULT NULL COMMENT '客人',
  `order_type` varchar(16) DEFAULT NULL COMMENT '订单类型:早餐=1,午餐=2,晚餐=3,酒水=4,送餐=5',
  `total_amount` decimal(12,2) DEFAULT NULL COMMENT '订单金额',
  `order_status` varchar(16) DEFAULT NULL COMMENT '订单状态:待确认=1,制作中=2,已完成=3,已取消=4',
  `order_time` datetime DEFAULT NULL COMMENT '下单时间',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_order_no` (`order_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='餐饮消费单';

CREATE TABLE `restaurant_order_item` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `restaurant_order_id` bigint DEFAULT NULL COMMENT '餐饮单',
  `item_name` varchar(128) DEFAULT NULL COMMENT '菜品名称',
  `quantity` decimal(10,2) DEFAULT NULL COMMENT '数量',
  `unit_price` decimal(10,2) DEFAULT NULL COMMENT '单价',
  `amount` decimal(12,2) DEFAULT NULL COMMENT '金额',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='餐饮消费明细';

CREATE TABLE `employee` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `emp_no` varchar(32) NOT NULL COMMENT '工号',
  `emp_name` varchar(64) NOT NULL COMMENT '姓名',
  `department` varchar(16) DEFAULT NULL COMMENT '部门:前厅=1,客房=2,餐饮=3,工程=4,财务=5,安保=6',
  `position_name` varchar(64) DEFAULT NULL COMMENT '岗位',
  `mobile` varchar(32) DEFAULT NULL COMMENT '手机号码',
  `hire_date` date DEFAULT NULL COMMENT '入职日期',
  `emp_status` varchar(16) DEFAULT NULL COMMENT '在职状态:在职=1,离职=2,试用=3',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_emp_no` (`emp_no`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='员工信息';

CREATE TABLE `shift_schedule` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `employee_id` bigint DEFAULT NULL COMMENT '员工',
  `shift_date` date DEFAULT NULL COMMENT '排班日期',
  `shift_type` varchar(16) DEFAULT NULL COMMENT '班次:早班=1,中班=2,晚班=3,夜班=4,休息=5',
  `start_time` varchar(16) DEFAULT NULL COMMENT '开始时间',
  `end_time` varchar(16) DEFAULT NULL COMMENT '结束时间',
  `schedule_status` varchar(16) DEFAULT NULL COMMENT '状态:正常=1,调班=2,请假=3,缺勤=4',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='员工排班';

CREATE TABLE `night_audit` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `business_date` date NOT NULL COMMENT '营业日期',
  `start_time` datetime DEFAULT NULL COMMENT '夜审开始时间',
  `end_time` datetime DEFAULT NULL COMMENT '夜审结束时间',
  `audit_status` varchar(16) DEFAULT NULL COMMENT '夜审状态:未开始=1,进行中=2,已完成=3,异常=4',
  `abnormal_count` int DEFAULT NULL COMMENT '异常数量',
  `audit_result` varchar(500) DEFAULT NULL COMMENT '夜审结果',
  `audit_employee_id` bigint DEFAULT NULL COMMENT '审核员工',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='夜审记录';

CREATE TABLE `daily_report` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `report_date` date NOT NULL COMMENT '营业日期',
  `room_total` int DEFAULT NULL COMMENT '客房总数',
  `room_sold` int DEFAULT NULL COMMENT '已售房数',
  `room_available` int DEFAULT NULL COMMENT '可售房数',
  `occupancy_rate` decimal(6,2) DEFAULT NULL COMMENT '出租率（%）',
  `room_revenue` decimal(12,2) DEFAULT NULL COMMENT '房费收入',
  `other_revenue` decimal(12,2) DEFAULT NULL COMMENT '其他收入',
  `total_revenue` decimal(12,2) DEFAULT NULL COMMENT '营业总收入',
  `adr` decimal(10,2) DEFAULT NULL COMMENT '平均房价',
  `revpar` decimal(10,2) DEFAULT NULL COMMENT '每间可售房收入',
  `guest_arrivals` int DEFAULT NULL COMMENT '到店人数',
  `guest_departures` int DEFAULT NULL COMMENT '离店人数',
  `report_status` varchar(16) DEFAULT NULL COMMENT '状态:草稿=1,已审核=2',
  `remark` varchar(255) DEFAULT NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint DEFAULT NULL COMMENT '创建人',
  `update_by` bigint DEFAULT NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='营业日报';

