package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * WMS松布管理明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class RelaxClothDetailViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 松布管理明细id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 松布管理id
     */
    private String relaxClothId;

    /**
     * 松布单号
     */
    private String relaxClothCode;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 颜色
     */
    private String color;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 单位
     */
    private String unit;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;


    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 码长
     */
    private BigDecimal codeLength;

    /**
     * 松布开始时间
     */
    private LocalDateTime relaxClothStartTime;

    /**
     * 松布结束时间
     */
    private LocalDateTime relaxClothEndTime;

    /**
     * 松布结果
     */
    private String relaxClothResult;

    /**
     * 松布静置完成日期
     */
    private LocalDateTime relaxClothQuietTime;


    /**
     * 备注
     */
    private String remarks;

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
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 裁剪计划单号
     */
    private String cropCode;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 发货单编号
     */
    private String shippingOrderNumber;

    /**
     * 松布日期
     */
    private LocalDate relaxClothTime;

    /**
     * 幅宽
     */
    private Integer fabricWidth;

    /**
     * 克重
     */
    private Integer grammage;

    /**
     * 采购数量
     */
    private BigDecimal purchaseQuantity;

    /**
     * 采购行号
     */
    private String orderDetailRowNo;

}
