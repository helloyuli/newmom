package com.cnatii.mom.account.service;

import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;

/**
 * 处理器服务
 *
 * @author wangy
 * @date 2023/04/11
 */
public interface AbstractProcessorService {

    /**
     * 列表处理
     *
     * @param queryDto 查询参数
     * @return com.cnatii.mom.common.lower.dto.view.ViewCommonListDto
     */
    ViewCommonListDto doListProcess(QueryCommonTableDto queryDto);


    /**
     * 待办事项
     *
     * @param queryCommonTableDto 查询公共表dto
     * @return {@link ViewCommonListDto }
     */
    ViewCommonListDto doListBusiness(QueryCommonTableDto queryCommonTableDto);

}
