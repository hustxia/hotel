package com.hotel_management.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客房清洁任务
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("housekeeping_task")
public class HousekeepingTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 房间
     */
    private Long roomId;

    /**
     * 任务类型:退房清洁=1,日常打扫=2,深度保洁=3,布草更换=4
     */
    private String taskType;

    /**
     * 优先级:普通=1,加急=2,特急=3
     */
    private String priority;

    /**
     * 任务状态:待处理=1,处理中=2,已完成=3,已取消=4
     */
    private String taskStatus;

    /**
     * 指派员工
     */
    private Long assignEmployeeId;

    /**
     * 计划时间
     */
    private LocalDateTime planTime;

    /**
     * 完成时间
     */
    private LocalDateTime finishTime;

    /**
     * 检查结果:合格=1,不合格=2
     */
    private String checkResult;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}