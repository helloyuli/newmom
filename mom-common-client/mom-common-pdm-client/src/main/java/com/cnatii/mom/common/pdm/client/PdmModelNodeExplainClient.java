package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelPlushFillingFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * 类名称: PdmModelNodeExplainClient
 * <p>
 * 描述: pdm款式设计说明
 * 创建人: lifuhao
 * 创建人名称: 2024/12/02 10:56:34
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model-node-explain", contextId = "PdmModelNodeExplainClient", fallback = PdmModelPlushFillingFallback.class)
public interface PdmModelNodeExplainClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelNodeExplainQueryDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelNodeExplainViewDto> queryList(@RequestBody ModelNodeExplainQueryDto queryDto);


    /**
     * 批量添加
     *
     * @param addModelNodeExplainDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelNodeExplainAddDto> addModelNodeExplainDtoList);

}
