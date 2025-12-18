package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 派工工序员工表
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class DispatchProcessPerson extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 派工主键
     */
    private String dispatchId;


    /**
     * 派工工序主键
     */
    private String dispatchProcessId;


    /**
     * 启用标识(0-关闭,1-启用)
     */
    private Integer openFlag;


    /**
     * 员工主键
     */
    private String userId;


    /**
     * 员工名称
     */
    private String userName;


    /**
     * 员工工号
     */
    private String userWorkNo;


    /**
     * 分配比例
     */
    private BigDecimal allocationRatio;


    /**
     * 部门主键
     * */
    private String deptId;

    /**
     * 部门名称
     * */
    private String deptName;
}
