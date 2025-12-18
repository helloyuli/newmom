package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class LossQueryDto extends CommonQueryDto implements Serializable {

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
     * 损耗主键
     */
    private String id;

    /**
     * 损耗主键列表
     */
    private List<String> idList;

    /**
     * 损耗规则id
     */
    private String lossesRuleId;
    /**
     * 精准匹配
     */
    private String eqLossesRuleId;
    /**
     * 损耗规则id集合
     */
    private List<String> lossesRuleIdList;

    /**
     * 订单数
     */
    private Integer orderQuantityGt;

    /**
     * 损耗值
     */
    private BigDecimal lossValue;

    /**
     * 删除标识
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
