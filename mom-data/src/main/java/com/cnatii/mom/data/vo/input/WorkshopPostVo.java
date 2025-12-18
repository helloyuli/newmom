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
 * 工段表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增工段表VO")
@NoArgsConstructor
@AllArgsConstructor
public class WorkshopPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "工段代码", required = true)
    @NotBlank(message = "工段代码不能为空")
    private String code;

    @Schema(description = "工段名称", required = true)
    @NotBlank(message = "工段名称不能为空")
    private String name;

    @Schema(description = "排序", required = true)
    private Integer sort;

    @Schema(description = "来源", required = true)
    private String source;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "工段名称-简称(缩写)")
    private String nameAbbreviation;

    @Schema(description = "加工方案设置(1-是  0-否)")
    private Boolean currencyStatus;

    @Schema(description = "工段所属阶段(0-产前准备阶段   1-生产阶段)")
    private Integer workshopPhase;

    @Schema(description = "菲票打印显示字段(1-是  0-否)")
    private Boolean philippineTicketShowStatus;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

}
