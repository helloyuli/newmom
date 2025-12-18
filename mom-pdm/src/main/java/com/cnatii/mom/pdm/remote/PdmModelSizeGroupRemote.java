
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupBiz;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupService;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupQueryVo;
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
@RequestMapping("/remote/pdm_model_size_group")
@RequiredArgsConstructor
public class PdmModelSizeGroupRemote {

    private final ModelSizeGroupService service;
    private final ModelSizeGroupBiz biz;


    @PostMapping("/queryDetailByModelIdAndSize")
    public RestResult<Object> queryDetailByModelIdAndSize(@RequestBody String param){
        return service.queryDetailByModelIdAndSize(param);
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSizeGroupViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:27:37
     */
    @PostMapping("/queryList")
    public List<ModelSizeGroupViewDto> queryList(@RequestBody ModelSizeGroupQueryDto queryDto){
        List<ModelSizeGroup> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelSizeGroupMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelSizeGroupDtoList 将模型尺寸组数据添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelSizeGroupAddDto> addModelSizeGroupDtoList){
        return biz.batchAdd(addModelSizeGroupDtoList);
    }



    /**
     * 批量添加
     *
     * @param idList 尺寸表主键
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList){
        return service.batchDelete(idList);
    }


}
