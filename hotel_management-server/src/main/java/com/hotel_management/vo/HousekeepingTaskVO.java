package com.hotel_management.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客房清洁任务 VO
 */
@Data
public class HousekeepingTaskVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long roomId;
    private String taskType;
    private String priority;
    private String taskStatus;
    private Long assignEmployeeId;
    private LocalDateTime planTime;
    private LocalDateTime finishTime;
    private String checkResult;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}