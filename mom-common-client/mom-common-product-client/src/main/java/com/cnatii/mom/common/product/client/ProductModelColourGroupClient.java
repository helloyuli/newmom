package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelColourGroupClientFallback;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupCopyDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 款式基础信息-关联色域 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelColourGroup", contextId = "ProductModelColourGroupClient", fallback = ProductModelColourGroupClientFallback.class)
public interface ProductModelColourGroupClient {

    /**
     * 按照条件查询款式色域集合
     *
     * @param queryDto 查询dto
     * @return 款式色域集合
     */
    @PostMapping("/queryList")
    List<ModelColourGroupViewDto> queryList(@RequestBody ModelColourGroupQueryDto queryDto);

    /**
     * 按照条件查询款式色域
     *
     * @param queryDto 查询dto
     * @return 款式色域集合
     */
    @PostMapping("/queryModel")
    ModelColourGroupViewDto queryModel(@RequestBody ModelColourGroupQueryDto queryDto);

    /**
     * 更新
     *
     * @param queryDtoList 查询dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 17:06:25
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ModelColourGroupModifyDto> queryDtoList);

    /**
     * 按条件查询货号的主身布种
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryArticleNoIndexPartCode")
    Map<String, String> queryArticleNoIndexPartCode(@RequestBody ModelColourGroupQueryDto queryDto);

    /**
     * 批量复制款式色域
     *
     * @param build
     * @return
     */
    @PostMapping("/copyModelColourGroup")
    boolean copyModelColourGroup(ModelColourGroupCopyDto build);
}
