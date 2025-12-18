package com.cnatii.mom.system.vo.input;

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
 * 功能菜单映射VO
 * </p>
 *
 * @author WangY
 * @since 2024-12-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增功能菜单映射VO")
public class SystemFunctionMenuMapPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "功能代码")
    @NotBlank(message = "功能代码不能为空")
    private String functionPath;

    @Schema(description = "菜单ID")
    @NotBlank(message = "菜单不能为空")
    private String menuId;
    /**
     * 是否统计次数
     */
    private Boolean statisticsEnabled;

}
