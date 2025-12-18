package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.enums.product.AnalysisApprovedFlag;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.dao.ModelAnalysisProcessDao;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Service
public class ModelAnalysisProcessBizImpl extends ServiceImpl<ModelAnalysisProcessDao, ModelAnalysisProcess> implements ModelAnalysisProcessBiz {

    private final ModelAnalysisProcessDao dao;

    @Autowired(required = false)
    public ModelAnalysisProcessBizImpl(ModelAnalysisProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序法分析工序表信息
     *
     * @param addModelAnalysisProcessDto 新增款式工序法分析工序表信息
     * @return 新增款式工序法分析工序表信息
     */
    @Override
    public Boolean add(ModelAnalysisProcessAddDto addModelAnalysisProcessDto) {
        ModelAnalysisProcess info = ModelAnalysisProcessMapper.INSTANCE.addDto2Entity(addModelAnalysisProcessDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));
        info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
        info.setKnittingName(StringUtils.defaultString(info.getKnittingName()));
        info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
        info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
        info.setStyleType(StringUtils.defaultString(info.getStyleType()));
        info.setComponent(StringUtils.defaultString(info.getComponent()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setMachineType(StringUtils.defaultString(info.getMachineType()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setProcessDescribe(StringUtils.defaultString(info.getProcessDescribe()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式工序法分析工序表信息
     *
     * @param addModelAnalysisProcessDtoList 批量新增款式工序法分析工序表信息
     * @return 批量新增款式工序法分析工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisProcessAddDto> addModelAnalysisProcessDtoList) {
        List<ModelAnalysisProcess> infoList = ModelAnalysisProcessMapper.INSTANCE.addDtoList2Entity(addModelAnalysisProcessDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelAnalysisProcess info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));
            info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
            info.setKnittingName(StringUtils.defaultString(info.getKnittingName()));
            info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
            info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
            info.setStyleType(StringUtils.defaultString(info.getStyleType()));
            info.setComponent(StringUtils.defaultString(info.getComponent()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setMachineType(StringUtils.defaultString(info.getMachineType()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setProcessDescribe(StringUtils.defaultString(info.getProcessDescribe()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式工序法分析工序表信息
     *
     * @param modifyModelAnalysisProcessDto 更新款式工序法分析工序表信息
     * @return 更新款式工序法分析工序表信息
     */
    @Override
    public Boolean update(ModelAnalysisProcessModifyDto modifyModelAnalysisProcessDto) {
        ModelAnalysisProcess info = ModelAnalysisProcessMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisProcessDto);

        UpdateWrapper<ModelAnalysisProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序法分析工序表信息
     *
     * @param id 款式工序法分析工序表Id
     * @return 删除款式工序法分析工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序法分析工序表 信息
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表 信息
     */
    @Override
    public ModelAnalysisProcess queryByModel(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = buildQueryWrapper(queryModelAnalysisProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序法分析工序表ID查询款式工序法分析工序表信息
     *
     * @param id 款式工序法分析工序表ID
     * @return 根据款式工序法分析工序表ID查询款式工序法分析工序表信息
     */
    @Override
    public ModelAnalysisProcess queryById(String id) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序法分析工序表列表（不分页）
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表列表
     */
    @Override
    public List<ModelAnalysisProcess> queryList(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto) {

        // 1、查询款式工序法分析工序表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisProcessDto));
    }


    /**
     * 分页查询款式工序法分析工序表列表
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 款式工序法分析工序表列表
     */
    @Override
    public PageInfo<ModelAnalysisProcessViewDto> queryModelAnalysisProcessPage(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto) {
        if (queryModelAnalysisProcessDto.getIndex() != null && queryModelAnalysisProcessDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisProcessDto.getIndex(), queryModelAnalysisProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序法分析工序表列表信息
        List<ModelAnalysisProcess> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisProcess> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public List<ModelAnalysisProcess> dispatchList(String modelId, List<String> processLibIdList) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = new QueryWrapper<>();
        if (StringUtils.isNotEmpty(modelId)) {
            queryWrapper.eq("model_id", modelId);
        }
        if (CollectionUtil.isNotEmpty(processLibIdList)) {
            queryWrapper.in("process_id", processLibIdList);
        }
        queryWrapper.groupBy("model_id", "process_id");
        queryWrapper.select("model_id", "process_id");
        return dao.selectList(queryWrapper);
    }

    /**
     * 查询工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    @Override
    public List<ModelAnalysisProcessViewDto> querySimpleList(ModelAnalysisProcessSimpleQueryDto queryDto) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (queryDto.getStage() != null) {
            queryWrapper.eq("b.stage", queryDto.getStage());
        }
        if (CollUtil.isNotEmpty(queryDto.getModelIdList())) {
            queryWrapper.in("a.model_id", queryDto.getModelIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryDto.getModelId());
        }
        if (CollUtil.isNotEmpty(queryDto.getArticleNoList())) {
            queryWrapper.in("a.article_no", queryDto.getArticleNoList());
        }
        if (StringUtils.isNotBlank(queryDto.getArticleNo())) {
            queryWrapper.eq("a.article_no", queryDto.getArticleNo());
        }
        if (StringUtils.isNotBlank(queryDto.getProcessCode())) {
            queryWrapper.eq("a.process_code", queryDto.getProcessCode());
        }
        if (queryDto.getDisableFlag() != null) {
            queryWrapper.eq("a.disable_flag", queryDto.getDisableFlag());
        }
        if (CollUtil.isNotEmpty(queryDto.getWorkshopNameList())) {
            queryWrapper.in("a.workshop_name", queryDto.getWorkshopNameList());
        }
        if (CollUtil.isNotEmpty(queryDto.getWorkShopIdList())) {
            queryWrapper.in("a.workshop", queryDto.getWorkShopIdList());
        }
        if (CollUtil.isNotEmpty(queryDto.getAnalysisIdList())) {
            queryWrapper.in("a.analysis_id", queryDto.getAnalysisIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getAnalysisId())) {
            queryWrapper.eq("a.analysis_id", queryDto.getAnalysisId());
        }
        return dao.querySimpleList(queryWrapper);
    }

    /**
     * 组装查询款式工序法分析工序表条件信息
     *
     * @param queryModelAnalysisProcessDto 查询款式工序法分析工序表dto
     * @return 查询款式工序法分析工序表条件
     */
    private QueryWrapper<ModelAnalysisProcess> buildQueryWrapper(ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto) {
        QueryWrapper<ModelAnalysisProcess> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisProcessDto);

        if (Boolean.TRUE.equals(queryModelAnalysisProcessDto.getUpdateFlag())) {
            queryWrapper.ne("process_status", AnalysisStatus.APPROVED.getCode());
        }

        if (queryModelAnalysisProcessDto.getIsNullWorkshopNo() != null && queryModelAnalysisProcessDto.getIsNullWorkshopNo()) {
            queryWrapper.isNull("workshop_no");
        }

        if (queryModelAnalysisProcessDto.getApprovedFlag() != null) {
            if (AnalysisApprovedFlag.APPROVED.getCode().equals(queryModelAnalysisProcessDto.getApprovedFlag())) {
                queryWrapper.eq("process_status", AnalysisStatus.WAIT_EXAMINE.getCode());
            }
            if (AnalysisApprovedFlag.RESOLVE_APPROVED.getCode().equals(queryModelAnalysisProcessDto.getApprovedFlag())) {
                queryWrapper.eq("process_status", AnalysisStatus.APPROVED.getCode());
            }
        }

        return queryWrapper;
    }
}
