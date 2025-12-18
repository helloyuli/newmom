package com.cnatii.mom.account.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 公共按钮表VO
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新公共按钮表VO")
public class CommonButtonPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "订单系数主键")
    @NotBlank(message = "订单系数主键不能为空")
    private String id;


    @Schema(description = "公共按钮代码")
    private String commonButtonCode;

    @Schema(description = "公共按钮名称")
    private String commonButtonName;

    @Schema(description = "公共按钮类型(1-页面按钮,2-行内按钮)")
    private Integer commonButtonType;

}
