package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoAddDto;
import com.cnatii.mom.common.product.dto.query.ModelPackageInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.ModelPackageInfoBiz;
import com.cnatii.mom.product.entity.ModelPackageInfo;
import com.cnatii.mom.product.service.ModelPackageInfoService;
import com.cnatii.mom.product.service.ModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式包装表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Service
@Slf4j
public class ModelPackageInfoServiceImpl implements ModelPackageInfoService {

    @Resource
    private ModelPackageInfoBiz modelPackageInfoBiz;

    @Resource
    private ModelService modelService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copyModelPackageInfo(String sourceModelId, String targetModelId) {
        if (StrUtil.isBlank(sourceModelId) || StrUtil.isBlank(targetModelId)) {
            throw new ServiceException("源和目标款式ID都不能为空");
        }
        if (sourceModelId.equals(targetModelId)) {
            throw new ServiceException("源和目标款式ID不能相同");
        }

        // 1. 验证款式存在
        ModelViewDto sourceModel = modelService.queryById(sourceModelId);
        if (sourceModel == null) {
            throw new ServiceException("源款式不存在");
        }
        ModelViewDto targetModel = modelService.queryById(targetModelId);
        if (targetModel == null) {
            throw new ServiceException("目标款式不存在");
        }

        // 2. 获取源包装信息数据
        List<ModelPackageInfo> sourcePackageInfos = modelPackageInfoBiz.queryList(ModelPackageInfoQueryDto.builder().modelId(sourceModelId).build());
        if (CollUtil.isEmpty(sourcePackageInfos)) {
            log.info("源款式 [{}] 下没有包装信息数据，无需复制。", sourceModel.getModelCode());
            return;
        }

        // 3. 检查目标款式是否已有包装信息数据，如有则先删除
        List<ModelPackageInfo> existingTargetPackageInfos = modelPackageInfoBiz.queryList(ModelPackageInfoQueryDto.builder().modelId(targetModelId).build());
        if (CollUtil.isNotEmpty(existingTargetPackageInfos)) {
            List<String> targetPackageInfoIds = existingTargetPackageInfos.stream().map(ModelPackageInfo::getId).toList();
            modelPackageInfoBiz.removeBatchByIds(targetPackageInfoIds);
        }

        List<ModelPackageInfoAddDto> newPackageInfos = new ArrayList<>();

        // 4. 准备批量新增的数据
        for (ModelPackageInfo sourcePackageInfo : sourcePackageInfos) {
            ModelPackageInfoAddDto newPackageInfo = new ModelPackageInfoAddDto();
            BeanUtil.copyProperties(sourcePackageInfo, newPackageInfo, "id", "modelId");
            newPackageInfo.setModelId(targetModelId);
            newPackageInfos.add(newPackageInfo);
        }

        // 5. 批量插入
        if (CollUtil.isNotEmpty(newPackageInfos)) {
            modelPackageInfoBiz.batchAdd(newPackageInfos);
        }
    }
}
