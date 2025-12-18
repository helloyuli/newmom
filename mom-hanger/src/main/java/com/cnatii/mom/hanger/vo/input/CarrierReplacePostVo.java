package com.cnatii.mom.hanger.vo.input;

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
 * 吊挂衣架更换表流水信息VO
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "新增吊挂衣架更换表流水信息VO")
public class CarrierReplacePostVo implements Serializable {

        private static final long serialVersionUID = 1L;
                                            
        @Schema(description = "租户ID")
        private String tenantId;
                
        @Schema(description = "旧衣架编号")
        @NotBlank(message = "旧衣架编号不能为空")
        private String code;
                
        @Schema(description = "新衣架编号")
        @NotBlank(message = "新衣架编号不能为空")
        private String newCarrierCode;

        @Schema(description = "单件流ID")
        private String singleFlowId;
                
        @Schema(description = "款号")
        private String style;
                
        @Schema(description = "货号")
        private String articleNo;
                
        @Schema(description = "当前站位")
        private String currentStationId;
                
        @Schema(description = "下一站")
        private String nextStationId;
                
        @Schema(description = "进轨编号")
        private String inOrbitCode;
                
        @Schema(description = "下一站的进轨编号")
        private String nextOrbitCode;
                
        @Schema(description = "创建人")
        private String creator;
                
        @Schema(description = "创建人名称")
        private String createName;
                                    
    }
