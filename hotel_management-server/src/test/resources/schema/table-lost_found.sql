-- 失物招领 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS lost_found (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  item_name varchar(128) NOT NULL DEFAULT NULL COMMENT '物品名称',
  found_place varchar(128) DEFAULT NULL COMMENT '拾获地点',
  room_id bigint DEFAULT NULL COMMENT '所在房间',
  found_time datetime DEFAULT NULL COMMENT '拾获时间',
  found_by varchar(64) DEFAULT NULL COMMENT '拾获人',
  item_status varchar(16) DEFAULT NULL COMMENT '物品状态:待认领=1,已认领=2,已上交=3,已处理=4',
  claim_name varchar(64) DEFAULT NULL COMMENT '认领人',
  claim_phone varchar(32) DEFAULT NULL COMMENT '认领电话',
  claim_time datetime DEFAULT NULL COMMENT '认领时间',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
