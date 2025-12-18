
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingDetailMapper;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  款式详情充绒明细表
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/pdm_model_plush_filling_detail")
@RequiredArgsConstructor
public class PdmModelPlushFillingDetailRemote {

    private final ModelPlushFillingDetailBiz biz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelPrintEmbroideryViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:58:04
     */
    @PostMapping("/queryList")
    public List<ModelPlushFillingDetailViewDto> queryList(@RequestBody ModelPlushFillingDetailQueryDto queryDto){
        List<ModelPlushFillingDetail> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelPlushFillingDetailMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelPlushFillingDetailDtoList 款式详情充绒明细表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList){
        return biz.batchAdd(addModelPlushFillingDetailDtoList);
    }


}
