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
 * 款式包装表VO
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新款式包装表VO")
public class ModelPackageInfoPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "主键")
                @NotBlank(message = "主键不能为空")
        private String id;
                            
            @Schema(description = "租户号")
            private String tenantId;
                
            @Schema(description = "款式主键")
            private String modelId;
                
            @Schema(description = "款号")
            private String modelCode;
                
            @Schema(description = "包装方案")
            private String packageDesign;
                
            @Schema(description = "物料分类")
            private String packageType;
                
            @Schema(description = "辅料编号")
            private String packageNo;
                
            @Schema(description = "辅料名称")
            private String packageName;
                
            @Schema(description = "使用说明")
            private String packageMemo;
                
            @Schema(description = "单耗")
            private BigDecimal unitConsumption;
                
            @Schema(description = "供应商")
            private String customer;
                
            @Schema(description = "初步报价")
            private BigDecimal preliminaryPrice;
                
            @Schema(description = "创建人")
            private String creator;
                
            @Schema(description = "创建人名称")
            private String createName;
                                
            @Schema(description = "修改人")
            private String updater;
                
            @Schema(description = "修改人名称")
            private String updateName;
                                                    
    }
