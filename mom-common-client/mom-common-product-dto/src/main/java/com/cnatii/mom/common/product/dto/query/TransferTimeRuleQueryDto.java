package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
public class TransferTimeRuleQueryDto extends CommonQueryDto implements Serializable {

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
     * 转款时间规则主键
     */
    private String id;

    /**
     * 转款时间规则主键列表
     */
    private List<String> idList;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 特殊工艺
     */
    private String specialCraftsmanship;
    /**
     * 精准匹配
     */
    private String eqSpecialCraftsmanship;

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
     * 删除标识(1-已删除,0-未删除)
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
