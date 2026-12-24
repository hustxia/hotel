-- 客人投诉 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS complaint (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  complaint_no varchar(32) DEFAULT NULL COMMENT '投诉单号',
  guest_id bigint DEFAULT NULL COMMENT '客人',
  check_in_id bigint DEFAULT NULL COMMENT '入住单',
  complaint_type varchar(16) DEFAULT NULL COMMENT '投诉类型:服务态度=1,卫生=2,噪音=3,设施=4,收费=5,其他=6',
  content varchar(1000) DEFAULT NULL COMMENT '投诉内容',
  handle_status varchar(16) DEFAULT NULL COMMENT '处理状态:待处理=1,处理中=2,已解决=3,已关闭=4',
  handle_employee_id bigint DEFAULT NULL COMMENT '处理员工',
  handle_result varchar(500) DEFAULT NULL COMMENT '处理结果',
  handle_time datetime DEFAULT NULL COMMENT '处理时间',
  satisfaction varchar(16) DEFAULT NULL COMMENT '满意度:满意=1,一般=2,不满意=3',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
