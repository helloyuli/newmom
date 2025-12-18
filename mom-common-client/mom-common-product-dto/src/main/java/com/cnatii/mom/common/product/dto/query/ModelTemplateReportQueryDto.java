package com.cnatii.mom.common.product.dto.query;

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
 * 模板报表查询条件DTO
 * </p>
 *
 * @author WangY
 * @since 2025-11-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ModelTemplateReportQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    
    private List<String> monthRangeList;

    /**
     * 开始月份，格式：yyyy-MM
     */
    private String startMonth;

    /**
     * 结束月份，格式：yyyy-MM
     */
    private String endMonth;
}
