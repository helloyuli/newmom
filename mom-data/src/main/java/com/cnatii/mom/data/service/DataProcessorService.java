package com.cnatii.mom.data.service;

import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;

/**
 * 分发器
 *
 * @author WangY
 * @date 2023/09/12
 */
public interface DataProcessorService {

    ViewCommonListDto doListProcess(QueryCommonTableDto queryDto);


    ViewCommonListDto doListBusiness(QueryCommonTableDto queryCommonTableDto);
}
