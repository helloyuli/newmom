package com.cnatii.mom.common.wms.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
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
public class DeliveryReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 收货单id
     */
    private String id;

    /**
     * 收货单id列表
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
     * 收货单号
     */
    private String deliveryNo;
    /**
     * 精准匹配
     */
    private String eqDeliveryNo;
    /**
     * 收货单号集合
     */
    private List<String> deliveryNoList;

    /**
     * 关联采购订单编号
     */
    private String procureCode;
    /**
     * 精准匹配
     */
    private String eqProcureCode;
    /**
     * 关联采购订单编号集合
     */
    private List<String> procureCodeList;

    /**
     * 关联采购订单批次号
     */
    private String procureBatchCode;
    /**
     * 精准匹配
     */
    private String eqProcureBatchCode;

    /**
     * 缸号
     */
    private String deliveryDyelot;
    /**
     * 精准匹配
     */
    private String eqDeliveryDyelot;
    /**
     * 缸号集合
     */
    private List<String> deliveryDyelotList;

    /**
     * 收货数量
     */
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
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 品名
     */
    private String styleClassifyName;
    /**
     * 精准匹配
     */
    private String eqStyleClassifyName;

    /**
     * 供应商名称
     */
    private String customer;
    /**
     * 精准匹配
     */
    private String eqCustomer;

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
     * 精准匹配
     */
    private String eqQualityDispose;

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
     * 精准匹配
     */
    private String eqDeliveryUser;

    /**
     * 收货日期
     */
    private LocalDate deliveryDate;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

    /**
     * 确认收货按钮状态(1:可用 0:不可用)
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
     * 修改时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 修改时间止
     */
    private LocalDateTime endUpdateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createDateList;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 发货单详情id集合
     */
    private List<String> shippingOrderDetailsIdList;

    /**
     * 发货人
     */
    private String deliveryShipper;

    /**
     * 发货时间
     */
    private LocalDateTime deliveryTime;

    /**
     * 发货单编号
     */
    private String shippingOrderNumber;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单id集合
     */
    private List<String> shippingOrderIdList;

    /**
     * 卷号
     */
    private String volumeNumber;

    /**
     * 是否急单(1-是,0-否)
     */
    private Boolean urgentFlag;


    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;


    /**
     * 栈板管理收货状态(0-待收货 1-已收货 2-部分收货)
     */
    @QueryWrapperConfig(ignore = true)
    private Integer palletStatus;

    /**
     * 栈板管理分配状态(0-待分配 1-已分配 )
     */
    @QueryWrapperConfig(ignore = true)
    private Integer allocationStatus;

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

    /**
     * 是否为栈板分配查询(1-是,0-否)
     */
    private String palletFlag;

    /**
     * 到货日期集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> arrivalDateList;

}
