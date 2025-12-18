package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelSizeClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 款式基础信息-关联尺码 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelSize", contextId = "ProductModelSizeClient", fallback = ProductModelSizeClientFallback.class)
public interface ProductModelSizeClient {

    /**
     * 根据条件查询款式基础信息-关联尺码 信息
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码 信息
     */
    @PostMapping(value = "/queryByModel")
    ModelSizeViewDto queryByModel(@RequestBody ModelSizeQueryDto queryModelSizeDto);


    /**
     * 查询款式基础信息-关联尺码列表（不分页）
     *
     * @param queryModelSizeDto 查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    @PostMapping(value = "/queryList")
    List<ModelSizeViewDto> queryList(@RequestBody ModelSizeQueryDto queryModelSizeDto);

    /**
     * 批量查询款式基础信息-关联尺码列表（不分页）
     *
     * @param queryModelSizeDto 批量查询款式基础信息-关联尺码dto
     * @return 款式基础信息-关联尺码列表
     */
    @PostMapping(value = "/querySizeList")
    List<ModelSizeViewDto> querySizeList(@RequestBody ModelSizeQueryDto queryModelSizeDto);

}
