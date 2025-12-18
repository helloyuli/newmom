package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "主计划-季度计划尺码明细VO")
public class MasterPlanQuarterSizeDetailGetVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
        @Schema(description = "主计划表主键id")
        private String id;
                            
        @Schema(description = "租户号")
            private String tenantId;
                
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
                
        @Schema(description = "创建人")
            private String creator;
                
        @Schema(description = "创建人名称")
            private String createName;
                
        @Schema(description = "创建时间")
                                                    private LocalDateTime createTime;
                
        @Schema(description = "修改人")
            private String updater;
                
        @Schema(description = "修改人名称")
            private String updateName;
                
        @Schema(description = "修改时间")
                                                    private LocalDateTime updateTime;
                                    
                                    
    }
