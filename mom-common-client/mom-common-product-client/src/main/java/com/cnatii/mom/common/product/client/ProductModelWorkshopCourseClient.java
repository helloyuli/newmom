package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelWorkshopCourseClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 款式-加工方案-裁片流向状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelWorkshopCourse", contextId = "ProductModelWorkshopCourseClient", fallback = ProductModelWorkshopCourseClientFallback.class)
public interface ProductModelWorkshopCourseClient {

    /**
     * 按照调剂查询裁片流向
     *
     * @param queryDto 查询条件
     * @return 返回列表
     */
    @PostMapping(value = "/queryList")
    List<ModelWorkshopCourseViewDto> queryList(@RequestBody ModelWorkshopCourseQueryDto queryDto);
}
