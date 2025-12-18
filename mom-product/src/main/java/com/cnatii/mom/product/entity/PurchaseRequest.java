package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;

/**
 * <p>
 * 采购申请
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PurchaseRequest extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 采购申请主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 申请类型(0:普通 1:让步接收)
     */
    private Integer requestType;

    /**
     * 让步接收检验id
     */
    private String qualityId;

}
