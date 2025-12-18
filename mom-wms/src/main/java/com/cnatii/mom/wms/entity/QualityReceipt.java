package com.cnatii.mom.wms.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * WMS检验单
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class QualityReceipt extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 检验单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 外观检验状态(1:已检验0:未检验)
     */
    private Boolean appearanceQualityStatus;

    /**
     * 外观检验结果(1:合格2:不合格3:让步接收)
     */
    private Integer appearanceQualityResult;

    /**
     * 外观检验处理方式
     */
    private String appearanceQualityDispose;

    /**
     * 是否松布(1:是0:否)
     */
    private Boolean relaxClothStatus;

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
     * 检验按钮状态(1:可用 0:不可用)
     */
    private Integer btnsStatus;


    /**
     * 理化检验状态(1:已检验0:未检验)
     */
    private Boolean chemicalQualityStatus;

    /**
     * 理化检验结果(1:合格2:不合格)
     */
    private Integer chemicalQualityResult;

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
     * 异常描述
     */
    private String abnormalDescription;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;


}
