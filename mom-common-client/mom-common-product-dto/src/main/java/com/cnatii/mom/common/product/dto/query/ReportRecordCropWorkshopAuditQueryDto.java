package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 配套报工审核表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordCropWorkshopAuditQueryDto extends CommonQueryDto implements Serializable {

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
     * 配套报工审核表主键
     */
    private String id;

    /**
     * 配套报工审核表主键列表
     */
    private List<String> idList;


    /**
     * 双周计划明细关联主键
     */
    private String productBiweeklyPlanItemId;

    /**
     * 双周计划明细关联主键
     */
    private List<String> productBiweeklyPlanItemIdList;

    /**
     * 工作指令单顺序号主键
     */
    private String instructFormCropSortId;

    /**
     * 工作指令单顺序号主键列表
     */
    private List<String> instructFormCropSortIdList;


    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色(货号颜色)
     */
    private String colour;


    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 顺序号列表
     */
    private List<Integer> serialNumberList;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 审核总件数
     */
    private Integer number;

    /**
     * 工段代码
     */
    private String workshopCode;

    /**
     * 工段代码列表
     */
    private List<String> workshopCodeList;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 审核状态(0-否  1-是)
     */
    private Boolean auditStatus;

    /**
     * 审核日期
     */
    private LocalDate auditDate;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
