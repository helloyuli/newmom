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
import java.util.List;

/**
 * <p>
 * 计量单位VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增计量单位VO")
@NoArgsConstructor
@AllArgsConstructor
public class UnitPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "单位代码", required = true)
    @NotBlank(message = "单位代码不能为空")
    private String code;

    @Schema(description = "单位名称", required = true)
    @NotBlank(message = "单位名称不能为空")
    private String name;

    @Schema(description = "采购单位列表")
    private List<String> purchaseUnitList;

    @Schema(description = "单位符号")
    private String symbol;

    @Schema(description = "是否禁用(0-否,1-是)")
    private Boolean disableStatus;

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
