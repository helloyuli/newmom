package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * <p>
 * DTO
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
public class LossViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 损耗主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 损耗规则id
     */
    private String lossesRuleId;

    /**
     * 订单数
     */
    private Integer orderQuantityGt;

    /**
     * 损耗值
     */
    private BigDecimal lossValue;

    /**
     * 是否可编辑限制
     */
    private transient Map<String,Boolean> orderQuantityGt_cellConfig;

    /**
     * 按钮显示限制状态
     * */
    private Integer btnsStatus;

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

}
