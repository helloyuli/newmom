
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelConfirmAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelConfirmModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelConfirmQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelConfirmViewDto;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.entity.ModelConfirm;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelConfirmMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskService;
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
@RequestMapping("/remote/pdm_model_confirm")
@RequiredArgsConstructor
public class PdmModelConfirmRemote {

    private final ModelConfirmBiz modelConfirmBiz;
    private final ModelSamplingTaskService samplingTaskService;



    /**
     * 根据条件查询款式确认列表
     *
     */
    @PostMapping("/queryList")
    List<ModelConfirmViewDto> queryList(@RequestBody ModelConfirmQueryDto queryDto){

        List<ModelConfirm> modelConfirms = modelConfirmBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelConfirms)){
            return null;
        }
        return ModelConfirmMapper.INSTANCE.entityList2ViewDtoList(modelConfirms);
    }

    @PostMapping("/save")
    boolean save(@RequestBody ModelConfirmAddDto addDto){
        Boolean aBoolean = modelConfirmBiz.add(addDto);
        if (aBoolean){
            //新增样衣任务,根据款id
            samplingTaskService.saveByModelId(addDto.getModelId(),Boolean.FALSE,null);
        }
        return aBoolean;
    }


}
