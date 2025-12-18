package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁片超市详情VO
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁片超市详情VO")
public class SupermarketDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "出入库类型(0:出库|1:入库)")
    @NotNull(message = "出入库类型(0:出库|1:入库)不能为空")
    private Integer inOutType;

    @Schema(description = "裁片超市ID")
    @NotBlank(message = "裁片超市ID不能为空")
    private String supermarketId;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer number;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "区域名称")
    private String regName;
}
