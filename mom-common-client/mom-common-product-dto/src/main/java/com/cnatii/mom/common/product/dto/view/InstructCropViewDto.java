package com.cnatii.mom.common.product.dto.view;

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
 * 裁剪指令单主表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructCropViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 裁剪指令单号
     */
    private String instructCropCode;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private Integer instructCropType;

    /**
     *裁剪指令单类型(1-销售订单 2-补裁 3-培训样)
     */
    private String instructCropTypeName;


    /**
     * 国家主键
     * */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;


    /**
     * 订单批次
     */
    private String orderBatch;

    /**
     * 订单批次中文
     */
    private String orderBatchName;

    /**
     * 指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)
     */
    private Integer cropStatus;
    /**
     * 指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)
     */
    private String cropStatusName;
    /**
     * 生产单主键
     */
    private String productionOrderId;


    /**
     * 生产单编码
     */
    private String productionNumber;


    /**
     * 下单数
     */
    private Integer settingOrderNum;

    /**
     * 唛架配套数
     */
    private String markerNum;


    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;


    /**
     * 按钮状态
     * 1-编辑 删除 确认唛架
     * 2-编辑 删除 下发裁剪
     * 3-查看 取消裁剪
     */
    private Integer btnsStatus;

    /**
     * 套装款号
     */
    private String suitModelCode;

    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 生管按钮状态
     */
    private Integer productionControlStatus;

}
