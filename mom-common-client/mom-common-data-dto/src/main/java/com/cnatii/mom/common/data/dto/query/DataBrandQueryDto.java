package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 品牌表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataBrandQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 品牌表主键
     */
    private String id;

    /**
     * 不等于的品牌主键
     */
    private String neId;

    /**
     * 品牌表主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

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
     * 品牌名称集合
     */
    private List<String> brandNameList;

    /**
     * 精准匹配
     */
    private String eqBrandName;
    /**
     * 精准匹配
     */
    private String eqEscmBrandName;

    /**
     * escm品牌名称列表
     */
    private List<String> escmBrandNameList;

    /**
     * 来源标志
     */
    private String source;
    /**
     * 精准匹配
     */
    private String eqSource;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * pdm展示
     */
    private Integer pdmShow;

    /**
     * 启用标志（1-启用，0-禁用）
     */
    private Integer enableFlag;

}
