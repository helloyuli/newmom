package com.cnatii.mom.account.vo.input;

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
 * 权限详情按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
    @Data
        @Accessors(chain = true)
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
@Schema(description = "更新权限详情按钮表VO")
public class RoleDetailButtonPutVo implements Serializable {

        private static final long serialVersionUID = 1L;
    
            @Schema(description = "权限详情按钮主键")
                @NotBlank(message = "权限详情按钮主键不能为空")
        private String id;
                            
            @Schema(description = "租户号")
            private String tenantId;
                
            @Schema(description = "权限主键")
            private String roleId;
                
            @Schema(description = "菜单按钮主键")
            private String menuButtonId;
                
            @Schema(description = "创建人")
            private String creator;
                
            @Schema(description = "创建人名称")
            private String createName;
                                
            @Schema(description = "修改人")
            private String updater;
                
            @Schema(description = "修改人名称")
            private String updateName;
                                                    
    }
