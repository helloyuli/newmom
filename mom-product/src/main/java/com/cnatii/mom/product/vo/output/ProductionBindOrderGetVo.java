package com.cnatii.mom.product.vo.output;

import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 裁剪指令单主表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "生产订单绑定订单返回vo")
public class ProductionBindOrderGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一主键")
    private String key;

    @Schema(description = "销售单主键")
    private String id;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式code")
    private String modelCode;



    @Schema(description = "品牌主键")
    private String brandId;

    @Schema(description = "品牌名称")
    private String brandName;

    @Schema(description = "季度code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    private String stageDictionaryDetailName;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;


    @Schema(description = "订单批次")
    private String orderBatch;

    @Schema(description = "订单批次中文")
    private String orderBatchName;


    @Schema(description = "生产单主键")
    private String productionOrderId;

    @Schema(description = "生产订单号")
    private String productionNumber;


    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "国家名称")
    private String countryName;



    @Schema(description = "唛架配套数")
    private String markerNum;


    @Schema(description = "订单总数")
    private Long totalOrderQuantity;

    /**
     * 允许裁剪数
     */
    @Schema(description = "可裁剪数")
    private Long allowCropNum;

    @Schema(description = "裁剪指令单加裁数")
    private Long totalCutNum;

    @Schema(description = "订单加裁数")
    private Long totalOrderCutNum;

    @Schema(description = "补裁数")
    private Long totalRestockCropNum;

    @Schema(description = "培训样数")
    private Long totalTrainNum;

    @Schema(description = "订单id列表")
    private List<String> orderIdList;
}
