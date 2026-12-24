package com.hotel_management.entity;

import java.time.LocalDateTime;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 夜审记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("night_audit")
public class NightAudit extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 营业日期
     */
    private LocalDate businessDate;

    /**
     * 夜审开始时间
     */
    private LocalDateTime startTime;

    /**
     * 夜审结束时间
     */
    private LocalDateTime endTime;

    /**
     * 夜审状态:未开始=1,进行中=2,已完成=3,异常=4
     */
    private String auditStatus;

    /**
     * 异常数量
     */
    private Integer abnormalCount;

    /**
     * 夜审结果
     */
    private String auditResult;

    /**
     * 审核员工
     */
    private Long auditEmployeeId;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}