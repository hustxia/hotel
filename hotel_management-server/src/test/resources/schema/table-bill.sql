-- 客人账单 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS bill (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  bill_no varchar(32) NOT NULL DEFAULT NULL COMMENT '账单号',
  check_in_id bigint DEFAULT NULL COMMENT '入住单',
  guest_id bigint DEFAULT NULL COMMENT '客人',
  total_amount decimal(12,2) DEFAULT NULL COMMENT '应收金额',
  paid_amount decimal(12,2) DEFAULT NULL COMMENT '已收金额',
  discount_amount decimal(12,2) DEFAULT NULL COMMENT '优惠金额',
  bill_status varchar(16) DEFAULT NULL COMMENT '账单状态:未结=1,已结=2,挂账=3,已作废=4',
  settle_time datetime DEFAULT NULL COMMENT '结账时间',
  cashier_name varchar(64) DEFAULT NULL COMMENT '收银员',
  remark varchar(500) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
