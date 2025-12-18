package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "新增裁剪床次报工记录表VO")
public class InstructFormRelationPostVo implements Serializable {

        private static final long serialVersionUID = 1L;
                                            
        @Schema(description = "租户id")
            @NotBlank(message = "租户id不能为空")
            private String tenantId;
                
        @Schema(description = "款式主键")
            @NotBlank(message = "款式主键不能为空")
            private String modelId;
                
        @Schema(description = "裁剪指令单主键")
            @NotBlank(message = "裁剪指令单主键不能为空")
            private String instructFormId;
                
        @Schema(description = "指令单号(床次)")
            @NotNull(message = "指令单号(床次)不能为空")
            private Integer instructFormBedNum;
                
        @Schema(description = "款式号")
            @NotBlank(message = "款式号不能为空")
            private String modelCode;
                
        @Schema(description = "裁剪单号")
            @NotBlank(message = "裁剪单号不能为空")
            private String cropCode;
                
        @Schema(description = "货号")
            @NotBlank(message = "货号不能为空")
            private String articleNo;
                
        @Schema(description = "布种")
            @NotBlank(message = "布种不能为空")
            private String partCode;
                
        @Schema(description = "裁次")
            @NotNull(message = "裁次不能为空")
            private Integer cropTimes;
                
        @Schema(description = "创建人")
            @NotBlank(message = "创建人不能为空")
            private String creator;
                
        @Schema(description = "创建人名称")
            @NotBlank(message = "创建人名称不能为空")
            private String createName;
                                
        @Schema(description = "修改人")
            @NotBlank(message = "修改人不能为空")
            private String updater;
                
        @Schema(description = "修改人名称")
            @NotBlank(message = "修改人名称不能为空")
            private String updateName;
                                                    
    }
