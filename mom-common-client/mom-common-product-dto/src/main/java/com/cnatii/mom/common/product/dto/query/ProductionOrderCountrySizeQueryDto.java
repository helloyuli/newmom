package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 生产订单关联国家DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ProductionOrderCountrySizeQueryDto extends CommonQueryDto implements Serializable {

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
     * 生产订单国家主键
     */
    private String productionOrderCountryId;

    /**
     * 生产订单国家主键
     */
    private List<String> productionOrderCountryIdList;

    /**
     * 销售订单ID
     */
    private String orderId;

    /**
     * 销售订单ID
     */
    private List<String> orderIdList;

    /**
     * 货号(款号+色组)
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 颜色
     */
    private String colour;
    
    /**
     * 预计交期
     */
    private LocalDate deliveryTime;

    /**
     * 批次
     */
    private String orderBatch;

    /**
     * 数量
     */
    private Long number;

    /**
     * sap 尺码行号
     */
    private String vbelp;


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
