-- 预订渠道 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS channel (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  channel_name varchar(64) NOT NULL DEFAULT NULL COMMENT '渠道名称',
  channel_type varchar(16) DEFAULT NULL COMMENT '渠道类型:直客=1,OTA=2,旅行社=3,协议单位=4',
  commission_rate decimal(5,2) DEFAULT NULL COMMENT '佣金比例（如 0.15）',
  contact_phone varchar(32) DEFAULT NULL COMMENT '联系电话',
  status varchar(16) DEFAULT NULL COMMENT '状态:启用=1,停用=0',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
