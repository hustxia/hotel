package com.hotel_management.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 员工排班
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("shift_schedule")
public class ShiftSchedule extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 员工
     */
    private Long employeeId;

    /**
     * 排班日期
     */
    private LocalDate shiftDate;

    /**
     * 班次:早班=1,中班=2,晚班=3,夜班=4,休息=5
     */
    private String shiftType;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 状态:正常=1,调班=2,请假=3,缺勤=4
     */
    private String scheduleStatus;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}