-- 餐饮消费单 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS restaurant_order (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  order_no varchar(32) NOT NULL DEFAULT NULL COMMENT '餐饮单号',
  check_in_id bigint DEFAULT NULL COMMENT '入住单',
  room_id bigint DEFAULT NULL COMMENT '房间',
  guest_id bigint DEFAULT NULL COMMENT '客人',
  order_type varchar(16) DEFAULT NULL COMMENT '订单类型:早餐=1,午餐=2,晚餐=3,酒水=4,送餐=5',
  total_amount decimal(12,2) DEFAULT NULL COMMENT '订单金额',
  order_status varchar(16) DEFAULT NULL COMMENT '订单状态:待确认=1,制作中=2,已完成=3,已取消=4',
  order_time datetime DEFAULT NULL COMMENT '下单时间',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
