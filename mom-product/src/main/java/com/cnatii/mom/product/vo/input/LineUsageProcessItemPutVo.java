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
 * 线用量工序明细VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-21
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新线用量工序明细VO")
public class LineUsageProcessItemPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "主键ID")
                @NotBlank(message = "主键ID不能为空")
        private String id;
                                            
            @Schema(description = "线用量主表ID")
            private String lineUsageId;

            @Schema(description = "线用量item ID")
            private String lineUsageProcessId;

            @Schema(description = "面线材长度")
            private BigDecimal faceLength;

            @Schema(description = "面线材颜色")
            private String faceColour;

            @Schema(description = "面线材质类型")
            private String faceMaterialType;

            @Schema(description = "底线材长度")
            private BigDecimal bottomLength;

            @Schema(description = "底线材颜色")
            private String bottomColour;

            @Schema(description = "底线材质类型")
            private String bottomMaterialType;
                                                                                                                                    
    }
