package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleStatusAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleStatusModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleStatusBiz;
import com.cnatii.mom.product.dao.ModelAnalysisArticleStatusDao;
import com.cnatii.mom.product.entity.ModelAnalysisArticleStatus;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleStatusMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工价创建货号状态表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Service
public class ModelAnalysisArticleStatusBizImpl extends ServiceImpl<ModelAnalysisArticleStatusDao, ModelAnalysisArticleStatus> implements ModelAnalysisArticleStatusBiz {

    private final ModelAnalysisArticleStatusDao dao;

    @Autowired(required = false)
    public ModelAnalysisArticleStatusBizImpl(ModelAnalysisArticleStatusDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工价创建货号状态表信息
     *
     * @param addModelAnalysisArticleStatusDto 新增工价创建货号状态表信息
     * @return 新增工价创建货号状态表信息
     */
    @Override
    public Boolean add(ModelAnalysisArticleStatusAddDto addModelAnalysisArticleStatusDto) {
        ModelAnalysisArticleStatus info = ModelAnalysisArticleStatusMapper.INSTANCE.addDto2Entity(addModelAnalysisArticleStatusDto);
        if (addModelAnalysisArticleStatusDto.getIsAutoFillSpecial() != null && addModelAnalysisArticleStatusDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelAnalysisArticleStatusDto.getIsAutoFill() != null && addModelAnalysisArticleStatusDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工价创建货号状态表信息
     *
     * @param addModelAnalysisArticleStatusDtoList 批量新增工价创建货号状态表信息
     * @return 批量新增工价创建货号状态表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisArticleStatusAddDto> addModelAnalysisArticleStatusDtoList) {
        List<ModelAnalysisArticleStatus> infoList = ModelAnalysisArticleStatusMapper.INSTANCE.addDtoList2Entity(addModelAnalysisArticleStatusDtoList);
        if (addModelAnalysisArticleStatusDtoList.get(0).getIsAutoFill() != null && addModelAnalysisArticleStatusDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelAnalysisArticleStatusDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisArticleStatusDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelAnalysisArticleStatus info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setAnalysisId(StringUtils.defaultString(info.getAnalysisId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setAuditProcessConfigId(StringUtils.defaultString(info.getAuditProcessConfigId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工价创建货号状态表信息
     *
     * @param modifyModelAnalysisArticleStatusDto 更新工价创建货号状态表信息
     * @return 更新工价创建货号状态表信息
     */
    @Override
    public Boolean update(ModelAnalysisArticleStatusModifyDto modifyModelAnalysisArticleStatusDto) {
        ModelAnalysisArticleStatus info = ModelAnalysisArticleStatusMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisArticleStatusDto);
        if (modifyModelAnalysisArticleStatusDto.getIsAutoFillSpecial() != null && modifyModelAnalysisArticleStatusDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelAnalysisArticleStatusDto.getIsAutoFill() != null && modifyModelAnalysisArticleStatusDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisArticleStatus> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisArticleStatus::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工价创建货号状态表信息
     *
     * @param id 工价创建货号状态表Id
     * @return 删除工价创建货号状态表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisArticleStatus> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleStatus::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工价创建货号状态表 信息
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表 信息
     */
    @Override
    public ModelAnalysisArticleStatus queryByModel(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto) {
        QueryWrapper<ModelAnalysisArticleStatus> queryWrapper = buildQueryWrapper(queryModelAnalysisArticleStatusDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工价创建货号状态表ID查询工价创建货号状态表信息
     *
     * @param id 工价创建货号状态表ID
     * @return 根据工价创建货号状态表ID查询工价创建货号状态表信息
     */
    @Override
    public ModelAnalysisArticleStatus queryById(String id) {
        QueryWrapper<ModelAnalysisArticleStatus> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisArticleStatus::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工价创建货号状态表列表（不分页）
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表列表
     */
    @Override
    public List<ModelAnalysisArticleStatus> queryList(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto) {

        // 1、查询工价创建货号状态表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisArticleStatusDto));
    }


    /**
     * 分页查询工价创建货号状态表列表
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 工价创建货号状态表列表
     */
    @Override
    public PageInfo<ModelAnalysisArticleStatusViewDto> queryModelAnalysisArticleStatusPage(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto) {
        if (queryModelAnalysisArticleStatusDto.getIndex() != null && queryModelAnalysisArticleStatusDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisArticleStatusDto.getIndex(), queryModelAnalysisArticleStatusDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工价创建货号状态表列表信息
        List<ModelAnalysisArticleStatus> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisArticleStatusDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisArticleStatus> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisArticleStatusMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询各个货号工价的列表
     *
     * @param queryDto 查询模型分析文章状态dto
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    @Override
    public List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(ModelAnalysisArticleStatusQueryDto queryDto) {
        QueryWrapper<ModelAnalysisArticleStatus> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("a.del_flag", 0);
        if (CollUtil.isNotEmpty(queryDto.getArticleNoList())) {
            queryWrapper.in("a.article_no", queryDto.getArticleNoList());
        }
        if (queryDto.getDisableFlag() != null) {
            queryWrapper.eq("c.disable_flag", queryDto.getDisableFlag());
        }
        if (queryDto.getStage() != null) {
            queryWrapper.eq("b.stage", queryDto.getStage());
        }
        if (queryDto.getStatus() != null) {
            queryWrapper.eq("a.status", queryDto.getStatus());
        }
        return dao.queryArticleWagesList(queryWrapper);
    }


    /**
     * 组装查询工价创建货号状态表条件信息
     *
     * @param queryModelAnalysisArticleStatusDto 查询工价创建货号状态表dto
     * @return 查询工价创建货号状态表条件
     */
    private QueryWrapper<ModelAnalysisArticleStatus> buildQueryWrapper(ModelAnalysisArticleStatusQueryDto queryModelAnalysisArticleStatusDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisArticleStatusDto);
    }
}
