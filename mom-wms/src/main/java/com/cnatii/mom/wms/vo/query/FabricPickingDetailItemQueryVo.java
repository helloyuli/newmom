package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "发货单明细VO")
public class FabricPickingDetailItemQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "领料单详情明细主键")
    private String id;

    @Schema(description = "领料单详情明细主键列表")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "领料单详情主键")
    //@NotBlank(message = "领料单详情主键不能为空")
    private String fabricPickingDetailId;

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
    //@NotNull(message = "布种不能为空")
    private String partCode;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

}
