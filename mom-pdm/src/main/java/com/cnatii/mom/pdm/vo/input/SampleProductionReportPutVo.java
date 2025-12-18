package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新样衣产量报表表VO")
public class SampleProductionReportPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "主键")
                @NotBlank(message = "主键不能为空")
        private String id;
                                            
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
                                                                                                                                    
    }
