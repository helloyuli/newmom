package com.cnatii.mom.common.data.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 合并规则品牌表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataMergingRuleBrandQueryDto extends CommonQueryDto implements Serializable {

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
     * 品牌国家关联合并主键
     */
    private String id;

    /**
     * 品牌国家关联合并主键列表
     */
    private List<String> idList;
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 品牌id
     */
    private String brandId;
    /**
     * 精准匹配
     */
    private String eqBrandId;

    /**
     * 品牌代码
     */
    private String brandCode;
    /**
     * 精准匹配
     */
    private String eqBrandCode;

    /**
     * 品牌名称
     */
    private String brandName;
    /**
     * 精准匹配
     */
    private String eqBrandName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
