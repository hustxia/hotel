-- 酒店楼栋 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS hotel_building (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  hotel_id bigint DEFAULT NULL COMMENT '所属酒店',
  building_name varchar(64) NOT NULL DEFAULT NULL COMMENT '楼栋名称',
  building_code varchar(32) DEFAULT NULL COMMENT '楼栋编码',
  floor_count int DEFAULT NULL COMMENT '楼层数',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
