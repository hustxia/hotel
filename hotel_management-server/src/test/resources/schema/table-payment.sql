-- 收款单 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS payment (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  payment_no varchar(32) NOT NULL DEFAULT NULL COMMENT '收款单号',
  bill_id bigint DEFAULT NULL COMMENT '账单',
  pay_type varchar(16) DEFAULT NULL COMMENT '收款方式:现金=1,微信=2,支付宝=3,银行卡=4,挂账=5,储值=6',
  pay_amount decimal(12,2) DEFAULT NULL COMMENT '收款金额',
  pay_time datetime DEFAULT NULL COMMENT '收款时间',
  trade_no varchar(64) DEFAULT NULL COMMENT '交易流水号',
  cashier_name varchar(64) DEFAULT NULL COMMENT '收款人',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
