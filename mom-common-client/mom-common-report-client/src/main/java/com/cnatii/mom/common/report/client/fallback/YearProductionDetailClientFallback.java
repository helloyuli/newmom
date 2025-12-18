package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.report.client.YearProductionDetailClient;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@Component
public class YearProductionDetailClientFallback implements YearProductionDetailClient {

    @Override
    public List<YearProductionDetailViewDto> queryList(YearProductionDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public void batchAdd(List<YearProductionDetailAddDto> addDtoList) {
        throw new RuntimeException("访问接口异常");
    }
}
