package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.YearProductionDetailClientFallback;
import com.cnatii.mom.common.report.dto.add.YearProductionDetailAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionDetailViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 年度生产总结报表 :含多个类型报表数据 每周六晚上晚上23:58:00通过任务更新数据 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-04-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_year_production_detail", contextId = "YearProductionDetailClient", fallback = YearProductionDetailClientFallback.class)
public interface YearProductionDetailClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YearProductionDetailViewDto }>
     */
    @PostMapping("/queryList")
    public List<YearProductionDetailViewDto> queryList(@RequestBody YearProductionDetailQueryDto queryDto);

    /**
     * 批量添加
     *
     * @param addDtoList 将dto添加到列表
     */
    @PostMapping("/batchAdd")
    void batchAdd(@RequestBody List<YearProductionDetailAddDto> addDtoList);
}
