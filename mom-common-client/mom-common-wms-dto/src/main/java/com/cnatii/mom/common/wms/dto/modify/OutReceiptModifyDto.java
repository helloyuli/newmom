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
public class OutReceiptModifyDto implements Serializable {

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
     * 出库单id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 出库单编号
     */
    private String outReceiptCode;

    /**
     * 出库类型
     */
    private String outReceiptType;

    /**
     * 仓库主键
     */
    private String warehouseId;

    /**
     * 库区主键
     */
    private String areaId;

    /**
     * 库位主键
     */
    private String locationId;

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
     * 物料编号
     */
    private String materialCode;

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
     * 出库时间
     */
    private LocalDateTime outTime;

    /**
     * 出库人id
     */
    private String outUserId;

    /**
     * 备注
     */
    private String remarks;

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
     * 库存信息列表
     */
//    private List<StockReceiptModifyDto> stockReceiptPutVoList;


    /**
     * 库存信息明细列表
     */
    private List<StockDetailsReceiptModifyDto> stockDetailsReceiptPutVos;

    /**
     * 面料领料单id
     */
    private String fabricPickingId;

    /**
     * 裁剪指令单id
     */
    private String instructFormId;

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


}
