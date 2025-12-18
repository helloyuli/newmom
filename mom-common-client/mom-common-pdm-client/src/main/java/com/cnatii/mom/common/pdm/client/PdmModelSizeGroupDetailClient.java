package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelSizeGroupDetailClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式尺寸详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_size_group_detail", contextId = "PdmModelSizeGroupDetailClient", fallback = PdmModelSizeGroupDetailClientFallback.class)
public interface PdmModelSizeGroupDetailClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSizeGroupViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:27:37
     */
    @PostMapping("/queryList")
    public List<ModelSizeGroupDetailViewDto> queryList(@RequestBody ModelSizeGroupDetailQueryDto queryDto);

    /**
     * 批量添加
     *
     * @param addModelSizeGroupDetailDtoList 将模型尺寸组明细添加dto列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList);


    /**
     * 批量添加
     *
     * @param idList 尺寸表详情主键
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList);

}
