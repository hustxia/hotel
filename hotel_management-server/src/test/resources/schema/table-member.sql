-- 会员信息 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS member (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  guest_id bigint DEFAULT NULL COMMENT '客人档案',
  level_id bigint DEFAULT NULL COMMENT '会员等级',
  card_no varchar(64) NOT NULL DEFAULT NULL COMMENT '会员卡号',
  points int DEFAULT NULL COMMENT '积分余额',
  balance decimal(12,2) DEFAULT NULL COMMENT '储值余额',
  join_date date DEFAULT NULL COMMENT '入会日期',
  expire_date date DEFAULT NULL COMMENT '有效期至',
  status varchar(16) DEFAULT NULL COMMENT '状态:正常=1,冻结=2,注销=3',
  remark varchar(255) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
