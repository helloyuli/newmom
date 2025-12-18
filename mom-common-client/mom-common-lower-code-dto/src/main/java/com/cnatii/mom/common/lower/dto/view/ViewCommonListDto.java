package com.cnatii.mom.common.lower.dto.view;

import lombok.Data;

/**
 * 公共表格查询列表展现对象
 *
 * @author WangY
 * @date 2023/09/11
 */
@Data
public class ViewCommonListDto {

    /**
     * 数据对象
     */
    private transient Object body;

    /**
     * 分页对象
     */
    private transient Object page;
}
