-- 客房房间 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS room (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  building_id bigint DEFAULT NULL COMMENT '所属楼栋',
  room_type_id bigint DEFAULT NULL COMMENT '所属房型',
  room_no varchar(32) NOT NULL DEFAULT NULL COMMENT '房号',
  floor_no int DEFAULT NULL COMMENT '楼层',
  orientation varchar(16) DEFAULT NULL COMMENT '朝向:朝南=1,朝北=2,朝东=3,朝西=4',
  room_status varchar(16) DEFAULT NULL COMMENT '房态:空净=1,已住=2,待清洁=3,维修中=4,自用房=5',
  sale_flag varchar(8) DEFAULT NULL COMMENT '可售标记:可售=1,不可售=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
