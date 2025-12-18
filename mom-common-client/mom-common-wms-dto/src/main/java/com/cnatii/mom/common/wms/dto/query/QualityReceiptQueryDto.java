package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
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
public class QualityReceiptQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 检验单id
     */
    private String id;

    /**
     * 检验单id列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 检验单编号
     */
    private String qualityCode;
    /**
     * 精准匹配
     */
    private String eqQualityCode;

    /**
     * 收货单主键
     */
    private String deliveryId;
    /**
     * 精准匹配
     */
    private String eqDeliveryId;

    /**
     * 收货单主键集合
     */
    private List<String> deliveryIdList;

    /**
     * 关联采购订单编号
     */
    @QueryWrapperConfig(ignore = true)
    private String procureCode;
    /**
     * 精准匹配
     */
    private String eqProcureCode;

    /**
     * 关联采购订单批次号
     */
    @QueryWrapperConfig(ignore = true)
    private String procureBatchCode;
    /**
     * 精准匹配
     */
    private String eqProcureBatchCode;

    /**
     * 缸号
     */
    @QueryWrapperConfig(ignore = true)
    private String deliveryDyelot;
    /**
     * 精准匹配
     */
    private String eqDeliveryDyelot;

    /**
     * 收货数量
     */
    @QueryWrapperConfig(ignore = true)
    private BigDecimal deliverySum;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 颜色
     */
    private String color;
    /**
     * 精准匹配
     */
    private String eqColor;

    /**
     * 门幅
     */
    private String width;
    /**
     * 精准匹配
     */
    private String eqWidth;

    /**
     * 克重
     */
    private String gram;
    /**
     * 精准匹配
     */
    private String eqGram;

    /**
     * 包装信息
     */
    private String packaging;
    /**
     * 精准匹配
     */
    private String eqPackaging;

    /**
     * 等级(ABCD)
     */
    private String grade;
    /**
     * 精准匹配
     */
    private String eqGrade;

    /**
     * 价格
     */
    private BigDecimal price;

    /**
     * 单位
     */
    private String unit;
    /**
     * 精准匹配
     */
    private String eqUnit;

    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 精准匹配
     */
    private String eqMaterialName;

    /**
     * 物料编号
     */
    private String materialCode;
    /**
     * 精准匹配
     */
    private String eqMaterialCode;

    /**
     * 物料类型
     */
    private String materialType;
    /**
     * 精准匹配
     */
    private String eqMaterialType;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 供应商名称
     */
    @QueryWrapperConfig(ignore = true)
    private String customer;
    /**
     * 精准匹配
     */
    private String eqCustomer;

    /**
     * 面料类型
     */
    private String fabricType;
    /**
     * 精准匹配
     */
    private String eqFabricType;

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
     * 精准匹配
     */
    private String eqAppearanceQualityDispose;

    /**
     * 是否松布(1:是0:否)
     */
    private Boolean relaxClothStatus;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;
    /**
     * 精准匹配
     */
    private Integer eqRelaxClothDays;

    /**
     * 外观检验人
     */
    private String appearanceQualityUser;
    /**
     * 精准匹配
     */
    private String eqAppearanceQualityUser;

    /**
     * 外观检验日期
     */
    private LocalDateTime appearanceQualityTime;

    /**
     * 外观检验备注
     */
    private String appearanceRemarks;
    /**
     * 外观检验备注 精准匹配
     */
    private String eqAppearanceRemarks;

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
     * 精准匹配
     */
    private String eqChemicalQualityDispose;

    /**
     * 理化检验人
     */
    private String chemicalQualityUser;
    /**
     * 精准匹配
     */
    private String eqChemicalQualityUser;

    /**
     * 理化检验日期
     */
    private LocalDateTime chemicalQualityTime;

    /**
     * 理化检验备注
     */
    private String chemicalRemarks;
    /**
     *精准匹配
     */
    private String eqChemicalRemarks;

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
     * 检验按钮状态(1:可用 0:不可用)
     */
    private String eqBtnsStatus;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单id集合
     */
    private List<String> shippingOrderIdList;

    /**
     * 收货单编号
     */
    @QueryWrapperConfig(ignore = true)
    private String deliveryNo;

    /**
     * 卷号
     */
    @QueryWrapperConfig(ignore = true)
    private String volumeNumber;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 发货单详情id集合
     */
    private List<String> shippingOrderDetailsIdList;

}
