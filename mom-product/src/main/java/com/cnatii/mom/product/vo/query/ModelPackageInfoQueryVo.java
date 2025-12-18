package com.cnatii.mom.product.vo.query;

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
@Schema(description = "款式包装表VO")
public class ModelPackageInfoQueryVo extends CommonQueryVo implements Serializable {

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
                                                    
    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    }
