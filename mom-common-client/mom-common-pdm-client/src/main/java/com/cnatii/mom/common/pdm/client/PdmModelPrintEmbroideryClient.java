package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelPrintEmbroideryFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称: PdmModelPrintEmbroideryClient
 * <p>
 * 描述: pdm 印绣花
 * 创建人: lifuhao
 * 创建人名称: 2024/12/02 10:01:04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_print_embroidery", contextId = "PdmModelPrintEmbroideryClient", fallback = PdmModelPrintEmbroideryFallback.class)
public interface PdmModelPrintEmbroideryClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelPrintEmbroideryViewDto> queryList(@RequestBody ModelPrintEmbroideryQueryDto queryDto);


    /**
     * 批量添加
     *
     * @param addModelPrintEmbroideryDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList);
}
