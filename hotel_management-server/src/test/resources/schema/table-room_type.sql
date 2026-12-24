-- 房型 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS room_type (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  hotel_id bigint DEFAULT NULL COMMENT '所属酒店',
  type_code varchar(32) NOT NULL DEFAULT NULL COMMENT '房型编码',
  type_name varchar(64) NOT NULL DEFAULT NULL COMMENT '房型名称',
  bed_type varchar(16) DEFAULT NULL COMMENT '床型:大床=1,双床=2,单床=3,亲子=4',
  area decimal(6,2) DEFAULT NULL COMMENT '面积（平方米）',
  max_guest int DEFAULT NULL COMMENT '可住人数',
  window_flag varchar(8) DEFAULT NULL COMMENT '有无窗:有窗=1,无窗=0',
  list_price decimal(10,2) DEFAULT NULL COMMENT '挂牌价',
  description varchar(500) DEFAULT NULL COMMENT '房型说明',
  status varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
