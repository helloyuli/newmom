package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelSizeGroupClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 款式细码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_size_group", contextId = "PdmModelSizeGroupClient", fallback = PdmModelSizeGroupClientFallback.class)
public interface PdmModelSizeGroupClient {

    @PostMapping("/queryDetailByModelIdAndSize")
    RestResult<Object> queryDetailByModelIdAndSize(@RequestBody String param);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSizeGroupViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:27:54
     */
    @PostMapping("/queryList")
    List<ModelSizeGroupViewDto> queryList(@RequestBody ModelSizeGroupQueryDto queryDto);


    /**
     * 批量添加
     *
     * @param addModelSizeGroupDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:34:44
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<ModelSizeGroupAddDto> addModelSizeGroupDtoList);


    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/05 11:10:21
     */
    @PostMapping("/batchDelete")
    Boolean batchDelete(@RequestBody List<String> idList);

}
