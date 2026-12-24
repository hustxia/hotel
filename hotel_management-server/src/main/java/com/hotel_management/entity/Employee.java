package com.hotel_management.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hotel_management.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 员工信息
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("employee")
public class Employee extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工号
     */
    private String empNo;

    /**
     * 姓名
     */
    private String empName;

    /**
     * 部门:前厅=1,客房=2,餐饮=3,工程=4,财务=5,安保=6
     */
    private String department;

    /**
     * 岗位
     */
    private String positionName;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 入职日期
     */
    private LocalDate hireDate;

    /**
     * 在职状态:在职=1,离职=2,试用=3
     */
    private String empStatus;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}