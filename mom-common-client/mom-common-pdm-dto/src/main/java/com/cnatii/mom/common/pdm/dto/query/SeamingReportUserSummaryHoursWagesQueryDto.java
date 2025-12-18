package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummaryHoursWagesQueryDto extends CommonQueryDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 打样任务id
     */
    private List<String> sampleingTaskIdList;


    /**
     * 缝制报工用户汇总主键
     */
    private String seamingReportUserSummaryId;

    /**
     * 缝制报工用户汇总主键
     */
    private List<String> seamingReportUserSummaryIdList;


    /**
     * 工时类型(1:协助|2-异常)
     */
    private Integer wagesType;

    /**
     * 协助人
     */
    private String assistUserId;


    /**
     * 协助人name
     */
    private String assistUserName;


    /**
     * 异常类型问题code
     */
    private String problemTypeCode;


    /**
     * 异常类型问题name
     */
    private String problemTypeName;


    /**
     * 工时
     */
    private BigDecimal hours;

    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 目标用户ID
     */
    private String targetUserId;

    /**
     * 目标用户名称
     */
    private String targetUserName;

    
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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 时间列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> timeList;

    /**
     * 套装标识单个
     */
    private String suit;
}
