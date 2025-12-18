package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;


/**
 * <p>
 * 菜单按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增菜单按钮表VO")
public class MenuButtonPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单表主键")
    @NotBlank(message = "菜单表主键不能为空")
    private String menuId;

    /**
     * 按钮代码
     */
    @Schema(description = "按钮代码")
    @NotBlank(message = "按钮代码不能为空")
    private String buttonCode;

    /**
     * 按钮名称
     */
    @Schema(description = "按钮名称")
    @NotBlank(message = "按钮名称不能为空")
    private String buttonName;

    /**
     * 公共按钮类型(1-页面按钮,2-行内按钮)
     */
    @Schema(description = "公共按钮类型(1-页面按钮,2-行内按钮)")
    private Integer buttonType;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;

}
