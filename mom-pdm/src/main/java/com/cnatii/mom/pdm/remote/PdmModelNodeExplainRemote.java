
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelNodeExplainBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.mapper.ModelNodeExplainMapper;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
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
@RequestMapping("/remote/pdm_model-node-explain")
@RequiredArgsConstructor
public class PdmModelNodeExplainRemote {

    private final ModelNodeExplainBiz biz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelNodeExplainQueryDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelNodeExplainViewDto> queryList(@RequestBody ModelNodeExplainQueryDto queryDto){
        List<ModelNodeExplain> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelNodeExplainMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelNodeExplainDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelNodeExplainAddDto> addModelNodeExplainDtoList){
        return biz.batchAdd(addModelNodeExplainDtoList);
    }


}
