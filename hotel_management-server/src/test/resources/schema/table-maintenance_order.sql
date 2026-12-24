-- 维修工单 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS maintenance_order (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  order_no varchar(32) NOT NULL DEFAULT NULL COMMENT '工单号',
  room_id bigint DEFAULT NULL COMMENT '房间',
  fault_type varchar(16) DEFAULT NULL COMMENT '故障类型:水电=1,空调=2,家具=3,门锁=4,网络=5,其他=6',
  fault_desc varchar(500) DEFAULT NULL COMMENT '故障描述',
  report_name varchar(64) DEFAULT NULL COMMENT '报修人',
  report_time datetime DEFAULT NULL COMMENT '报修时间',
  maintain_employee_id bigint DEFAULT NULL COMMENT '维修员工',
  order_status varchar(16) DEFAULT NULL COMMENT '工单状态:待派单=1,维修中=2,已完成=3,已关闭=4',
  finish_time datetime DEFAULT NULL COMMENT '完成时间',
  cost_amount decimal(10,2) DEFAULT NULL COMMENT '维修费用',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
