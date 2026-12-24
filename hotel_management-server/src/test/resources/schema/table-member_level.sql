-- 会员等级 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS member_level (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  level_name varchar(64) NOT NULL DEFAULT NULL COMMENT '等级名称',
  level_code varchar(32) DEFAULT NULL COMMENT '等级编码',
  discount_rate decimal(5,2) DEFAULT NULL COMMENT '折扣率（如 0.90）',
  point_threshold int DEFAULT NULL COMMENT '积分门槛',
  benefit varchar(500) DEFAULT NULL COMMENT '会员权益',
  sort_no int DEFAULT NULL COMMENT '排序号',
  status varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
