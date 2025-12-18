package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmModelDetailSizeClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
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
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_model_detail_size", contextId = "PdmModelDetailSizeClient", fallback = PdmModelDetailSizeClientFallback.class)
public interface PdmModelDetailSizeClient {

    /**
     * 查询数量统计
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryOrderCount")
    Integer queryOrderCount(@RequestBody ModelDetailSizeQueryDto queryDto);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDetailSizeViewDto }>
     * @author lifuhao
     * @date 2024/11/29 17:50:08
     */
    @PostMapping("/queryList")
    public List<ModelDetailSizeViewDto> queryList(@RequestBody ModelDetailSizeQueryDto queryDto);

    /**
     * 批量添加
     *
     * @param addModelDetailSizeDtoList 将模型详细信息大小添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/11/29 17:50:11
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelDetailSizeAddDto> addModelDetailSizeDtoList);


    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/05 14:56:51
     */
    @PostMapping("/batchDelete")
    Boolean batchDelete(@RequestBody List<String> idList);
    /**
     * 删除
     *
     * @param modelId 款式id
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/05 14:56:51
     */
    @PostMapping("/deleteByModelId")
    Boolean deleteByModelId(@RequestBody String modelId);


    /**
     * 按id更新批次
     *
     * @param addModelDetailSizeDtoList 将模型详细信息大小添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/24 16:18:51
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ModelDetailSizeViewDto> addModelDetailSizeDtoList);


    /**
     * 导入更新详细信息大小
     *
     * @param modelDetailSizeModifyDto 模型细节尺寸修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/24 19:40:57
     */
    @PostMapping("/importUpdateDetailSize")
    Boolean importUpdateDetailSize(@RequestBody ModelDetailSizeModifyDto modelDetailSizeModifyDto);

}
