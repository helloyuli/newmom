
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.mapper.ModelDetailSizeMapper;
import com.cnatii.mom.pdm.service.ModelDetailSizeService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/pdm_model_detail_size")
@RequiredArgsConstructor
public class PdmModelDetailSizeRemote {

    private final ModelDetailSizeBiz biz;
    private final ModelDetailSizeService service;
    private final ModelSamplingTaskBiz taskBiz;

    @PostMapping("/queryOrderCount")
    public Integer queryOrderCount(@RequestBody ModelDetailSizeQueryDto queryDto) {

        //查询款式pdm下单统计
        List<ModelDetailSize> detailSizes = biz.queryList(queryDto);
        if (CollUtil.isEmpty(detailSizes)) {
            return 0;
        }
        return detailSizes.stream().filter(f -> f.getQuantity() != null).mapToInt(ModelDetailSize::getQuantity).sum();
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDetailSizeViewDto }>
     * @author lifuhao
     * @date 2024/11/29 17:50:16
     */
    @PostMapping("/queryList")
    public List<ModelDetailSizeViewDto> queryList(@RequestBody ModelDetailSizeQueryDto queryDto) {

        List<ModelDetailSize> detailSizes = biz.queryList(queryDto);
        if (CollUtil.isEmpty(detailSizes)) {
            return null;
        }
        return ModelDetailSizeMapper.INSTANCE.entityList2ViewDtoList(detailSizes);
    }

    /**
     * 批量添加
     *
     * @param addModelDetailSizeDtoList 将模型详细信息大小添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/11/29 17:50:14
     */
    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<ModelDetailSizeAddDto> addModelDetailSizeDtoList) {

        //同步过来的数据可能会出现重复数据
        Map<String, ModelDetailSizeAddDto> detailSizeAddDtoMap = addModelDetailSizeDtoList.stream()
                .peek(p -> {
                    p.setSampleingTaskId(StringUtils.defaultString(p.getSampleingTaskId()));
                    p.setArticleNo(StringUtils.defaultString(p.getArticleNo()));
                    p.setMeasure(StringUtils.defaultString(p.getMeasure()));
                    p.setMeasureType(StringUtils.defaultString(p.getMeasureType()));
                })
                .collect(Collectors.toMap(g -> g.getSampleingTaskId() + g.getArticleNo() + g.getMeasure() + g.getMeasureType(), Function.identity(), (k1, k2) -> k2));
        List<ModelDetailSizeAddDto> sizeAddDtos = detailSizeAddDtoMap.values().stream().toList();

        return biz.batchAdd(sizeAddDtos);
    }


    /**
     * 按id更新批次
     *
     * @param addModelDetailSizeDtoList 将模型详细信息大小添加到列表中
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/24 16:18:22
     */
    @PostMapping("/updateBatchById")
    public Boolean updateBatchById(@RequestBody List<ModelDetailSizeViewDto> addModelDetailSizeDtoList) {
        List<ModelDetailSize> modelDetailSizes = ModelDetailSizeMapper.INSTANCE.viewDtoList2Entity(addModelDetailSizeDtoList);
        return biz.updateBatchById(modelDetailSizes);
    }

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/05 14:56:51
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> idList) {
        return biz.batchDelete(idList);
    }

    /**
     * 删除
     *
     * @param modelId 款式id
     * @return {@link Boolean }
     * @author zhuangwj
     * @date 2025/07/25
     */
    @PostMapping("/deleteByModelId")
    public Boolean deleteByModelId(@RequestBody String modelId) {
        //查询任务(只更新第一次数据)
        ModelSamplingTask modelSamplingTask = taskBiz.queryByModel(ModelSamplingTaskQueryDto.builder()
                .frequency(1)
                .modelId(modelId)
                .build());
        if (modelSamplingTask == null){
            return false;
        }

        //需要删除对应第一次同步的任务，按照款的话，如果又复版或者自己新增订单，会一起删除
        QueryWrapper<ModelDetailSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDetailSize::getSampleingTaskId, modelSamplingTask.getId());
        queryWrapper.lambda().eq(ModelDetailSize::getModelId, modelId);

        return biz.remove(queryWrapper);
    }


    /**
     * 导入更新详细信息大小
     *
     * @param modelDetailSizeModifyDto 模型细节尺寸修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/24 19:40:40
     */
    @PostMapping("/importUpdateDetailSize")
    public Boolean importUpdateDetailSize(@RequestBody ModelDetailSizeModifyDto modelDetailSizeModifyDto) {
        return service.importUpdateDetailSize(modelDetailSizeModifyDto);
    }


}
