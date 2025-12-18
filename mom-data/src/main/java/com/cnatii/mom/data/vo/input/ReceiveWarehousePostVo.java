package com.cnatii.mom.data.vo.input;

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
 * 收货仓VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增收货仓VO")
@NoArgsConstructor
@AllArgsConstructor
public class ReceiveWarehousePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "收货仓代码", required = true)
    @NotBlank(message = "收货仓代码不能为空")
    private String code;

    @Schema(description = "收货仓名称", required = true)
    @NotBlank(message = "收货仓名称不能为空")
    private String name;

    @Schema(description = "交期提前量(天)", required = true)
    private Integer advanceDays;

    @Schema(description = "排序", required = true)
    private Integer sort;

    @Schema(description = "来源", required = true)
    private String source;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

}
