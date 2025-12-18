package com.cnatii.mom.common.hanger.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 派工工序员工表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DispatchProcessPersonViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;


    /**
     * 部门主键
     * */
    private String deptId;

    /**
     * 部门名称
     * */
    private String deptName;

    /**
     * 员工上报数量
     * */
    private Integer personReportNum;

}
