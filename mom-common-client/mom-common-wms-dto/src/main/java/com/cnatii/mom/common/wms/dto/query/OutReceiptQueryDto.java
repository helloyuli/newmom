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
 * WMS出库单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutReceiptQueryDto extends CommonQueryDto implements Serializable {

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
     * 出库单id
     */
    private String id;

    /**
     * 出库单id列表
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
     * 出库单编号
     */
    private String outReceiptCode;
    /**
     * 精准匹配
     */
    private String eqOutReceiptCode;

    /**
     * 出库类型
     */
    private String outReceiptType;
    /**
     * 精准匹配
     */
    private String eqOutReceiptType;

    /**
     * 仓库主键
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
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
    private Integer relaxClothResultStatus;

    /**
     * 出库状态
     */
    private Boolean outStatus;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 剩余数量
     */
    private BigDecimal spareQuantity;

    /**
     * 出库数量
     */
    private BigDecimal outQuantity;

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
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 出库人
     */
    private String outUser;
    /**
     * 精准匹配
     */
    private String eqOutUser;

    /**
     * 出库时间
     */
    private LocalDateTime outTime;

    /**
     * 出库时间列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> outTimeList;

    /**
     * 出库人id
     */
    private String outUserId;
    /**
     * 精准匹配
     */
    private String eqOutUserId;

    /**
     * 备注
     */
    private String remarks;
    /**
     * 精准匹配
     */
    private String eqRemarks;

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
     * 出库时间起
     */
    private LocalDateTime startOutTime;

    /**
     * 出库时间止
     */
    private LocalDateTime endOutTime;

    /**
     * 缸号
     */
    private String deliveryDyelot;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 面料领料单id
     */
    private String fabricPickingId;

    /**
     * 裁剪指令单id
     */
    private String instructFormId;

    /**
     * 裁剪指令单id集合
     */
    private List<String> instructFormIdList;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

    /**
     *发货单详情id
     */
    private String shippingOrderDetailsId;

    /**
     * 颜色
     */
    private String color;

    /**
     * 领料日期
     */
    private LocalDate pickingTime;

    /**
     * 领料单汇总主表主键
     */
    private String fabricPickingHeaderId;

    /**
     * 领料单汇总主表主键
     */
    private List<String> fabricPickingHeaderIdList;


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
     * 卷号
     */
    private String volumeNumber;

}
