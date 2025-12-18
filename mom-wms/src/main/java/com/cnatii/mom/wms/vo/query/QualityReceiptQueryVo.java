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
 * WMS检验单VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS检验单VO")
public class QualityReceiptQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "检验单id")
    private String id;

    @Schema(description = "检验单id列表")
    private List<String> idList;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "检验单编号")
    private String qualityCode;

    @Schema(description = "收货单主键")
    private String deliveryId;

    @Schema(description = "收货单主键集合")
    private List<String> deliveryIdList;

    @Schema(description = "关联采购订单编号")
    private String procureCode;

    @Schema(description = "关联采购订单批次号")
    private String procureBatchCode;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "收货数量")
    private BigDecimal deliverySum;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "门幅")
    private String width;

    @Schema(description = "克重")
    private String gram;

    @Schema(description = "包装信息")
    private String packaging;

    @Schema(description = "等级(ABCD)")
    private String grade;

    @Schema(description = "价格")
    private BigDecimal price;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "供应商名称")
    private String customer;


    @Schema(description = "面料类型")
    private String fabricType;

    @Schema(description = "外观检验状态(1:已检验0:未检验)")
    private Boolean appearanceQualityStatus;

    @Schema(description = "外观检验结果(1:合格2:不合格 3:让步接收)")
    private Integer appearanceQualityResult;

    @Schema(description = "外观检验处理方式")
    private String appearanceQualityDispose;

    @Schema(description = "是否松布(1:是0:否)")
    private Boolean relaxClothStatus;

    @Schema(description = "松布天数")
    private Integer relaxClothDays;

    @Schema(description = "外观检验人")
    private String appearanceQualityUser;

    @Schema(description = "外观检验日期")
    private LocalDateTime appearanceQualityTime;

    @Schema(description = "外观检验备注")
    private String appearanceRemarks;

    @Schema(description = "理化检验状态(1:已检验0:未检验)")
    private Boolean chemicalQualityStatus;

    @Schema(description = "理化检验结果(1:合格2:不合格)")
    private Integer chemicalQualityResult;

    @Schema(description = "理化处理方式")
    private String chemicalQualityDispose;

    @Schema(description = "理化检验人")
    private String chemicalQualityUser;

    @Schema(description = "理化检验日期")
    private LocalDateTime chemicalQualityTime;

    @Schema(description = "理化检验备注")
    private String chemicalRemarks;

    @Schema(description = "预估损耗比例%")
    private BigDecimal estimatedLossRatio;

    @Schema(description = "预估补损数量")
    private BigDecimal estimatedLossQuantity;

    @Schema(description = "异常分类(来源:数据字典)")
    private String abnormalClassification;

    @Schema(description = "异常描述")
    private String abnormalDescription;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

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

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "收货单编号")
    private String deliveryNo;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
