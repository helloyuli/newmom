package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelPartClientFallback;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式基础信息-(裁片)部位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_model_part", contextId = "ProductModelPartClient", fallback = ProductModelPartClientFallback.class)
public interface ProductModelPartClient {


    /**
     * 查询所有款式(裁片)部位信息
     *
     * @return
     */
    @GetMapping(value = "/queryALL")
    List<ModelPartViewDto> queryALL();

    /**
     * 按照条件查询款式裁片数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<ModelPartViewDto> queryList(@RequestBody ModelPartQueryDto queryDto);

    /**
     *  查询打印状态的裁片数据
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPartViewDto }>
     */
    @PostMapping(value = "/queryPrintStatusPart")
    List<String> queryPrintStatusPart(@RequestBody ModelPartQueryDto queryDto);


}
