package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataSeriesClientFallback;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 系列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/series", contextId = "DataSeriesClient", fallback = DataSeriesClientFallback.class)
public interface DataSeriesClient {

    /**
     * 同步数据
     *
     * @return 新增结果
     */
    @PostMapping("/addOrUpdate")
    Boolean addOrUpdate(@RequestBody List<DataSeriesAddDto> list);

    /**
     * 同步数据
     *
     * @return 新增结果
     */
    @PostMapping("/addOrUpdate")
    Boolean addOrUpdate(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody List<DataSeriesAddDto> list);


    /**
     * 根据id查询系列信息
     *
     * @param id 系列id
     * @return 系列详情
     */
    @GetMapping(value = "/queryById")
    DataSeriesViewDto queryById(@RequestParam("id") String id);

    /**
     * 根据条件查询系列信息
     *
     * @param queryDto 查询dto
     * @return 系列详情
     */
    @PostMapping(value = "/queryByModel")
    DataSeriesViewDto queryByModel(@RequestBody DataSeriesQueryDto queryDto);

    /**
     * 系列查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DataSeriesViewDto }>
     */
    @PostMapping("/queryList")
    List<DataSeriesViewDto> queryList(@RequestBody DataSeriesQueryDto queryDto);
}
