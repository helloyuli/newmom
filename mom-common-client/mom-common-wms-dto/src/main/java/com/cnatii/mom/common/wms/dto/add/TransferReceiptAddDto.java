package com.cnatii.mom.common.wms.dto.add;

import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 物料调拨单DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferReceiptAddDto implements Serializable {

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
     * 租户ID
     */
    private String tenantId;

    /**
     * 调出物料库存id
     */
    private String stockDetailsReceiptId;

    /**
     * 调拨单编号
     */
    private String transferOrderNumber;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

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
     * 颜色
     */
    private String color;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 库存数量
     */
    private BigDecimal transferStockQuantity;

    /**
     * 调拨数量
     */
    private BigDecimal transferQuantity;

    /**
     * 调拨款号
     */
    private String transferModelCode;

    /**
     * 调拨货号
     */
    private String transferArticleNo;

    /**
     * 调拨审核状态(0:待审核 1:已审核)
     */
    private Integer transferStatus;

    /**
     * 调拨审核结果(0:不通过 1:通过)
     */
    private Integer transferResult;

    /**
     * 审核人
     */
    private String reviewedBy;

    /**
     * 审核时间
     */
    private LocalDateTime auditTime;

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
     * 调出的库存信息
     */
    private List<StockReceiptViewDto> stockReceiptPutVoList;

    /**
     * 调出的库存明细信息
     */
    private List<StockDetailsReceiptViewDto> stockDetailsReceiptGetVos;

}
