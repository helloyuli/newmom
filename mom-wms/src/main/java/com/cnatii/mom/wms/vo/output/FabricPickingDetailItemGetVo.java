package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "发货单明细VO")
public class FabricPickingDetailItemGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "领料单详情明细主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "领料单详情主键")
    private String fabricPickingDetailId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料颜色")
    private String materialColor;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "缸号")
    private String cylinderNumber;

    @Schema(description = "卷数")
    private Integer rollsNumber;

    @Schema(description = "库存数量")
    private BigDecimal inventoryNumber;

    @Schema(description = "发货数量")
    private BigDecimal issuedNumber;

    @Schema(description = "剩余数量")
    private BigDecimal surplusNumber;

    @Schema(description = "打印地址")
    private String printUrl;

    @Schema(description = "布种")
    private String partCode;


    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "扫码内容")
    private String scanCodeContent;


}
