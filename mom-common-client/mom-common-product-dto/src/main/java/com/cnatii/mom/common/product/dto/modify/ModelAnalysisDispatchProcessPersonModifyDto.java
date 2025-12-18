package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序派工员工表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelAnalysisDispatchProcessPersonModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
    private Boolean openFlag;

    /**
     * 部门主键
     */
    private String deptId;

    /**
     * 部门名称
     */
    private String deptName;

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
     * 工序主键
     */
    private String processId;


    /**
     * 工序编码
     */
    private String processCode;


    /**
     * 工序名称
     */
    private String processName;

    /**
     * 派工主键
     */
    private List<String> dispatchIdList;
}
