package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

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
public class QualityReceiptModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 外观检验状态(1:已检验0:未检验)
     */
    private Boolean appearanceQualityStatus;

    /**
     * 外观检验结果(1:合格2:不合格 3:让步接收)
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
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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
     * 异常分类集合
     */
    private List<String> abnormalClassificationList;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
