package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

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
@Schema(description = "新增WMS检验单VO")
public class QualityReceiptPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "检验单编号")
    @NotBlank(message = "检验单编号不能为空")
    private String qualityCode;

    @Schema(description = "收货单主键")
    @NotBlank(message = "收货单主键不能为空")
    private String deliveryId;

    @Schema(description = "面料类型")
    @NotBlank(message = "面料类型不能为空")
    private String fabricType;

    @Schema(description = "外观检验状态(1:已检验0:未检验)")
    @NotNull(message = "外观检验状态(1:已检验0:未检验)不能为空")
    private Boolean appearanceQualityStatus;

    @Schema(description = "外观检验结果(1:合格2:不合格 3:让步接收)")
    @NotNull(message = "外观检验结果(1:合格2:不合格 3:让步接收)不能为空")
    private Integer appearanceQualityResult;

    @Schema(description = "外观检验处理方式")
    @NotBlank(message = "外观检验处理方式不能为空")
    private String appearanceQualityDispose;

    @Schema(description = "是否松布(1:是0:否)")
    @NotNull(message = "是否松布(1:是0:否)不能为空")
    private Boolean relaxClothStatus;

    @Schema(description = "松布天数")
    @NotBlank(message = "松布天数不能为空")
    private Integer relaxClothDays;

    @Schema(description = "外观检验人")
    private String appearanceQualityUser;

    @Schema(description = "外观检验日期")
    private LocalDateTime appearanceQualityTime;

    @Schema(description = "检验按钮状态(1:可用 0:不可用)")
    private Integer btnsStatus;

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

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "发货单id")
    private String shippingOrderId;

    @Schema(description = "发货单详情id")
    private String shippingOrderDetailsId;

}
