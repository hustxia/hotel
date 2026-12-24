-- 账单消费明细 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS bill_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  bill_id bigint DEFAULT NULL COMMENT '账单',
  item_type varchar(16) DEFAULT NULL COMMENT '项目类型:房费=1,餐饮=2,迷你吧=3,洗衣=4,赔偿=5,其他=6',
  item_name varchar(128) DEFAULT NULL COMMENT '项目名称',
  quantity decimal(10,2) DEFAULT NULL COMMENT '数量',
  unit_price decimal(10,2) DEFAULT NULL COMMENT '单价',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  post_time datetime DEFAULT NULL COMMENT '入账时间',
  operator_name varchar(64) DEFAULT NULL COMMENT '入账人',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
