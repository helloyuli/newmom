package com.cnatii.mom.common.product.dto.view;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 裁剪计划布种层级展示对象
 *
 * @author WangY
 * @date 2023/10/11
 */
@Data
public class ProductCropPlanPartCodeViewDto implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 布种代码
     */
    private String partCode;

    /**
     * 布种代码备注
     */
    private String partCodeMemo;

    /**
     * 布种名称,等同于物料名称
     */
    private String name;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 门幅
     */
    private String materialWidth;

    /**
     * 材料颜色
     * */
    private String materialColor;

    /**
     * 布种物料通用损耗
     */
    private BigDecimal generalLoss;

    /**
     * 计量单位
     */
    private String unit;

    /**
     * 布种规格
     */
    private String fabricSpecs;

    /**
     * 是否为主身面料
     */
    private Boolean mainFlag;

    /**
     * 停止使用状态使用状态  0-否   1-是
     */
    private Boolean stopUseStatus;
    /**
     * 前端根据有没有值标红
     */
    private String stopUseStatusName;

    /**
     * 裁次列表
     */
    private List<ProductCropPlanTimesViewDto> timesList;

    /**
     * 任务数量
     */
    private Integer jobNumber;

    /**
     * 裁剪计划详情列表
     */
    private transient Object detailList;


    private String modelBomId;
    /**
     * bom颜色
     */
    private String itemColour;

    /**
     * bom单件用量
     */
    private BigDecimal oneAmountUsed;

    /**
     * 货号
     */
    private String articleNo;
}
