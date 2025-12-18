package com.cnatii.mom.common.product.dto.view;

import cn.hutool.core.util.ObjectUtil;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 裁剪计划用量合计渲染对象
 *
 * @author WangY
 * @date 2023/10/11
 */
@Data
public class ProductCropPlanSumViewDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 材料编码(基础数据-物料code)
     */
    private String materialCode;

    /**
     * 材料名称(基础数据-物料name)
     */
    private String materialName;

    /**
     * 材料颜色
     * */
    private String materialColor;

    /**
     * 颜色
     */
    private String color;

    /**
     * 数量
     */
    private BigDecimal quality;
    /**
     * 历史应用数量
     */
    private BigDecimal historyQuality;


    /**
     * 单位:BOM表中物料对应单位信息。
     */
    private String unit;

    /**
     * 单件用量:裁剪应用码数/裁剪数（裁剪数=工作指令单合计数量）
     */
    private BigDecimal calculateOneAmountUsed;

    /**
     * BOM单件用量:BOM表中字段单件用量数据值。
     */
    private BigDecimal oneAmountUsed;

    /**
     * 单件差异数=BOM表单件用量-单件用量。
     */
    private BigDecimal differenceOneAmountUsed;

    /**
     * BOM总用量=单件用量*订单数（采购用量）
     */
    private BigDecimal amountUsedSum;

    /**
     * 总用量差异数=BOM总用量-裁剪应用码数。
     */
    private BigDecimal differenceAmountUsedSum;

    /**
     * @Description: 是否整行标红 （用量合计中当单件差异数/总用量差异数小于等于0时整行标红）
     * @Author: sxm
     * @Date: 2024/3/21 16:33
     */
    private Boolean redRemark;

    /**
     * 布种
     */
    private String partCode;

    private transient Object materialCode_cellConfig;
}
