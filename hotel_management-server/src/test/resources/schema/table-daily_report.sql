-- 营业日报 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS daily_report (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  report_date date NOT NULL DEFAULT NULL COMMENT '营业日期',
  room_total int DEFAULT NULL COMMENT '客房总数',
  room_sold int DEFAULT NULL COMMENT '已售房数',
  room_available int DEFAULT NULL COMMENT '可售房数',
  occupancy_rate decimal(6,2) DEFAULT NULL COMMENT '出租率（%）',
  room_revenue decimal(12,2) DEFAULT NULL COMMENT '房费收入',
  other_revenue decimal(12,2) DEFAULT NULL COMMENT '其他收入',
  total_revenue decimal(12,2) DEFAULT NULL COMMENT '营业总收入',
  adr decimal(10,2) DEFAULT NULL COMMENT '平均房价',
  revpar decimal(10,2) DEFAULT NULL COMMENT '每间可售房收入',
  guest_arrivals int DEFAULT NULL COMMENT '到店人数',
  guest_departures int DEFAULT NULL COMMENT '离店人数',
  report_status varchar(16) DEFAULT NULL COMMENT '状态:草稿=1,已审核=2',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
