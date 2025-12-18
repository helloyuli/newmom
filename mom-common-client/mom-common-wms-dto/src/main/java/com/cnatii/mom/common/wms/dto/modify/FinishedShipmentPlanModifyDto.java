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
 * 成品仓出货计划表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class FinishedShipmentPlanModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 装箱区列表
     */
    private List<String> packingAreaIdList;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 采购订单号
     */
    private String poNum;

    /**
     * 行号
     */
    private String rowNo;

    /**
     * 仓库主键
     */
    private String warehouseId;

    /**
     * 仓库名称
     */
    private String warehouseName;

    /**
     * 应季属性
     */
    private String quarterlyAttribute;

    /**
     * 订单数量
     */
    private Integer orderQuantity;

    /**
     * 计划入库日期
     */
    private LocalDate plannedReceiptDate;

    /**
     * 计划入库量
     */
    private Integer plannedReceiptQuantity;

    /**
     * 计划出库日期
     */
    private LocalDate plannedDeliveryDate;

    /**
     * 物料确认状态(1入库|0不入库)
     */
    private Boolean materialPersonStatus;

    /**
     * 出库数量
     */
    private Integer deliveryQuantity;

    /**
     * escm主键
     */
    private String escmId;

    /**
     * 完成状态(0未完成|1已完成)
     */
    private Boolean finishStatus;

    /**
     * 出库状态(0未完成|1已完成)
     */
    private Boolean deliveryStatus;

    /**
     * 出库箱数
     */
    private Integer deliveryCaseNumber;

    /**
     * 生产备注
     */
    private String productionRemark;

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

}
