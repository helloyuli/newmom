package com.cnatii.mom.common.product.dto.view;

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
public class TransferTimeRuleViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 培训时间拼接数据
     */
    private String trainingTimeName;

    /**
     * 裁剪配套日期
     */
    private Integer cropMatchingDate;

    /**
     * 裁剪配齐日期
     */
    private Integer trimmingMatchingDate;

    /**
     * 裁剪配齐日期拼接数据
     */
    private String trimmingMatchingDateName;


    /**
     * 裁剪配套日期拼接数据
     */
    private String cropMatchingDateName;

    /**
     * 产前样/报补裁日期
     */
    private Integer prenatalSampleDate;

    /**
     * 产前样/报补裁日期拼接数据
     */
    private String prenatalSampleDateName;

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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    /**
     * 删除按钮状态(0:不可用 1:可用)
     */
    private Integer btnsStatus;

}
