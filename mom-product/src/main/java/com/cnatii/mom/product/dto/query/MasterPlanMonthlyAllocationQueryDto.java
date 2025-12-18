package com.cnatii.mom.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.product.vo.query.MasterPlanMonthlyAllocationCalculateVo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 主计划-月度计划DTO
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MasterPlanMonthlyAllocationQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 月度计划记录ID
     */
    private String masterPlanMonthlyId;

    /**
     * 计算理论下线日期参数集合
     */
    private List<MasterPlanMonthlyAllocationCalculateVo> calculateVoList;
}
