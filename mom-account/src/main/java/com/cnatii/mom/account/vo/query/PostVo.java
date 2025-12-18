package com.cnatii.mom.account.vo.query;

import com.cnatii.mom.account.service.impl.AbstractProcessorServiceImpl;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import org.springframework.stereotype.Component;

/**
 * 页面视图数据渲染器
 *
 * @author WangY
 * @date 2023/09/12
 */
@Component
public class PostVo extends AbstractProcessorServiceImpl {

    @Override
    public ViewCommonListDto doListBusiness(QueryCommonTableDto queryCommonTableDto) {

        return null;
    }
}
