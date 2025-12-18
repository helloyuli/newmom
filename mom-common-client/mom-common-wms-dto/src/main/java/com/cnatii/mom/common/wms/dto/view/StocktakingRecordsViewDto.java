package com.cnatii.mom.common.wms.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 盘点记录DTO
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StocktakingRecordsViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 盘点记录id
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 关联库存id
     */
    private String stockReceiptId;

    /**
     * 库存数量
     */
    private BigDecimal stockQuantity;

    /**
     * 盘点数量
     */
    private BigDecimal stocktakingQuantity;

    /**
     * 盘点类型(0:盘盈 1:盘亏)
     */
    private Integer stocktakingType;

    /**
     * 盘点人
     */
    private String stocktakingName;

    /**
     * 盘点类型(0:盘盈 1:盘亏)
     */
    private String stocktakingTypeName;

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

}
