-- 夜审记录 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS night_audit (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  business_date date NOT NULL DEFAULT NULL COMMENT '营业日期',
  start_time datetime DEFAULT NULL COMMENT '夜审开始时间',
  end_time datetime DEFAULT NULL COMMENT '夜审结束时间',
  audit_status varchar(16) DEFAULT NULL COMMENT '夜审状态:未开始=1,进行中=2,已完成=3,异常=4',
  abnormal_count int DEFAULT NULL COMMENT '异常数量',
  audit_result varchar(500) DEFAULT NULL COMMENT '夜审结果',
  audit_employee_id bigint DEFAULT NULL COMMENT '审核员工',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
