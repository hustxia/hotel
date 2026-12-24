-- 迷你吧商品 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS mini_bar_item (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  item_name varchar(128) NOT NULL DEFAULT NULL COMMENT '商品名称',
  item_type varchar(16) DEFAULT NULL COMMENT '商品类型:饮料=1,零食=2,酒水=3,日用品=4',
  unit varchar(16) DEFAULT NULL COMMENT '单位',
  sale_price decimal(10,2) DEFAULT NULL COMMENT '销售价',
  cost_price decimal(10,2) DEFAULT NULL COMMENT '成本价',
  stock_qty int DEFAULT NULL COMMENT '库存数量',
  status varchar(16) DEFAULT NULL COMMENT '状态:上架=1,下架=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
