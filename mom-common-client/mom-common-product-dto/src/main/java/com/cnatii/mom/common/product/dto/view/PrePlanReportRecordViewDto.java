package com.cnatii.mom.common.product.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanReportRecordViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 计划尺码主键
     */
    private String planSizeId;

    /**
     * 计划配置表主键
     */
    private String planConfId;

    /**
     * 流程编码
     */
    private String processCode;

    /**
     * 流程名称
     */
    private String processName;

    /**
     * 计划菲票表主键
     */
    private String planConfPrintId;

    /**
     * 报工时间
     */
    private LocalDateTime reportTime;

    /**
     * 报工用户主键
     */
    private String reportUserId;

    /**
     * 报工用户名称
     */
    private String reportUserName;

    /**
     * 报工数量
     */
    private Integer reorptCount;

    /**
     * 备注
     */
    private String memo;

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
     * 产前任务表主键
     * */
    private String jobId;

    /**
     * 款号
     * */
    private String modelCode;

    /**
     * 品类-name
     * */
    private String styleClassifyName;

    /**
     * 品牌-name
     */
    private String brandName;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 阶段-字典表详情-name
     */
    private String stageDictionaryDetailName;

    /**
     * 报工数量
     */
    private Integer reportCount;
}
