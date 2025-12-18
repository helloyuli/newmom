package com.cnatii.mom.common.hanger.dto.query;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @Description: 产量明细管理报表
 * @Author: sxm
 * @Date: 2024/4/12 13:20
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductionModelQueryDto implements Serializable {
    private Integer index;

    private Integer size;

    /**
     * @Description: 款号或品名搜索条件
     * @Author: sxm
     * @Date: 2024/8/7 13:22
     */
    private String searchCriteria;
}
