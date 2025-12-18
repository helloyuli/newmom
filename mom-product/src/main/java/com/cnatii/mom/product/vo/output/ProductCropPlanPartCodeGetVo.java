package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 裁剪计划布种层级展示对象
 *
 * @author WangY
 * @date 2023/10/12
 */
@Data
public class ProductCropPlanPartCodeGetVo {

    @Schema(description = "布种代码")
    private String partCode;

    @Schema(description = "布种代码注释")
    private String partCodeMemo;

    @Schema(description = "布种名称,等同于物料名称")
    private String name;

    @Schema(description = "材料编码(基础数据-物料code)")
    private String materialCode;

    @Schema(description = "门幅")
    private String materialWidth;

    @Schema(description = "是否为主身面料")
    private Boolean mainFlag;

    @Schema(description = "布种规格")
    private String fabricSpecs;

    @Schema(description = "裁次列表")
    private List<CropPlanTimesGetVo> timesList;

    @Schema(description = "裁剪计划详情列表")
    private transient Object detailList;

    @Schema(description = "任务数量")
    private Integer jobNumber;

    /**
     * 布种物料通用损耗
     */
    @Schema(description = "布种物料通用损耗")
    private BigDecimal generalLoss;

    /**
     * 计量单位
     * */
    @Schema(description = "计量单位")
    private String unit;

    /**
     * bom颜色
     */
    @Schema(description = "bom颜色")
    private String itemColour;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    @Schema(description = " 停止使用状态使用状态  0-否   1-是")
    private Boolean  stopUseStatus;
    /**
     * 前端根据有没有值标红
     */
    private String  stopUseStatusName;

    @Schema(description = "顺序号")
    private Integer sortNumber;

    @Schema(description = "编号")
    private String code;
}
