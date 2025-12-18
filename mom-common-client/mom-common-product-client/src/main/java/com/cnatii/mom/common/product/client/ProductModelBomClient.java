package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductModelBomClientFallback;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelBom", contextId = "ProductModelBomClient", fallback = ProductModelBomClientFallback.class)
public interface ProductModelBomClient {


    /**
     * ModelId+"-"+PartCode()+"-"+ColourArticleNo
     * 按照条件查询款式BOM集合
     *
     * @param queryDto 查询dto
     * @return 款式BOM集合
     *   hashMap.put("modelId", mb.getModelId());
     *                             hashMap.put("partCode", mb.getPartCode());
     *                             hashMap.put("materialName", mb.getMaterialName());
     *                             hashMap.put("materialCode", mb.getMaterialCode());
     *                             hashMap.put("itemColour", modelBomItem.getItemColour());
     *                             hashMap.put("colourDetails", modelBomItem.getColourDetails());
     *                             hashMap.put("width", mb.getWidth());
     *                             hashMap.put("weight", mb.getWeight());
     */
    @PostMapping("/queryModelBomInstructMap")
    HashMap<String, HashMap<String, String>> queryModelBomInstructMap(@RequestBody ModelBomQueryDto queryDto);


    /**
     * 查询列表
     *
     * @param modelBomQueryDto bom查询dto
     * @return {@link List }<{@link ModelBomViewDto }>
     */
    @PostMapping("/queryList")
    List<ModelBomViewDto> queryList(@RequestBody ModelBomQueryDto modelBomQueryDto);

    @PostMapping("/updateBatch")
    void updateBatch(@RequestBody List<ModelBomModifyDto> bomList);

}
