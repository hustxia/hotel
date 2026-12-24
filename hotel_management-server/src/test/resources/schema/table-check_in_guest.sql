-- 同住人登记 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS check_in_guest (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  check_in_id bigint DEFAULT NULL COMMENT '入住单',
  guest_id bigint DEFAULT NULL COMMENT '同住客人',
  guest_name varchar(64) DEFAULT NULL COMMENT '姓名',
  id_card_no varchar(64) DEFAULT NULL COMMENT '证件号码',
  relation varchar(32) DEFAULT NULL COMMENT '与主客关系',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
