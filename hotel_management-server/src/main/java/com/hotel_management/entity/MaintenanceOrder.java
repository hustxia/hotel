package com.hotel_management.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 维修工单
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("maintenance_order")
public class MaintenanceOrder extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工单号
     */
    private String orderNo;

    /**
     * 房间
     */
    private Long roomId;

    /**
     * 故障类型:水电=1,空调=2,家具=3,门锁=4,网络=5,其他=6
     */
    private String faultType;

    /**
     * 故障描述
     */
    private String faultDesc;

    /**
     * 报修人
     */
    private String reportName;

    /**
     * 报修时间
     */
    private LocalDateTime reportTime;

    /**
     * 维修员工
     */
    private Long maintainEmployeeId;

    /**
     * 工单状态:待派单=1,维修中=2,已完成=3,已关闭=4
     */
    private String orderStatus;

    /**
     * 完成时间
     */
    private LocalDateTime finishTime;

    /**
     * 维修费用
     */
    private BigDecimal costAmount;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}