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
 * WMS检验单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class QualityReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 检验单id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 检验单编号
     */
    private String qualityCode;

    /**
     * 收货单主键
     */
    private String deliveryId;

    /**
     * 面料类型
     */
    private String fabricType;

    /**
     * 面料类型Name
     */
    private String fabricTypeName;

    /**
     * 关联采购订单编号
     */
    private String procureCode;

    /**
     * 关联采购订单批次号
     */
    private String procureBatchCode;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 收货数量
     */
    private BigDecimal deliverySum;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 门幅
     */
    private String width;

    /**
     * 克重
     */
    private String gram;

    /**
     * 包装信息
     */
    private String packaging;

    /**
     * 等级(ABCD)
     */
    private String grade;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 单位
     */
    private String unit;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料类型
     */
    private String materialType;

    /**
     * 物料类型Name (1:面料 2:辅料)
     */
    private String materialTypeName;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 供应商名称
     */
    private String customer;


    /**
     * 外观检验状态(1:已检验0:未检验)
     */
    private Boolean appearanceQualityStatus;

    /**
     * 外观检验状态Name(1:已检验0:未检验)
     */
    private String appearanceQualityStatusName;

    /**
     * 外观检验结果(1:合格2:不合格 3:让步接收)
     */
    private Integer appearanceQualityResult;

    /**
     * 外观检验结果Name(1:合格2:不合格3:让步接收)
     */
    private String appearanceQualityResultName;

    /**
     * 外观检验处理方式
     */
    private String appearanceQualityDispose;

    /**
     * 是否松布(1:是0:否)
     */
    private Boolean relaxClothStatus;

    /**
     * 是否松布Name(1:是 0:否)
     */
    private String relaxClothStatusName;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;

    /**
     * 外观检验人
     */
    private String appearanceQualityUser;

    /**
     * 外观检验日期
     */
    private LocalDateTime appearanceQualityTime;

    /**
     * 外观检验备注
     */
    private String appearanceRemarks;

    /**
     * 理化检验状态(1:已检验0:未检验)
     */
    private Boolean chemicalQualityStatus;

    /**
     * 理化检验状态中文Name(1:已检验0:未检验)
     */
    private String chemicalQualityStatusName;

    /**
     * 理化检验结果(1:合格2:不合格)
     */
    private Integer chemicalQualityResult;

    /**
     * 理化检验结果中文Name(1:合格2:不合格)
     */
    private String chemicalQualityResultName;

    /**
     * 理化处理方式
     */
    private String chemicalQualityDispose;

    /**
     * 理化检验人
     */
    private String chemicalQualityUser;

    /**
     * 理化检验日期
     */
    private LocalDateTime chemicalQualityTime;

    /**
     * 理化检验备注
     */
    private String chemicalRemarks;

    /**
     * 预估损耗比例%
     */
    private BigDecimal estimatedLossRatio;

    /**
     * 预估补损数量
     */
    private BigDecimal estimatedLossQuantity;

    /**
     * 异常分类(来源:数据字典)
     */
    private String abnormalClassification;

    /**
     * 异常分类中文Name(来源:数据字典)
     */
    private String abnormalClassificationName;

    /**
     * 异常描述
     */
    private String abnormalDescription;

    /**
     * 检验按钮状态(1:可用 0:不可用)
     */
    private Integer btnsStatus;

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
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 收货单编号
     */
    private String deliveryNo;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
