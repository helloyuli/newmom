package com.cnatii.mom.common.wms.dto.view;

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
 * 退货任务明细(退货单)DTO
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReturnTaskDetailsReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 退货任务明细id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 退货明细单号
     */
    private String returnDetailNumber;

    /**
     * 退货任务单号
     */
    private String returnTaskNumber;

    /**
     * 退货数量
     */
    private BigDecimal returnQuantity;

    /**
     * 退货是否完成(0:未完成,1:已完成)
     */
    private Integer returnDetailStatus;

    /**
     * 按钮控制
     */
    private Integer btnsStatus;

    /**
     * 退货是否完成(0:未完成,1:已完成)
     */
    private String returnDetailStatusName;

    /**
     * 库存明细主键
     */
    private String stockDetailsReceiptId;

    /**
     * 发货明细id(物料二维码)
     */
    private String shippingOrderDetailsId;

    /**
     * 备注
     */
    private String remark;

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
     * 退货任务id
     */
    private String returnTaskReceiptId;

    /**
     * 供应商名称
     */
    private String customer;


    /**
     * 采购单号
     */
    private String procureCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 颜色
     */
    private String color;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 单位
     */
    private String unit;

    /**
     * 退货数量
     */
    private BigDecimal stockQuantity;

    /**
     * 外观检验结果(1:合格2:不合格3:让步接收)
     */
    private String appearanceQualityResult;

    /**
     * 外观处理方式
     */
    private String appearanceQualityDispose;

    /**
     * 异常分类(来源:数据字典)1,2,3
     */
    private String abnormalClassification;

    /**
     * '外观处理方式'
     */
    private String abnormalDescription;

    /**
     * 理化检验结果(1:合格2:不合格)
     */
    private String chemicalQualityResult;

    /**
     * 理化处理方式
     */
    private String chemicalQualityDispose;


}
