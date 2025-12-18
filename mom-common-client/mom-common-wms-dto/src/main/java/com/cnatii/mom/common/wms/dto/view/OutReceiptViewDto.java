package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
public class OutReceiptViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 出库类型Name
     */
    private String outReceiptTypeName;

    /**
     * 仓库主键
     */
    private String warehouseId;

    /**
     * 仓库名称
     */
    private String warehouseIdName;

    /**
     * 库区主键
     */
    private String areaId;

    /**
     * 库区名称
     */
    private String areaIdName;

    /**
     * 库位主键
     */
    private String locationId;

    /**
     * 库位名称
     */
    private String locationIdName;

    /**
     * 松布状态(0:未松布 1:已松布 2:未完成)
     */
    private Integer relaxClothResultStatus;

    /**
     * 松布结果状态Name(1:已松布 0：未松布)
     */
    private String relaxClothResultStatusName;

    /**
     * 出库状态
     */
    private Boolean outStatus;

    /**
     * 出库状态Name
     */
    private String outStatusName;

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
     * 物料类型
     */
    private String materialType;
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
     * 出库单按钮状态(1:详情,取消 0:确认出库)
     */
    private Integer btnsStatus;

    /**
     * 是否需要松布(1:是 0:否)
     */
    private String isRelaxClothStatus;

    /**
     * 面料领料单id
     */
    private String fabricPickingId;

    /**
     * 裁剪指令单id
     */
    private String instructFormId;

    /**
     * 裁剪任务单号
     */
    private String cropTaskCode;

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
