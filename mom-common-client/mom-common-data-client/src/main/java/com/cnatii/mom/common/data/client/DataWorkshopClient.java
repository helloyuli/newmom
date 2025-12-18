package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataWorkshopClientFallback;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 工段表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/workshop", contextId = "DataWorkshopClient", fallback = DataWorkshopClientFallback.class)
public interface DataWorkshopClient {

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link DataWorkshopViewDto }
     */
    @GetMapping("/queryById/{id}")
    DataWorkshopViewDto queryById(@PathVariable("id") String id);

    /**
     * 按代码查询
     *
     * @param code 密码
     * @return {@link DataWorkshopViewDto }
     */
    @GetMapping("/queryByCode/{code}")
    DataWorkshopViewDto queryByCode(@PathVariable("code") String code);

    /**
     * 查询列表
     *
     * @param queryWorkshopDto 查询车间dto
     * @return {@link List }<{@link DataWorkshopViewDto }>
     */
    @PostMapping("/queryList")
    List<DataWorkshopViewDto> queryList(@RequestBody DataWorkshopQueryDto queryWorkshopDto);

    /**
     * 通过指定条件查询工段对象
     *
     * @param queryDto 查询dto
     * @return {@link DataWorkshopViewDto }
     */
    @PostMapping("/queryModel")
    DataWorkshopViewDto queryModel(@RequestBody DataWorkshopQueryDto queryDto);
}
