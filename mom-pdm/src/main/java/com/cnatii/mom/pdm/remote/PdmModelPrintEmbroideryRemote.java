
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.biz.ModelSizeGroupBiz;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.mapper.ModelPrintEmbroideryMapper;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/pdm_model_print_embroidery")
@RequiredArgsConstructor
public class PdmModelPrintEmbroideryRemote {

    private final ModelPrintEmbroideryBiz biz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelPrintEmbroideryViewDto> queryList(@RequestBody ModelPrintEmbroideryQueryDto queryDto){
        List<ModelPrintEmbroidery> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelPrintEmbroideryMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelPrintEmbroideryDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList){

        //先校验一遍款式的印绣花是否存在，如果存在则删除(保持最新的)
        List<ModelPrintEmbroidery> modelPrintEmbroideries = biz.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(addModelPrintEmbroideryDtoList.get(0).getModelId()).build());
        if (CollUtil.isNotEmpty(modelPrintEmbroideries)){
            biz.removeBatchByIds(modelPrintEmbroideries.stream().map(ModelPrintEmbroidery::getId).toList());
        }

        return biz.batchAdd(addModelPrintEmbroideryDtoList);
    }


}
