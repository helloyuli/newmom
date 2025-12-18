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
 * 合并规则(品牌国家)表DTO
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
public class DataMergingRuleCountryQueryDto extends CommonQueryDto implements Serializable {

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
     * 品牌国家关联合并主键
     */
    private String id;

    /**
     * 品牌国家关联合并主键列表
     */
    private List<String> idList;

    /**
     * 品牌id
     */
    private String brandId;

    /**
     * 合并规则品牌表主键
     */
    private String mergingRuleBrandId;
    /**
     * 合并规则品牌表主键List
     */
    private List<String> mergingRuleBrandIdList;
    /**
    * 精准匹配
    */
    private String  eqMergingRuleBrandId;

    /**
     * 国家id
     */
    private String countryId;
    /**
    * 精准匹配
    */
    private String  eqCountryId;

    /**
     * 国家id列表
     */
    private List<String> countryIdList;


    /**
     * 国家代码
     */
    private String countryCode;
    /**
    * 精准匹配
    */
    private String  eqCountryCode;

    /**
     * 国家名称
     */
    private String countryName;
    /**
    * 精准匹配
    */
    private String  eqCountryName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
