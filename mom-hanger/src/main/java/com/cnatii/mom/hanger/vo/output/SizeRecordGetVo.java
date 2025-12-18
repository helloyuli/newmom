package com.cnatii.mom.hanger.vo.output;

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
 * 线外质检尺码记录表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-21
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "线外质检尺码记录表VO")
public class SizeRecordGetVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
        @Schema(description = "主键")
        private String id;
                            
        @Schema(description = "租户号")
            private String tenantId;
                
        @Schema(description = "派工主键")
            private String dispatchId;
                
        @Schema(description = "尺码")
            private String measures;
                
        @Schema(description = "部位")
            private String partName;
                
        @Schema(description = "实际尺寸")
            private BigDecimal realDimension;
                
        @Schema(description = "备注")
            private String memo;
                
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
