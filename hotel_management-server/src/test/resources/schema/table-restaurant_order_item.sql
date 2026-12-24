-- 餐饮消费明细 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS restaurant_order_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  restaurant_order_id bigint DEFAULT NULL COMMENT '餐饮单',
  item_name varchar(128) DEFAULT NULL COMMENT '菜品名称',
  quantity decimal(10,2) DEFAULT NULL COMMENT '数量',
  unit_price decimal(10,2) DEFAULT NULL COMMENT '单价',
  amount decimal(12,2) DEFAULT NULL COMMENT '金额',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
