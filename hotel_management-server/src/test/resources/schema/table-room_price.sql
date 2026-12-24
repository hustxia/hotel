-- 房价日历 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS room_price (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  room_type_id bigint DEFAULT NULL COMMENT '房型',
  price_date date NOT NULL DEFAULT NULL COMMENT '价格日期',
  sale_price decimal(10,2) DEFAULT NULL COMMENT '售价',
  room_count int DEFAULT NULL COMMENT '可售房量',
  price_type varchar(16) DEFAULT NULL COMMENT '价格类型:平日=1,周末=2,节假日=3,协议=4',
  status varchar(16) DEFAULT NULL COMMENT '状态:生效=1,失效=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
