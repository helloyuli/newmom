package com.cnatii.mom.product.vo.input;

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
 * 待排产订单池主表VO
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增待排产订单池主表VO")
public class WaitOrderPoolPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "款式主键")
//    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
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

    @Schema(description = "阶段-字典表详情-name")
    @NotBlank(message = "阶段-字典表详情-name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    @NotBlank(message = "阶段-字典表详情-code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-code")
    @NotBlank(message = "上下装-字典表详情-code不能为空")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    @NotBlank(message = "上下装-字典表详情-name不能为空")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    @NotBlank(message = "针梭织-字典表详情-code不能为空")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    @NotBlank(message = "针梭织-字典表详情-name不能为空")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "SAH")
//    @NotNull(message = "SAH不能为空")
    private BigDecimal sah;

    @Schema(description = "订单总数")
//    @NotNull(message = "订单总数不能为空")
    private Integer totalOrderNum;

    @Schema(description = "生产排产状态")
//    @NotNull(message = "生产排产状态不能为空")
    private Integer produceStatus;

    @Schema(description = "绑定状态")
//    @NotNull(message = "绑定状态不能为空")
    private Integer bindStatus;

    @Schema(description = "绑定其他待排订单主id(1,2,3)")
//    @NotBlank(message = "绑定其他待排订单主id(1,2,3)不能为空")
    private String waitOrderPoolIdJoint;

    @Schema(description = "阶段汇总(大货/预下单/补单)")
//    @NotBlank(message = "阶段汇总(大货/预下单/补单)不能为空")
    private String stageDictionaryDetailNameJoint;

    /**
     * 绑定的待排订单主id
     */
    private String bindWaitOrdePoolId;
    /**
     * 绑定的待排订单  款id
     */
    private String bindModelId;


}
