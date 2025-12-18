package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.report.client.YearProductionClient;
import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@Component
public class YearProductionClientFallback implements YearProductionClient {

    @Override
    public List<YearProductionViewDto> queryList(YearProductionQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void batchAdd(List<YearProductionAddDto> addDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void batchDel(List<YearProductionViewDto> oldParentList) {
        throw new RuntimeException("访问接口异常");
    }
}
