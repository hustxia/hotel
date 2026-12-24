-- 酒店信息 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS hotel_info (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  hotel_name varchar(100) NOT NULL DEFAULT NULL COMMENT '酒店名称',
  hotel_code varchar(32) NOT NULL DEFAULT NULL COMMENT '酒店编码',
  star_level varchar(16) DEFAULT NULL COMMENT '星级:五星=5,四星=4,三星=3,精品=7',
  address varchar(255) DEFAULT NULL COMMENT '酒店地址',
  contact_phone varchar(32) DEFAULT NULL COMMENT '联系电话',
  open_date date DEFAULT NULL COMMENT '开业日期',
  room_total int DEFAULT NULL COMMENT '客房总数',
  intro varchar(500) DEFAULT NULL COMMENT '酒店简介',
  status varchar(16) DEFAULT NULL COMMENT '状态:营业中=1,停业=0',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
