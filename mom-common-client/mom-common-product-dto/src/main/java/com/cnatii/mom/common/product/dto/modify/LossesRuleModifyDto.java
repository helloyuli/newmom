package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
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
public class LossesRuleModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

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
     * 状态(0:未启用 1:已启用)
     */
    private Boolean status;

    /**
     * 状态(0:未启用 1:已启用)
     */
    private Boolean actionStatus;

    /**
     * 耗损明细集合
     */
    private List<LossModifyDto> lossViewDtos;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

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



}
