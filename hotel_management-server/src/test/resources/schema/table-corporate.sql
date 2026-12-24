-- 协议单位 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS corporate (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  corp_name varchar(128) NOT NULL DEFAULT NULL COMMENT '协议单位名称',
  contact_name varchar(64) DEFAULT NULL COMMENT '联系人',
  contact_phone varchar(32) DEFAULT NULL COMMENT '联系电话',
  discount_rate decimal(5,2) DEFAULT NULL COMMENT '协议折扣（如 0.85）',
  settle_type varchar(16) DEFAULT NULL COMMENT '结算方式:现结=1,月结=2,季结=3',
  credit_limit decimal(12,2) DEFAULT NULL COMMENT '授信额度',
  start_date date DEFAULT NULL COMMENT '协议开始日期',
  end_date date DEFAULT NULL COMMENT '协议结束日期',
  status varchar(16) DEFAULT NULL COMMENT '状态:有效=1,失效=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
