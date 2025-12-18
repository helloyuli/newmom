package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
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
 * WMS库存表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS库存表VO")
public class StockReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "库存id")
    private String id;

    @Schema(description = "库存id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "仓库id")
    private String warehouseId;

    @Schema(description = "库区id")
    private String areaId;

    @Schema(description = "库位id")
    private String locationId;

    @Schema(description = "最低库存")
    private BigDecimal minStock;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "最高库存")
    private BigDecimal maxStock;

    @Schema(description = "入库人")
    private String inputUserName;

    @Schema(description = "入库人id")
    private String inputUserId;

    @Schema(description = "入库时间")
    private LocalDateTime inputTime;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "单位")
    private String unit;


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

    @Schema(description = "入库时间区间集合")
    private List<String> inPutTimeList;

    @Schema(description = "入库时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startinPutTime;

    @Schema(description = "入库时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endinPutTime;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = "货号/款号模糊查询")
    private String transferArticleNo;

    @Schema(description = "库龄查询区间")
    private List<String> stockAgeList;

}
