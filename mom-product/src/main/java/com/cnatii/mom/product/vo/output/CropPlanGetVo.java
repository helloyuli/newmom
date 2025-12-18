package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪计划主表VO")
@AllArgsConstructor
@NoArgsConstructor
public class CropPlanGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主表")
    private String id;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式主键，前端使用字段")
    private String styleId;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单号")
    private String instructFormCode;

    @Schema(description = "通用损耗")
    private BigDecimal generalLoss;

    @Schema(description = "状态(0-待处理,1-待下发,2-已下发,3-已撤回)")
    private Integer status;

    @Schema(description = "状态(0-待处理,1-待下发,2-已下发,3-已撤回)")
    private String statusName;

    @Schema(description = "裁剪类型(0常规裁|1补裁)")
    private Boolean cropType;

    @Schema(description = "裁剪类型名称")
    private String cropTypeName;

    @Schema(description = "补裁状态(0部分补裁|1全部补裁)")
    private Boolean restockStatus;

    @Schema(description = "原计划主键")
    private String originPlanId;

    @Schema(description = "下发数量")
    private Integer distributeQuality;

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

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "动态按钮的状态")
    private Integer btnsStatus;

    @Schema(description = "款式对象列表")
    private List<ModelGetVo> modelList;

    @Schema(description = "颜色层级列表")
    private List<ProductCropPlanColorStoreyGetVo> colorList;

    @Schema(description = "用量合计")
    private List<ProductCropPlanSumGetVo> sumList;

    @Schema(description = "用量总计")
    private BigDecimal allSum;

    @Schema(description = "任务数量")
    private Integer jobNumber;

    @Schema(description = "工作指令单国家")
    private String  country;
}
