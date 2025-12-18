package com.cnatii.mom.lower.service;

import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonTableDto;

/**
 * 公共表格渲染方法定义接口
 *
 * @author WangY
 * @date 2023/08/31
 */
public interface CommonTableService {


    /**
     * 公共表格-表头渲染方法定义
     *
     * @param queryCommonTableDto 查询公共表dto
     * @return {@link ViewCommonTableDto}
     */
    ViewCommonTableDto initTable(QueryCommonTableDto queryCommonTableDto);


    /**
     * 公共表格-列表渲染方法定义
     *
     * @param queryCommonTableDto 查询公共表dto
     * @return {@link Object}
     */
    ViewCommonListDto listTable(QueryCommonTableDto queryCommonTableDto);
}
