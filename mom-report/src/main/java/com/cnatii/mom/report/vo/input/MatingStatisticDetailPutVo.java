package com.cnatii.mom.report.vo.input;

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
 * 报工记录表VO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新报工记录表VO")
public class MatingStatisticDetailPutVo implements Serializable {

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
                
            @Schema(description = "工段id")
            private String workshopId;
                
            @Schema(description = "工段code")
            private String workshopCode;
                
            @Schema(description = "工段name")
            private String workshopName;
                
            @Schema(description = "布种")
            private String partCode;
                
            @Schema(description = "数量")
            private Integer number;
                
            @Schema(description = "包次id")
            private String printId;
                
            @Schema(description = "款式部位编码")
            private String modelPartCode;
                
            @Schema(description = "款式部位名称")
            private String modelPartName;
                
            @Schema(description = "报工日期")
            private String reportDate;
                
            @Schema(description = "创建人")
            private String creator;
                
            @Schema(description = "创建人名称")
            private String createName;
                                
            @Schema(description = "修改人")
            private String updater;
                
            @Schema(description = "修改人名称")
            private String updateName;
                                                    
    }
