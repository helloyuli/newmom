package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁剪床次报工记录表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新裁剪床次报工记录表VO")
public class InstructFormRelationPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "裁剪指令单主键")
                @NotBlank(message = "裁剪指令单主键不能为空")
        private String id;
                            
            @Schema(description = "租户id")
            private String tenantId;
                
            @Schema(description = "款式主键")
            private String modelId;
                
            @Schema(description = "裁剪指令单主键")
            private String instructFormId;
                
            @Schema(description = "指令单号(床次)")
            private Integer instructFormBedNum;
                
            @Schema(description = "款式号")
            private String modelCode;
                
            @Schema(description = "裁剪单号")
            private String cropCode;
                
            @Schema(description = "货号")
            private String articleNo;
                
            @Schema(description = "布种")
            private String partCode;
                
            @Schema(description = "裁次")
            private Integer cropTimes;
                
            @Schema(description = "创建人")
            private String creator;
                
            @Schema(description = "创建人名称")
            private String createName;
                                
            @Schema(description = "修改人")
            private String updater;
                
            @Schema(description = "修改人名称")
            private String updateName;
                                                    
    }
