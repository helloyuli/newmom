package com.cnatii.mom.common.product.dto.modify;

import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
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
public class PurchaseRequestModifyDto implements Serializable {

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
     * 采购申请主键
     */
    private String id;

    /**
     * 采购申请主键集合
     */
    private List<String> idList;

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
     * 申请类型(0:普通 1:让步接收)
     */
    private Integer requestType;

    /**
     * 让步接收检验id
     */
    private String qualityId;

    /**
     * 实际补损数量
     */
    private BigDecimal actualLossQuantity;

    /**
     * 原采购订单信息
     */
    private List<PurchaseOrderDetailViewDto> oldPurchaseOrderDetailViewDtos;
}
