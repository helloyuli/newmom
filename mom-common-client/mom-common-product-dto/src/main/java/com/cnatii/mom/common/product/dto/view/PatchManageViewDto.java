package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 补片管理表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatchManageViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 补片管理id
     */
    private String id;

    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 款式id
     */
    private String modelId;

    /**
     * 班组id
     */
    private String lineId;

    /**
     * 申请人
     */
    private String applicant;

    /**
     * 补片日期
     */
    private LocalDate patchDate;

    /**
     * 工序id
     */
    private String modelAnalysisProcessId;

    /**
     * 补片类型有序拼接数值字段(1,2,3)
     */
    private String patchTypeValues;

    /**
     * 补片类型有序拼接code字段(1,2,3)
     */
    private String patchTypeCodes;

    /**
     * 备注
     */
    private String remark;

    /**
     * 排序
     */
    private Integer sort;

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
     * 班组名称
     */
    private String lineName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 部件名称
     */
    private String componentName;

    /**
     * 工序代码
     */
    private String workshopNo;

    /**
     * 工序名称
     */
    private String workshopName;
}
