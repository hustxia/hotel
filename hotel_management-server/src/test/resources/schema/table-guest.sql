-- 客人档案 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS guest (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  guest_name varchar(64) NOT NULL DEFAULT NULL COMMENT '客人姓名',
  gender varchar(8) DEFAULT NULL COMMENT '性别:男=1,女=2',
  id_card_type varchar(16) DEFAULT NULL COMMENT '证件类型:身份证=1,护照=2,港澳通行证=3,台胞证=4',
  id_card_no varchar(64) DEFAULT NULL COMMENT '证件号码',
  mobile varchar(32) DEFAULT NULL COMMENT '手机号码',
  birthday date DEFAULT NULL COMMENT '出生日期',
  address varchar(255) DEFAULT NULL COMMENT '联系地址',
  guest_source varchar(16) DEFAULT NULL COMMENT '客源类型:散客=1,会员=2,协议单位=3,团队=4',
  remark varchar(500) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
