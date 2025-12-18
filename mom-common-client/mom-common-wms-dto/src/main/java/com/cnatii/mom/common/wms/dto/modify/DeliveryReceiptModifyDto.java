package com.cnatii.mom.common.wms.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * WMS收货单主表DTO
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
public class DeliveryReceiptModifyDto implements Serializable {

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
     * 收货单id
     */
    private String id;

    /**
     * 收货单id集合
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 收货单号
     */
    private String deliveryNo;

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
     * 收货状态(1:已收货|0:待收货)
     */
    private Boolean deliveryStatus;

    /**
     * 检验状态(1:合格2:不合格3:让步接收)
     */
    private Integer qualityStatus;

    /**
     * 处理方式
     */
    private String qualityDispose;

    /**
     * 是否松布(1:是 0:否)
     */
    private Boolean relaxClothStatus;

    /**
     * 松布天数
     */
    private Integer relaxClothDays;

    /**
     * 收货人
     */
    private String deliveryUser;

    /**
     * 收货日期
     */
    private LocalDate deliveryDate;

    /**
     * 备注
     */
    private String remarks;

    /**
     * 确认收货按钮状态(1:可用 0:不可用)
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
     * 发货单详情id集合
     */
    private List<String> shippingOrderDetailsIds;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentFlag;

    /**
     * 栈板编号
     */
    private String palletNumber;

    /**
     * 栈板分配人
     */
    private String allocationPersonnel;

    /**
     * 栈板分配时间
     */
    private LocalDateTime allocationTime;

}
