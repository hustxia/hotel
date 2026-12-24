-- 员工排班 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS shift_schedule (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  employee_id bigint DEFAULT NULL COMMENT '员工',
  shift_date date DEFAULT NULL COMMENT '排班日期',
  shift_type varchar(16) DEFAULT NULL COMMENT '班次:早班=1,中班=2,晚班=3,夜班=4,休息=5',
  start_time varchar(16) DEFAULT NULL COMMENT '开始时间',
  end_time varchar(16) DEFAULT NULL COMMENT '结束时间',
  schedule_status varchar(16) DEFAULT NULL COMMENT '状态:正常=1,调班=2,请假=3,缺勤=4',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
