package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class PrePlanReportRecordQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 产前计划主键
     */
    private String planId;

    /**
     * 产前计划主键集合
     */
    private List<String> planIdList;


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
     * 计划菲票表主键集合
     */
    private List<String> planConfPrintIdList;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 产前任务表主键
     * */
    private String jobId;

    /**
     * 产前任务表主键列表
     * */
    private List<String> jobIdList;
}
