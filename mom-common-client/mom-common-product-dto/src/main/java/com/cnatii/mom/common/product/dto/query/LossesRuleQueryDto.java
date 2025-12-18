package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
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
public class LossesRuleQueryDto extends CommonQueryDto implements Serializable {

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
     * 面料采购损耗主键
     */
    private String id;
    /**
     * 不等于面料采购损耗主键
     */
    private String neId;

    /**
     * 面料采购损耗主键列表
     */
    private List<String> idList;

    /**
     * 规则名称
     */
    private String ruleName;
    /**
     * 精准匹配
     */
    private String eqRuleName;

    /**
     * 面料类型
     */
    private String fabricType;
    /**
     * 精准匹配
     */
    private String eqFabricType;

    /**
     * 状态(0:未启用 1:已启用)
     */
    private Boolean status;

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

    /**
     * 品牌名称
     */
    private String brandId;

}
