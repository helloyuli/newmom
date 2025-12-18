package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BrandStandardRatioQueryDto extends CommonQueryDto implements Serializable {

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
     * 标准比例表主键
     */
    private String id;

    /**
     * 标准比例表主键列表
     */
    private List<String> idList;

    /**
     * 租户id
     */
    private String tenantId;


    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 品牌代码
     */
    private String brandCode;

    /**
     * 工段id
     */
    private String workshopId;

    /**
     * 工段名称
     */
    private String workshopName;

    /**
     * 工段代码
     */
    private String workshopCode;

    /**
     * 品牌大类
     */
    private String brandCategories;


    /**
     * 订单数大于等于
     */
    private BigDecimal minOrderNum;

    /**
     * 订单数小于
     */
    private BigDecimal maxOrderNum;

    /**
     * 标准比例值
     */
    private BigDecimal standardRatio;

    /**
     * 订单类别
     */
    private String orderCategory;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
