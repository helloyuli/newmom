package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductCropPlanClientFallback;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 裁剪计划主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productCropPlan", contextId = "ProductCropPlanClient", fallback = ProductCropPlanClientFallback.class)
public interface ProductCropPlanClient {
    /**
     * 按模型查询
     *
     * @param queryCropPlanDto 查询裁剪计划dto
     * @return {@link ProductCropPlanViewDto }
     */
    @PostMapping(value = "/queryByModel")
    ProductCropPlanViewDto queryByModel(@RequestBody ProductCropPlanQueryDto queryCropPlanDto);

    /**
     * 根据裁剪计划主键获取裁剪单号
     *
     * @param id
     * @return
     */
    @GetMapping(value = "/queryById")
    ProductCropPlanViewDto queryById(@RequestParam("id") String id);

    /**
     * 按照条件查询裁剪计划
     *
     * @param queryDto
     * @return
     */
    @PostMapping(value = "/queryList")
    List<ProductCropPlanViewDto> queryList(@RequestBody ProductCropPlanQueryDto queryDto);

    /**
     * 按id查询总和
     *
     * @param id 身份证件
     * @return {@link ProductCropPlanViewDto }
     */
    @GetMapping(value = "/querySumById")
    ProductCropPlanViewDto querySumById(@RequestParam("id") String id);

    /**
     * {"cropPlanId","CountryNameJoint"}
     * 更具裁剪计划主键查询对应的国家信息
     *
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryCountry")
    HashMap<String, String> queryCountry(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);

    /**
     * 查询对象
     *
     * @param cropPlanQueryDto 查询dto
     * @return {@link HashMap }<{@link String },{@link HashMap }<{@link String },{@link String }>>
     */
    @PostMapping("/queryCountryObj")
    HashMap<String, HashMap<String, String>> queryCountryObj(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);

    /**
     * cropPlanidList   裁剪计划id列表
     *
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryPlanIdByCountry")
    List<String> queryPlanIdByCountry(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);

    /**
     * 查询计划id列表
     *
     * @param cropPlanQueryDto 计划查询dto
     * @return {@link List }<{@link String }>
     */
    @PostMapping("/queryPlanIdList")
    List<String> queryPlanIdList(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);

    /**
     * 查询订单批次
     *
     * @param cropPlanQueryDto
     * @return
     */
    @PostMapping("/queryBatch")
    HashMap<String, String> queryBatch(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);

    /**
     * 查询dto
     *
     * @param cropPlanQueryDto 查询裁剪计划dto
     * @return {@link ProductCropPlanViewDto }
     */
    @PostMapping("/queryOriginalPlan")
    ProductCropPlanViewDto queryOriginalPlan(@RequestBody ProductCropPlanQueryDto cropPlanQueryDto);
}
