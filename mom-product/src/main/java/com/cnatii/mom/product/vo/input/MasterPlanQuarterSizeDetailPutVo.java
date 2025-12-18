package com.cnatii.mom.product.vo.input;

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
@Schema(description = "更新主计划-季度计划尺码明细VO")
public class MasterPlanQuarterSizeDetailPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "主计划表主键id")
                @NotBlank(message = "主计划表主键id不能为空")
        private String id;
                                            
            @Schema(description = "生产订单号")
            private String productionNumber;
                
            @Schema(description = "季度计划尺码ID")
            private String masterPlanQuarterSizeId;
                
            @Schema(description = "尺码")
            private String measures;
                
            @Schema(description = "总数量")
            private Long totalNum;
                
            @Schema(description = "剩余数量")
            private Integer remainingNum;
                                                                                                                                    
    }
