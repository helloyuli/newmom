package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataProcessLevelClientFallback;
import com.cnatii.mom.common.data.dto.query.DataProcessLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLevelViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 工序等级 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/processLevel", contextId = "DataProcessLevelClient", fallback = DataProcessLevelClientFallback.class)
public interface DataProcessLevelClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataProcessLevelViewDto}>
     */
    @PostMapping("/queryList")
    List<DataProcessLevelViewDto> queryList(DataProcessLevelQueryDto queryDto);

    /**
     * 查询模型
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLevelViewDto }
     */
    @PostMapping("/queryModel")
    DataProcessLevelViewDto queryModel(@RequestBody DataProcessLevelQueryDto queryDto);

    /**
     * 根据主键查询对应的数据
     *
     * @param id 身份证件
     * @return {@link DataProcessLevelViewDto }
     */
    @GetMapping("/queryById/{id}")
    DataProcessLevelViewDto queryById(@PathVariable("id") String id);
}
