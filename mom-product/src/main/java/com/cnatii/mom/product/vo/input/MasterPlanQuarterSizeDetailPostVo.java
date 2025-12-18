package com.cnatii.mom.product.vo.input;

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
 * 主计划-季度计划尺码明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-10-16
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "新增主计划-季度计划尺码明细VO")
public class MasterPlanQuarterSizeDetailPostVo implements Serializable {

        private static final long serialVersionUID = 1L;
                                                            
        @Schema(description = "生产订单号")
            @NotBlank(message = "生产订单号不能为空")
            private String productionNumber;
                
        @Schema(description = "季度计划尺码ID")
            @NotBlank(message = "季度计划尺码ID不能为空")
            private String masterPlanQuarterSizeId;
                
        @Schema(description = "尺码")
            @NotBlank(message = "尺码不能为空")
            private String measures;
                
        @Schema(description = "总数量")
            @NotNull(message = "总数量不能为空")
            private Long totalNum;
                
        @Schema(description = "剩余数量")
            @NotNull(message = "剩余数量不能为空")
            private Integer remainingNum;
                                                                                                                                    
    }
