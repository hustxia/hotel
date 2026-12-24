-- 预订房间明细 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS reservation_room (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  reservation_id bigint DEFAULT NULL COMMENT '预订',
  room_id bigint DEFAULT NULL COMMENT '房间',
  room_type_id bigint DEFAULT NULL COMMENT '房型',
  daily_price decimal(10,2) DEFAULT NULL COMMENT '房价',
  lock_flag varchar(8) DEFAULT NULL COMMENT '是否锁定:锁房=1,不锁=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
