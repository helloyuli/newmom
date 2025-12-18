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
 * WMS入库单主表DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 入库单id
     */
    private String id;

    /**
     * 入库单id列表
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
    private String procureCode;
    /**
     * 精准匹配
     */
    private String eqProcureCode;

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
    @QueryWrapperConfig(ignore = true)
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
    @QueryWrapperConfig(ignore = true)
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
     * 入库单编号
     */
    private String inReceiptCode;
    /**
     * 精准匹配
     */
    private String eqInReceiptCode;

    /**
     * 入库类型
     */
    private String inReceiptType;
    /**
     * 精准匹配
     */
    private String eqInReceiptType;

    /**
     * 入库数量
     */
    private BigDecimal inQuantity;

    /**
     * 免费入库数量
     */
    private BigDecimal freeInQuantity;

    /**
     * 仓库
     */
    private String warehouseId;
    /**
     * 精准匹配
     */
    private String eqWarehouseId;

    /**
     * 库区主键
     */
    private String areaId;
    /**
     * 精准匹配
     */
    private String eqAreaId;

    /**
     * 库位主键
     */
    private String locationId;
    /**
     * 精准匹配
     */
    private String eqLocationId;

    /**
     * 入库状态
     */
    private Integer inStatus;

    /**
     * 入库时间
     */
    private LocalDateTime inTime;

    /**
     * 入库人
     */
    private String inUserName;
    /**
     * 精准匹配
     */
    private String eqInUserName;

    /**
     * 入库人id
     */
    private String inUserId;
    /**
     * 精准匹配
     */
    private String eqInUserId;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

    /**
     * 检验按钮状态(1:可用 0:不可用)
     */
    private Integer btnsStatus;
    /**
     * 精准匹配
     */
    private String eqBtnsStatus;

    /**
     * 创建时间区间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> createDateList;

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
     * 入库时间起
     */
    private LocalDateTime startInTime;

    /**
     * 入库时间止
     */
    private LocalDateTime endInTime;

    /**
     * 发货单id
     */
    private String shippingOrderId;

    /**
     * 发货单id集合
     */
    private List<String> shippingOrderIdList;

    /**
     * 收货单号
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
     * 发货单详情id
     */
    private List<String> shippingOrderDetailsIdList;

    /**
     * 排序状态
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean sortStatus;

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
     * 入库时间集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> inTimeList;
}
