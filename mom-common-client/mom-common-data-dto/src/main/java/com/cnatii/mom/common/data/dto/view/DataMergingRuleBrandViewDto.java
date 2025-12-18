package com.cnatii.mom.common.data.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 合并规则品牌表DTO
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
public class DataMergingRuleBrandViewDto implements Serializable {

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
     * 品牌代码
     */
    private String brandCode;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 排序
     */
    private Integer sort;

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

    /**
     * 国家列表name拼接(中国、其他国家)
     */
    private String countryName;

    /**
     * 国家列表id列表
     */
    private List<String> countryIdList;

    /**
     * 合并规则(品牌国家)列表
     */
    private List<DataMergingRuleCountryViewDto> mergingRuleCountryList;

}
