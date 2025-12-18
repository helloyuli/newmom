package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 采购申请DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PurchaseRequestViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 采购申请主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 采购申请单号
     */
    private String requestNumber;

    /**
     * 待采购订单主键
     */
    private String procurementOrderId;

    /**
     * 采购订单编号
     */
    private String purchaseNumber;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 材料厂
     */
    private String materialsFactory;

    /**
     * 申请人
     */
    private String applicantName;

    /**
     * 申请时间
     */
    private LocalDateTime applicationTime;

    /**
     * 状态(1:待审批 2:通过 3:已取消 4:驳回)
     */
    private Integer requestStatus;

    /**
     * 状态中文名
     */
    private String requestStatusName;

    /**
     * 驳回原因
     */
    private String rejectRemark;

    /**
     * 审批流按钮是否可用(0:显示取消按钮 1:显示通过，驳回按钮 2:不显示通过，驳回按钮)
     */
    private Integer btnsStatus;

    /**
     * 联查条件
     */
    private String selectParam;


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
     * 阶段-字典表详情-name
     * */
    private String stageDictionaryDetailName;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 申请类型(0:普通 1:让步接收)
     */
    private Integer requestType;

    /**
     * 让步接收检验id
     */
    private String qualityId;

    /**
     * 申请类型(0:普通 1:让步接收)
     */
    private String requestTypeName;

    /**
     * 旧的采购订单信息
     */
    private List<PurchaseOrderDetailViewDto> oldPurchaseOrderDetailViewDtos;

    /**
     * 收货数量
     */
    private BigDecimal deliverySum;

    /**
     * 外观检验结果Name(1:合格2:不合格3:让步接收)
     */
    private String appearanceQualityResultName;

    /**
     * 预估损耗比例%
     */
    private BigDecimal estimatedLossRatio;

    /**
     * 预估补损数量
     */
    private BigDecimal estimatedLossQuantity;

    /**
     * 异常描述
     */
    private String abnormalDescription;

    /**
     * 外观检验处理方式
     */
    private String appearanceQualityDispose;

    /**
     * 实际补损数量
     */
    private BigDecimal actualLossQuantity;


    /**
     * 采购订单编号
     * */
    private String purchaseOrderNumber;


    /**
     * 物料类型
     * */
    private String materialType;

    /**
     * 商品编号
     */
    private String productCode;

    /**
     * 物料编号
     * */
    private String materialNo;


    /**
     * 材料名称
     */
    private String materialName;

    /**
     * 下单数
     * */
    private BigDecimal orderConverNumber;

    /**
     * 单位
     */
    private String unit;

    /**
     * 备注
     */
    private String memo;
}
