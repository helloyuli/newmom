package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 发货单明细VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增发货单明细VO")
public class FabricPickingDetailItemPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    //@NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "领料单详情主键")
    @NotBlank(message = "领料单详情主键不能为空")
    private String fabricPickingDetailId;

    @Schema(description = "物料编码")
    //@NotBlank(message = "物料编码不能为空")
    private String materialCode;

    @Schema(description = "物料名称")
    //@NotBlank(message = "物料名称不能为空")
    private String materialName;

    @Schema(description = "物料颜色")
    //@NotBlank(message = "物料颜色不能为空")
    private String materialColor;

    @Schema(description = "单位")
    //@NotBlank(message = "单位不能为空")
    private String unit;

    @Schema(description = "缸号")
    @NotNull(message = "缸号不能为空")
    private String cylinderNumber;

    @Schema(description = "卷数")
    @NotNull(message = "卷数不能为空")
    private Integer rollsNumber;

    @Schema(description = "库存数量")
    //@NotNull(message = "库存数量不能为空")
    private BigDecimal inventoryNumber;

    @Schema(description = "发货数量")
    @NotNull(message = "发货数量不能为空")
    private BigDecimal issuedNumber;

    @Schema(description = "剩余数量")
    //@NotNull(message = "剩余数量不能为空")
    private BigDecimal surplusNumber;

    @Schema(description = "布种")
    //@NotNull(message = "布种不能为空")
    private String partCode;

    @Schema(description = "打印地址")
    private String printUrl;

    @Schema(description = "创建人")
    //@NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    //@NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    //@NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    //@NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
