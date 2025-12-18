package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 转款时间规则DTO
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class TransferTimeRuleModifyDto implements Serializable {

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
     * 转款时间规则主键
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
     * 特殊工艺
     */
    private String specialCraftsmanship;

    /**
     * 培训时间
     */
    private Integer trainingTime;

    /**
     * 裁剪配套日期
     */
    private Integer cropMatchingDate;

    /**
     * 裁剪配齐日期
     */
    private Integer trimmingMatchingDate;

    /**
     * 产前样/报补裁日期
     */
    private Integer prenatalSampleDate;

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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

}
