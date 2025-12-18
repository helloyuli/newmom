package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelPlushFillingDetailFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称: PdmModelPrintEmbroideryClient
 * <p>
 * 描述: pdm 充绒明细
 * 创建人: lifuhao
 * 创建人名称: 2024/12/02 10:01:04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_plush_filling_detail", contextId = "PdmModelPlushFillingDetailClient", fallback = PdmModelPlushFillingDetailFallback.class)
public interface PdmModelPlushFillingDetailClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelPlushFillingDetailViewDto> queryList(@RequestBody ModelPlushFillingDetailQueryDto queryDto);


    /**
     * 批量添加
     *
     * @param addModelPlushFillingDetailDtoList 款式详情充绒明细表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList);

}
