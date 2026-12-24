-- 入住登记单 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS check_in (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  checkin_no varchar(32) NOT NULL DEFAULT NULL COMMENT '入住单号',
  reservation_id bigint DEFAULT NULL COMMENT '关联预订',
  guest_id bigint DEFAULT NULL COMMENT '主客人',
  room_id bigint DEFAULT NULL COMMENT '房间',
  room_type_id bigint DEFAULT NULL COMMENT '房型',
  arrive_time datetime DEFAULT NULL COMMENT '入住时间',
  leave_time datetime DEFAULT NULL COMMENT '实际离店时间',
  plan_leave_time datetime DEFAULT NULL COMMENT '预计离店时间',
  guest_count int DEFAULT NULL COMMENT '入住人数',
  daily_price decimal(10,2) DEFAULT NULL COMMENT '房价',
  deposit decimal(10,2) DEFAULT NULL COMMENT '押金',
  checkin_status varchar(16) DEFAULT NULL COMMENT '入住状态:在住=1,已离店=2,已退房=3,已取消=4',
  operator_name varchar(64) DEFAULT NULL COMMENT '办理人',
  remark varchar(500) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
