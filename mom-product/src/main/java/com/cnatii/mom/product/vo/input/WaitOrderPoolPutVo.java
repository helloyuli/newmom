package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
@Schema(description = "更新待排产订单池主表VO")
public class WaitOrderPoolPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "待排产订单池主表id")
//    @NotBlank(message = "待排产订单池主表id不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;
    private List<String> modelIdList;

    @Schema(description = "款式code")
    private String modelCode;

    @Schema(description = "品类主键")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;

    @Schema(description = "品牌-name")
    private String brandName;

    @Schema(description = "季度-字典表详情-name")
    private String quarterDictionaryDetailName;

    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;

    @Schema(description = "阶段-字典表详情-name")
    private String stageDictionaryDetailName;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-code")
    private String udClothingDictionaryDetailCode;

    @Schema(description = "上下装-字典表详情-name")
    private String udClothingDictionaryDetailName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "SAH")
    private BigDecimal sah;

    @Schema(description = "订单总数")
    private Integer totalOrderNum;

    @Schema(description = "生产排产状态")
    private Integer produceStatus;

    @Schema(description = "绑定状态")
    private Integer bindStatus;

    @Schema(description = "绑定其他待排订单主id(1,2,3)")
    private String waitOrderPoolIdJoint;

    @Schema(description = "阶段汇总(大货/预下单/补单)")
    private String stageDictionaryDetailNameJoint;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "待排产订单池主表id")
    private String waitOrderPoolId;

    @Schema(description = "待排产订单池主表id 列表")
    private List<String> waitOrderPoolIdList;

    @Schema(description = "待排产订单池明细id")
    private List<String> waitOrderPoolItemIdList;

    @Schema(description = "拆分合并订单列表")
    private List<String> mergeWaitOrderPoolIdList;

    /**
     * 绑定列表id(其实只有一个)
     */
    @Schema(description = "绑定列表id(其实只有一个)")
    private List<String> bindWaitOrderPoolIdList;

}
