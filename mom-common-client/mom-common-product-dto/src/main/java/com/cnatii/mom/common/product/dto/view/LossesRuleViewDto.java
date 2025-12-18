package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料采购损耗DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LossesRuleViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 面料采购损耗主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 面料类型
     */
    private String fabricType;

    /**
     * 面料类型名称
     */
    private String fabricTypeName;

    /**
     * 状态(0:未启用 1:已启用)
     */
    private Boolean status;

    /**
     * 损耗率信息集合
     */
    private List<LossViewDto> lossViewDtos;

    /**
     * 损耗规则
     */
    private String lossRule;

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
     * 品牌名称
     */
    private String brandId;

    /**
     * 品牌名称集合
     */
    private List<String> brandIdList;

    /**
     * 品牌名称
     */
    private String brandName;

}
