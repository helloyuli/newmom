package com.cnatii.mom.common.data.dto.view;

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
 * 合并规则(品牌国家)表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataMergingRuleCountryViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 品牌国家关联合并主键
     */
    private String id;
    private String tenantId;

    /**
     * 品牌id
     */
    private String brandId;
    /**
     * 合并规则品牌表主键
     */
    private String mergingRuleBrandId;

    /**
     * 国家id
     */
    private String countryId;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 排序
     */
    private Integer sort;

}
