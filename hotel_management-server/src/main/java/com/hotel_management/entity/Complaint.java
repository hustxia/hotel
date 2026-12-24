package com.hotel_management.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客人投诉
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("complaint")
public class Complaint extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 投诉单号
     */
    private String complaintNo;

    /**
     * 客人
     */
    private Long guestId;

    /**
     * 入住单
     */
    private Long checkInId;

    /**
     * 投诉类型:服务态度=1,卫生=2,噪音=3,设施=4,收费=5,其他=6
     */
    private String complaintType;

    /**
     * 投诉内容
     */
    private String content;

    /**
     * 处理状态:待处理=1,处理中=2,已解决=3,已关闭=4
     */
    private String handleStatus;

    /**
     * 处理员工
     */
    private Long handleEmployeeId;

    /**
     * 处理结果
     */
    private String handleResult;

    /**
     * 处理时间
     */
    private LocalDateTime handleTime;

    /**
     * 满意度:满意=1,一般=2,不满意=3
     */
    private String satisfaction;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}