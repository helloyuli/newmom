package com.cnatii.mom.account.service.impl;

import com.cnatii.mom.account.service.AbstractProcessorService;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import org.springframework.stereotype.Component;

/**
 * 分发器    实现类
 *
 * @author WangY
 * @date 2023/09/12
 */
@Component
public abstract class AbstractProcessorServiceImpl implements AbstractProcessorService {


    /**
     * 公共列表实现方法
     *
     * @param queryDto 查询dto
     * @return {@link ViewCommonListDto}
     */
    @Override
    public ViewCommonListDto doListProcess(QueryCommonTableDto queryDto) {
        return doListBusiness(queryDto);
    }
}
