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
@Schema(description = "更新工段表VO")
@NoArgsConstructor
@AllArgsConstructor
public class WorkshopPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "工段表主键", required = true)
    @NotBlank(message = "工段表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工段代码")
    private String code;

    @Schema(description = "工段名称")
    private String name;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "工段名称-简称(缩写)")
    private String nameAbbreviation;

    @Schema(description = "菲票打印显示字段(1-是  0-否)")
    private Boolean philippineTicketShowStatus;

    @Schema(description = "加工方案设置(1-是  0-否)")
    private Boolean currencyStatus;

    @Schema(description = "工段所属阶段(0-产前准备阶段   1-生产阶段)")
    private Integer workshopPhase;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
