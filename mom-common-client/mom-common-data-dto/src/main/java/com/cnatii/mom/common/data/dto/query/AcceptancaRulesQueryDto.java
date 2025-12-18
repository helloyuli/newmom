package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 仓储允收规则DTO
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class AcceptancaRulesQueryDto extends CommonQueryDto implements Serializable {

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
     * 仓储允收规则主键
     */
    private String id;

    /**
     * 不等于id
     */
    private String neId;

    /**
     * 仓储允收规则主键列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;


    /**
     * 物料档案主键
     */
    private String materialId;

    /**
     * 物料档案主键集合
     */
    private List<String> materialIdList;


    /**
     * 订单数量大于等于
     */
    private BigDecimal orderQuantityGeEt;

    /**
     * 订单数量小于
     */
    private BigDecimal orderQuantityLt;

    /**
     * 计量单位主键
     */
    private String unitId;

    /**
     * 计量单位主键集合
     */
    private List<String> unitIdList;


    /**
     * 固定值
     */
    private BigDecimal fixedValue;

    /**
     * 接收范围(%)
     */
    private BigDecimal receivingRange;

    /**
     * 不超过
     */
    private BigDecimal notMoreThan;

    /**
     * 是否启用(1-启用,0-禁用)
     */
    private Boolean enebleFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 物料分类列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> categoryList;

    /**
     * 单位名称
     */
    private String unitName;

}
