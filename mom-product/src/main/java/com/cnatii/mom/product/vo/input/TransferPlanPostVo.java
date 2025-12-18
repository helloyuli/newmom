package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalDate;


import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 转款计划表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增转款计划表VO")
public class TransferPlanPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "主计划id")
    @NotBlank(message = "主计划id不能为空")
    private String masterPlanId;

    @Schema(description = "待排产订单池主表合并id")
    @NotBlank(message = "待排产订单池主表合并id不能为空")
    private String waitOrderPoolId;

    @Schema(description = "班组产线主键")
    @NotBlank(message = "班组产线主键不能为空")
    private String lineId;

    @Schema(description = "班组产线name")
    @NotBlank(message = "班组产线name不能为空")
    private String lineName;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code(新款)")
    @NotBlank(message = "款式code(新款)不能为空")
    private String modelCode;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    @NotBlank(message = "基础数据品牌-主键不能为空")
    private String brandId;

    @Schema(description = "品牌-name")
    @NotBlank(message = "品牌-name不能为空")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    @NotBlank(message = "季度-字典表详情-name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    @NotBlank(message = "季度-字典表详情-code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "下线旧款主键")
    @NotBlank(message = "下线旧款主键不能为空")
    private String oldModelId;

    @Schema(description = "下线旧款code")
    @NotBlank(message = "下线旧款code不能为空")
    private String oldModelCode;

    @Schema(description = "订单总数")
    @NotNull(message = "订单总数不能为空")
    private Integer orderNum;

    @Schema(description = "分配数量")
    @NotNull(message = "分配数量不能为空")
    private Integer allocationNum;

    @Schema(description = "新款上线/老款下线(时间节点)")
    @NotNull(message = "新款上线/老款下线(时间节点)不能为空")
    private LocalDate handoverTime;

    @Schema(description = "培训时间")
    @NotNull(message = "培训时间不能为空")
    private LocalDate trainTime;

    @Schema(description = "销售订单id")
    @NotBlank(message = "销售订单id不能为空")
    private String orderId;

    @Schema(description = "待排产订单池主表绑定id")
    @NotBlank(message = "待排产订单池主表绑定id不能为空")
    private String waitOrderPoolBindId;

    @Schema(description = "合同交期")
    @NotNull(message = "合同交期不能为空")
    private LocalDate contractDeliveryTime;

    @Schema(description = "面料交期")
    @NotNull(message = "面料交期不能为空")
    private LocalDate fabricProcureDeliveryTime;

    @Schema(description = "辅料交期")
    @NotNull(message = "辅料交期不能为空")
    private LocalDate materialProcureDeliveryTime;

    @Schema(description = "裁片配套日期")
    @NotNull(message = "裁片配套日期不能为空")
    private LocalDate cropMatingTime;

    @Schema(description = "裁剪配齐日期")
    @NotNull(message = "裁剪配齐日期不能为空")
    private LocalDate cropCompleteTime;

    @Schema(description = "产前样/报补裁日期")
    @NotNull(message = "产前样/报补裁日期不能为空")
    private LocalDate produceBeforeSupplementTime;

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

}
