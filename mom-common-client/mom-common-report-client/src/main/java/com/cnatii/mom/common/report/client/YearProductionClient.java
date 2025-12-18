package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.YearProductionClientFallback;
import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_year_production", contextId = "YearProductionClient", fallback = YearProductionClientFallback.class)
public interface YearProductionClient {
    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link YearProductionViewDto }>
     */
    @PostMapping("/queryList")
    List<YearProductionViewDto> queryList(@RequestBody YearProductionQueryDto queryDto);

    /**
     * 批量添加
     *
     * @param addDtoList 将dto添加到列表
     */
    @PostMapping("/batchAdd")
    void batchAdd(@RequestBody List<YearProductionAddDto> addDtoList);

    /**
     * 批处理del
     *
     * @param oldParentList 旧父列表
     */
    @PostMapping("/batchDel")
    void batchDel(@RequestBody List<YearProductionViewDto> oldParentList);
}
