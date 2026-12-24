-- 客房清洁任务 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS housekeeping_task (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  room_id bigint DEFAULT NULL COMMENT '房间',
  task_type varchar(16) DEFAULT NULL COMMENT '任务类型:退房清洁=1,日常打扫=2,深度保洁=3,布草更换=4',
  priority varchar(16) DEFAULT NULL COMMENT '优先级:普通=1,加急=2,特急=3',
  task_status varchar(16) DEFAULT NULL COMMENT '任务状态:待处理=1,处理中=2,已完成=3,已取消=4',
  assign_employee_id bigint DEFAULT NULL COMMENT '指派员工',
  plan_time datetime DEFAULT NULL COMMENT '计划时间',
  finish_time datetime DEFAULT NULL COMMENT '完成时间',
  check_result varchar(16) DEFAULT NULL COMMENT '检查结果:合格=1,不合格=2',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
