package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.cache.manager.IFileLoader;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.pdm.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.product.client.ProductWorkFileClient;
import com.cnatii.mom.pdm.biz.ModelPlushFillingDetailBiz;
import com.cnatii.mom.pdm.biz.WorkFileBiz;
import com.cnatii.mom.pdm.entity.ModelPlushFillingDetail;
import com.cnatii.mom.pdm.entity.WorkFile;
import com.cnatii.mom.pdm.service.ModelPlushFillingDetailService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式详情充绒明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Service
@RequiredArgsConstructor
public class ModelPlushFillingDetailServiceImpl implements ModelPlushFillingDetailService {

    private final ModelPlushFillingDetailBiz biz;
    @Resource
    private final WorkFileBiz workFileBiz;

    @Override
    public Boolean updateModelPlushFillingDetailOrAddImage(ModelPlushFillingDetailModifyDto modifyDto) {
        // 尺码充绒量编辑
        if (StrUtil.isNotBlank(modifyDto.getDataIndex()) && StrUtil.isNotBlank(modifyDto.getModelId())){
            List<ModelPlushFillingDetail>modelPlushFillingDetails = biz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modifyDto.getModelId()).measure(modifyDto.getDataIndex()).build());
            if (CollUtil.isEmpty(modelPlushFillingDetails)){
                return false;
            }
            for (ModelPlushFillingDetail modelPlushFillingDetail : modelPlushFillingDetails) {
                modelPlushFillingDetail.setSizeFillingAmount(modifyDto.getSizeFillingAmount());
            }
            if (CollUtil.isNotEmpty(modelPlushFillingDetails)){
                biz.updateBatchById(modelPlushFillingDetails);
            }
        }
        // 图片编辑
        if (StrUtil.isNotBlank(modifyDto.getSizeName()) && StrUtil.isNotBlank(modifyDto.getModelId()) && StrUtil.isNotBlank(modifyDto.getId())){
            ModelPlushFillingDetail modelPlushFillingDetail = new ModelPlushFillingDetail();
            List<ModelPlushFillingDetail> modelPlushFillingDetails = biz.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(modifyDto.getModelId()).measure(modifyDto.getSizeName()).build());
            if (CollUtil.isNotEmpty(modelPlushFillingDetails)){
                List<ModelPlushFillingDetail> modelPlushFillingDetailList = modelPlushFillingDetails.stream().filter(item -> item.getPlushFillingId().equals(modifyDto.getId())).toList();
                if (CollUtil.isEmpty(modelPlushFillingDetailList)){
                    return false;
                }
                modelPlushFillingDetail = modelPlushFillingDetailList.get(0);
            }

            if (CollUtil.isNotEmpty(modifyDto.getImageList())){
                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(modelPlushFillingDetail.getId()).build());
                if (CollUtil.isNotEmpty(workFiles)){
                    // 修改
                    for (WorkFile workFile : workFiles) {
                        workFile.setUrl(modifyDto.getImageList().get(0));
                    }
                    workFileBiz.updateBatchById(workFiles);
                }else {
                    // 新增
                    WorkFileAddDto addWorkFileDto = new WorkFileAddDto();
                    addWorkFileDto.setLinkId(modelPlushFillingDetail.getId());
                    addWorkFileDto.setUrl(modifyDto.getImageList().get(0));
                    addWorkFileDto.setFileType(FileType.IMAGE.getCode());
                    addWorkFileDto.setFileNode("model_pdm");
                    workFileBiz.add(addWorkFileDto);
                }
            }
        }

        return Boolean.TRUE;
    }
}
