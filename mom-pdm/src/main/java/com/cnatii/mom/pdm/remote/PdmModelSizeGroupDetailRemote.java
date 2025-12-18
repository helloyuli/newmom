
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupBiz;
import com.cnatii.mom.pdm.biz.ModelSizeGroupDetailBiz;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupDetailMapper;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupDetailService;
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
@RequestMapping("/remote/pdm_model_size_group_detail")
@RequiredArgsConstructor
public class PdmModelSizeGroupDetailRemote {

    private final ModelSizeGroupDetailBiz biz;

    private final ModelSizeGroupDetailService service;

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSizeGroupViewDto }>
     * @author lifuhao
     * @date 2024/12/02 09:27:37
     */
    @PostMapping("/queryList")
    public List<ModelSizeGroupDetailViewDto> queryList(@RequestBody ModelSizeGroupDetailQueryDto queryDto){
        List<ModelSizeGroupDetail> modelSizeGroups = biz.queryList(queryDto);
        if (CollUtil.isEmpty(modelSizeGroups)){
            return null;
        }
        return ModelSizeGroupDetailMapper.INSTANCE.entityList2ViewDtoList(modelSizeGroups);
    }


    /**
     * 批量添加
     *
     * @param addModelSizeGroupDetailDtoList 将模型尺寸组明细添加dto列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList){
        return biz.batchAdd(addModelSizeGroupDetailDtoList);
    }


    /**
     * 批量添加
     *
     * @param idList 尺寸表详情主键
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/02 09:33:07
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList){
        return service.batchDelete(idList);
    }


}
