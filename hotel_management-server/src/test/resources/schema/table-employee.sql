-- 员工信息 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS employee (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  emp_no varchar(32) NOT NULL DEFAULT NULL COMMENT '工号',
  emp_name varchar(64) NOT NULL DEFAULT NULL COMMENT '姓名',
  department varchar(16) DEFAULT NULL COMMENT '部门:前厅=1,客房=2,餐饮=3,工程=4,财务=5,安保=6',
  position_name varchar(64) DEFAULT NULL COMMENT '岗位',
  mobile varchar(32) DEFAULT NULL COMMENT '手机号码',
  hire_date date DEFAULT NULL COMMENT '入职日期',
  emp_status varchar(16) DEFAULT NULL COMMENT '在职状态:在职=1,离职=2,试用=3',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
