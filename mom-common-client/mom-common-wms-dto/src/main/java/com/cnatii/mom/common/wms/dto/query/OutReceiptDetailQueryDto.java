package com.cnatii.mom.common.wms.dto.query;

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
 * 出库单明细DTO
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OutReceiptDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 出库单明细id
     */
    private String id;

    /**
     * 出库单明细id列表
     */
    private List<String> idList;

    /**
     * 出库单id
     */
    private String outReceiptId;
    /**
     * 精准匹配
     */
    private String eqOutReceiptId;

    /**
     * 租户ID
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 缸号
     */
    private String deliveryDyelot;
    /**
     * 精准匹配
     */
    private String eqDeliveryDyelot;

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
     * 单位
     */
    private String unit;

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
     * 发货单详情id
     */
    private String shippingOrderDetailsId;

}
