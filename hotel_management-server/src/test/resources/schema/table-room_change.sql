-- 换房记录 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS room_change (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  check_in_id bigint DEFAULT NULL COMMENT '入住单',
  old_room_id bigint DEFAULT NULL COMMENT '原房间',
  new_room_id bigint DEFAULT NULL COMMENT '新房间',
  change_type varchar(16) DEFAULT NULL COMMENT '换房类型:升级=1,降级=2,维修=3,其他=4',
  change_time datetime DEFAULT NULL COMMENT '换房时间',
  price_diff decimal(10,2) DEFAULT NULL COMMENT '差价',
  operator_name varchar(64) DEFAULT NULL COMMENT '经办人',
  change_reason varchar(255) DEFAULT NULL COMMENT '换房原因',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
