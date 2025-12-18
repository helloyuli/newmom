package com.cnatii.mom.product.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表VO
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "款式基础信息-BOM表VO")
public class ModelBomQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "应用授权主键")
    private String id;

    @Schema(description = "应用授权主键列表")
    private List<String> idList;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式基础信息主键")
    private String modelId;
    private List<String> modelIdList;
    private String styleId;

    @Schema(description = "货号")
    private String colourArticleNo;
    @Schema(description = "货号")
    private String articleNo;

    /**
     * 大类名称
     * */
    @Schema(description = "大类名称")
    private String bigCategoryName;


    /**
     * 大类代码
     * */
    @Schema(description = "大类代码")
    private String bigCategoryCode;

//    @Schema(description = "基础数据物料主键")
//    private String materialId;
//
//    @Schema(description = "材料编码(基础数据-物料code)")
//    private String materialCode;
//
//    @Schema(description = "材料名称(基础数据-物料name)")
//    private String materialName;
//
//    @Schema(description = "部位代码")
//    private String partCode;
//
//    @Schema(description = "使用部位")
//    private String usedPart;
//
//    @Schema(description = "材料商(基础数据-客商-主键)")
//    private String customerId;
//
//    @Schema(description = "单件用量")
//    private BigDecimal oneAmountUsed;
//
//    @Schema(description = "采购开发用量")
//    private BigDecimal batchAmountUsed;
//
//    @Schema(description = "松布时间（分钟）")
//    private Integer looseFabricTiming;
//
//    @Schema(description = "创建人")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    private String createName;
//
//    @Schema(description = "修改人")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    private String updateName;

//    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
//    private LocalDateTime startCreateTime;
//
//    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
//    private LocalDateTime endCreateTime;

    @Schema(description = "预计用量")
    private BigDecimal expectedQty;

    @Schema(description = "收货数量")
    private BigDecimal deliveryQty;

    @Schema(description = "收货日期")
    private LocalDate deliveryDate;

    @Schema(description = "收货备注")
    private String deliveryRemark;

    @Schema(description = "出库数量")
    private BigDecimal outboundQty;

    @Schema(description = "剩余数量")
    private BigDecimal surplusQty;

    @Schema(description = "出库备注")
    private String outboundRemark;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "款号-模糊查询")
    private String likeModelCode;

    @Schema(description = "排除的款ID")
    private String excludeModelId;


    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;
}
