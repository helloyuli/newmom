package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 退货任务明细(退货单)VO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "退货任务明细(退货单)VO")
public class ReturnTaskDetailsReceiptGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "退货任务明细id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "退货明细单号")
    private String returnDetailNumber;

    @Schema(description = "退货数量")
    private BigDecimal returnQuantity;

    @Schema(description = "退货是否完成(0:未完成,1:已完成)")
    private Integer returnDetailStatus;

    @Schema(description = "库存明细主键")
    private String stockDetailsReceiptId;

    @Schema(description = "发货明细id(物料二维码)")
    private String shippingOrderDetailsId;

    @Schema(description = "备注")
    private String remark;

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

    @Schema(description = "退货任务id")
    private String returnTaskReceiptId;

    @Schema(description = "供应商名称")
    private String customer;

    @Schema(description = "采购单号")
    private String procureCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "物料类型")
    private String materialType;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "缸号")
    private String deliveryDyelot;

    @Schema(description = "卷号")
    private String volumeNumber;

    @Schema(description = "单位")
    private String unit;

    @Schema(description = "外观检验结果(1:合格2:不合格3:让步接收)")
    private String appearanceQualityResult;

    @Schema(description = "外观处理方式")
    private String appearanceQualityDispose;

    @Schema(description = "异常分类(来源:数据字典)1,2,3")
    private String abnormalClassification;

    @Schema(description = "外观处理方式")
    private String abnormalDescription;

    @Schema(description = "理化检验结果(1:合格2:不合格)")
    private String chemicalQualityResult;

    @Schema(description = "理化处理方式")
    private String chemicalQualityDispose;


}
