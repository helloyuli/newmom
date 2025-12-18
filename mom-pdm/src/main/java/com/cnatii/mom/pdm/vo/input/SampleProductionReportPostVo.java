package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增样衣产量报表表VO")
public class SampleProductionReportPostVo implements Serializable {

        private static final long serialVersionUID = 1L;
                                                            
        @Schema(description = "款号")
            @NotBlank(message = "款号不能为空")
            private String modelCode;
                
        @Schema(description = "品名")
            @NotBlank(message = "品名不能为空")
            private String styleClassifyName;
                
        @Schema(description = "品牌")
            @NotBlank(message = "品牌不能为空")
            private String brandName;
                
        @Schema(description = "季度")
            @NotBlank(message = "季度不能为空")
            private String quarterDictionaryDetailName;
                
        @Schema(description = "阶段")
            @NotBlank(message = "阶段不能为空")
            private String stageDictionaryDetailName;
                
        @Schema(description = "品检报工数")
            @NotNull(message = "品检报工数不能为空")
            private Integer inspectionWorkHoursReport;
                
        @Schema(description = "报工月份")
            @NotBlank(message = "报工月份不能为空")
            private String reportMonth;
                
        @Schema(description = "车缝单价")
            @NotNull(message = "车缝单价不能为空")
            private BigDecimal sewingUnitPrice;
                
        @Schema(description = "样品倍数")
            @NotNull(message = "样品倍数不能为空")
            private Integer sampleMultiple;
                
        @Schema(description = "样品单价")
            @NotNull(message = "样品单价不能为空")
            private BigDecimal sampleUnitPrice;
                
        @Schema(description = "总工价")
            @NotNull(message = "总工价不能为空")
            private BigDecimal totalCost;
                                                                                                                                    
    }
