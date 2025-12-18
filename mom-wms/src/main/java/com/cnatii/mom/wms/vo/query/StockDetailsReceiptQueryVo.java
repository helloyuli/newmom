package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 库存详情表VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "库存详情表VO")
public class StockDetailsReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "库存详情id")
    private String id;

    @Schema(description = "库存详情id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库存主表id")
    private String stockReceiptId;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "入库单id")
    private String inReceiptId;

    @Schema(description = "备注")
    private String remarks;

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

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "入库时间区间集合")
    private List<String> inPutTimeList;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "是否生成退货标识(0:否 1:是)")
    private Integer returnStatus;

    @Schema(description = "选择款式信息")
    private List<ModelViewDto> modelViewDtoList;

}
