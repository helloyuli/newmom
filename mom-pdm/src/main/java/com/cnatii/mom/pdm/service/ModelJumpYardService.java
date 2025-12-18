package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.cnatii.mom.pdm.vo.input.ModelJumpYardSettingPostVo;
import com.cnatii.mom.pdm.vo.output.ModelJumpYardSettingGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 跳码配置主表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
public interface ModelJumpYardService {

    void syncJumpYardSetting(ModelViewDto modelViewDto);
    void syncDelModelJumpYardSetting(String modelId, String modelSizeGroupId);
    void syncAddModelJumpYardSetting(ModelSizeGroup groupDetail, List<ModelSizeGroupDetail> sizeGroupDetailData);


    /**
     * 款式跳码配置查询
     */
    ModelJumpYardSettingGetVo settingQuery(String modelId);
    /**
     * 款式跳码配置保存
     */
    Boolean settingSave(@Valid ModelJumpYardSettingPostVo settingPostVo);
    /**
     * 根据跳码规则计算款式尺码
     */
    ObjectNode calculateModelSizeRow(String param);

    void calculateModelSize(String modelId, ObjectNode objectNode);
}
