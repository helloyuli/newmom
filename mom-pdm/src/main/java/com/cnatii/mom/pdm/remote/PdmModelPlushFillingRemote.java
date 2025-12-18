
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.biz.ModelPrintEmbroideryBiz;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
import com.cnatii.mom.pdm.mapper.ModelPrintEmbroideryMapper;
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
@RequestMapping("/remote/pdm_model-plush-filling")
@RequiredArgsConstructor
public class PdmModelPlushFillingRemote {

    private final ModelPlushFillingBiz biz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelPlushFillingViewDto> queryList(@RequestBody ModelPlushFillingQueryDto queryDto){
        List<ModelPlushFilling> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelPlushFillingMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelPlushFillingDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelPlushFillingAddDto> addModelPlushFillingDtoList){
        return biz.batchAdd(addModelPlushFillingDtoList);
    }


}
