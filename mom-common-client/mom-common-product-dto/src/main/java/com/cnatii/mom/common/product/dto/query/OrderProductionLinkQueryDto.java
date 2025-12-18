package com.cnatii.mom.common.product.dto.query;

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
 * 销售订单关联生产订单表DTO
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class OrderProductionLinkQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键ID
     */
    private String id;

    /**
     * 主键ID列表
     */
    private List<String> idList;

    /**
     * 租户ID
     */
    private String tenantId;


    /**
     * 销售订单主键
     */
    private String orderId;

    /**
     * 销售订单主键列表
     */
    private List<String> orderIdList;


    /**
     * 生产订单主键
     */
    private String productionOrderId;

    /**
     * 生产订单主键列表
     */
    private List<String> productionOrderIdList;

    /**
     * 生产订单号
     */
    private String productionNumber;

    /**
     * 生产订单号列表
     */
    private List<String> productionNumberList;


    /**
     * 创建人主键
     */
    private String creator;


    /**
     * 创建人姓名
     */
    private String createName;


    /**
     * 修改人主键
     */
    private String updater;


    /**
     * 修改人姓名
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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
