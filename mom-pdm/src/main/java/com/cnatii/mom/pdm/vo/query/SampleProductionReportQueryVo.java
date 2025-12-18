package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 样衣产量报表表VO
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "样衣产量报表表VO")
public class SampleProductionReportQueryVo extends CommonQueryVo implements Serializable {

        private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;
    
        @Schema(description = "主键")
        private String id;

            @Schema(description = "主键列表")
            private List<String> idList;
                            
        @Schema(description = "租户号")
            private String tenantId;
                
        @Schema(description = "款号")
            private String modelCode;
                
        @Schema(description = "品名")
            private String styleClassifyName;
                
        @Schema(description = "品牌")
            private String brandName;
                
        @Schema(description = "季度")
            private String quarterDictionaryDetailName;
                
        @Schema(description = "阶段")
            private String stageDictionaryDetailName;
                
        @Schema(description = "品检报工数")
            private Integer inspectionWorkHoursReport;
                
        @Schema(description = "报工月份")
            private String reportMonth;
                
        @Schema(description = "车缝单价")
            private BigDecimal sewingUnitPrice;
                
        @Schema(description = "样品倍数")
            private Integer sampleMultiple;
                
        @Schema(description = "样品单价")
            private BigDecimal sampleUnitPrice;
                
        @Schema(description = "总工价")
            private BigDecimal totalCost;
                
        @Schema(description = "创建人")
            private String creator;
                
        @Schema(description = "创建人名称")
            private String createName;
                                
        @Schema(description = "修改人")
            private String updater;
                
        @Schema(description = "修改人名称")
            private String updateName;
                                                    
    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;
    /**
     * 款号列表（批量）
     */
    @Schema(description = "款号列表List")
    private List<String> modelCodeList;

    /**
     * 品名列表（批量）
     */
    @Schema(description = "品名列表List")
    private List<String> styleClassifyNameList;

    /**
     * 品牌列表（批量）
     */
    @Schema(description = "品牌列表List")
    private List<String> brandNameList;

    /**
     * 季度列表（批量）
     */
    @Schema(description = "季度列表List")
    private List<String> quarterDictionaryDetailNameList;

    /**
     * 阶段列表（批量）
     */
    @Schema(description = "阶段列表List")
    private List<String> stageDictionaryDetailNameList;

    /**
     * 报工月份列表（批量）
     */
    @Schema(description = "报工月份列表List")
    private List<String> reportMonthList;
    /**
     * 品牌Code
     */
    @Schema(description = "品牌Code")
    private String brandId;
    /**
     * 品牌Code（批量）
     */
    @Schema(description = "品牌CodeList")
    private List<String> brandIdList;
    /**
     * 季度Code
     */
    @Schema(description = "季度Code")
    private String quarterDictionaryDetailCode;
    /**
     * 季度Code（批量）
     */
    @Schema(description = "季度CodeList")
    private List<String> quarterDictionaryDetailCodeList;
    /**
     * 阶段Code
     */
    @Schema(description = "阶段Code")
    private String stageDictionaryDetailCode;
    /**
     * 阶段Code（批量）
     */
    @Schema(description = "阶段CodeList")
    private List<String> stageDictionaryDetailCodeList;
    }
