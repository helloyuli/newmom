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
 * 款式包装表DTO
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelPackageInfoQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 包装方案
     */
    private String packageDesign;


    /**
     * 物料分类
     */
    private String packageType;


    /**
     * 辅料编号
     */
    private String packageNo;


    /**
     * 辅料名称
     */
    private String packageName;


    /**
     * 使用说明
     */
    private String packageMemo;


    /**
     * 单耗
     */
    private BigDecimal unitConsumption;

    /**
     * 供应商
     */
    private String customer;


    /**
     * 初步报价
     */
    private BigDecimal preliminaryPrice;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
