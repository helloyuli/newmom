package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingQualityBiz;
import com.cnatii.mom.pdm.entity.SampleClothingQuality;
import com.cnatii.mom.pdm.service.SampleClothingQualityService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * <p>
 * 样衣品质分析 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
public class SampleClothingQualityServiceImpl implements SampleClothingQualityService {

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private SampleClothingQualityBiz biz;

    @Resource
    private DataDictionaryDetailClient dictDetailClient;


    /**
     * 新增样衣品质分析
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(SampleClothingQualityAddDto addDto) {
        ModelViewDto modelViewDto = productModelClient.queryById(addDto.getModelId());
        if (modelViewDto != null) {
            addDto.setModelCode(modelViewDto.getModelCode());
            addDto.setBrandId(modelViewDto.getBrandId());
            addDto.setBrandName(modelViewDto.getBrandName());
            addDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
            addDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            addDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
            addDto.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
            addDto.setStageCode(modelViewDto.getStageDictionaryDetailCode());
            addDto.setStageName(modelViewDto.getStageDictionaryDetailName());
        }
        if (StrUtil.isNotBlank(addDto.getQualityReasonCode())) {
            DataDictionaryDetailViewDto dictView = dictDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.QUALITY_REASON.getCode())
                    .dictCode(addDto.getQualityReasonCode()).build());
            if (dictView != null) {
                addDto.setQualityReasonName(dictView.getDictName());
            }
        }
        return biz.add(addDto);
    }

    /**
     * 更新样衣品质分析
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(SampleClothingQualityModifyDto modifyDto) {
        SampleClothingQuality sampleClothingQuality = biz.queryById(modifyDto.getId());
        if (!Objects.equals(modifyDto.getQualityReasonCode(), sampleClothingQuality.getQualityReasonCode())) {
            modifyDto.setQualityReasonName("");
            if (StrUtil.isNotBlank(modifyDto.getQualityReasonCode())) {
                DataDictionaryDetailViewDto dictView = dictDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.QUALITY_REASON.getCode())
                        .dictCode(modifyDto.getQualityReasonCode()).build());
                if (dictView != null) {
                    modifyDto.setQualityReasonName(dictView.getDictName());
                }
            }
        }
        return biz.update(modifyDto);
    }
}
