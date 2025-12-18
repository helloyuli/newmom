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
 * VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新VO")
public class PrePlanMeetingDeptPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "主键")
                @NotBlank(message = "主键不能为空")
        private String id;
                            
            @Schema(description = "租户号")
            private String tenantId;
                
            @Schema(description = "会议ID")
            private String meetingId;
                
            @Schema(description = "部门ID")
            private String deptId;
                
            @Schema(description = "部门名称")
            private String deptName;
                
            @Schema(description = "部门负责人ID")
            private String deptUserId;
                
            @Schema(description = "部门负责人名称")
            private String deptUserName;
                
            @Schema(description = "创建人")
            private String creator;
                
            @Schema(description = "创建人名称")
            private String createName;
                                
            @Schema(description = "修改人")
            private String updater;
                
            @Schema(description = "修改人名称")
            private String updateName;
                                                    
    }
