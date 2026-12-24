-- 客房预订 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS reservation (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  reservation_no varchar(32) NOT NULL DEFAULT NULL COMMENT '预订号',
  guest_id bigint DEFAULT NULL COMMENT '客人',
  room_type_id bigint DEFAULT NULL COMMENT '房型',
  channel_id bigint DEFAULT NULL COMMENT '预订渠道',
  corporate_id bigint DEFAULT NULL COMMENT '协议单位',
  room_count int DEFAULT NULL COMMENT '预订间数',
  arrive_date date DEFAULT NULL COMMENT '预计到店日期',
  leave_date date DEFAULT NULL COMMENT '预计离店日期',
  daily_price decimal(10,2) DEFAULT NULL COMMENT '预订房价',
  deposit decimal(10,2) DEFAULT NULL COMMENT '预订定金',
  reserve_status varchar(16) DEFAULT NULL COMMENT '预订状态:待确认=1,已确认=2,已入住=3,已取消=4,未到=5',
  contact_phone varchar(32) DEFAULT NULL COMMENT '联系电话',
  remark varchar(500) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
