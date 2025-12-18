package com.cnatii.mom.common.entity.dto;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import lombok.Data;

/**
 * 公共查询dto
 *
 * @author WangY
 * @date 2023/10/25
 */
@Data
public class CommonQueryDto {

    /**
     * 排序字段
     */
    @QueryWrapperConfig(ignore = true)
    private String sortColumn;
}
