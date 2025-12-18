package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskUserMatchingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskUserMatchingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskUserMatchingViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskUserMatchingBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskUserMatchingDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskUserMatching;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskUserMatchingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 打版任务用户匹配表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
@Service
public class ModelSamplingTaskUserMatchingBizImpl extends ServiceImpl<ModelSamplingTaskUserMatchingDao, ModelSamplingTaskUserMatching> implements ModelSamplingTaskUserMatchingBiz {

    private final ModelSamplingTaskUserMatchingDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskUserMatchingBizImpl(ModelSamplingTaskUserMatchingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增打版任务用户匹配表信息
     *
     * @param addModelSamplingTaskUserMatchingDto 新增打版任务用户匹配表信息
     * @return 新增打版任务用户匹配表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskUserMatchingAddDto addModelSamplingTaskUserMatchingDto) {
        ModelSamplingTaskUserMatching info = ModelSamplingTaskUserMatchingMapper.INSTANCE.addDto2Entity(addModelSamplingTaskUserMatchingDto);
        if (addModelSamplingTaskUserMatchingDto.getIsAutoFillSpecial() != null && addModelSamplingTaskUserMatchingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setUserId(StringUtils.defaultString(info.getUserId()));
        info.setUserName(StringUtils.defaultString(info.getUserName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增打版任务用户匹配表信息
     *
     * @param addModelSamplingTaskUserMatchingDtoList 批量新增打版任务用户匹配表信息
     * @return 批量新增打版任务用户匹配表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskUserMatchingAddDto> addModelSamplingTaskUserMatchingDtoList) {
        List<ModelSamplingTaskUserMatching> infoList = ModelSamplingTaskUserMatchingMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskUserMatchingDtoList);
        if (addModelSamplingTaskUserMatchingDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskUserMatchingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelSamplingTaskUserMatching info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setUserId(StringUtils.defaultString(info.getUserId()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新打版任务用户匹配表信息
     *
     * @param modifyModelSamplingTaskUserMatchingDto 更新打版任务用户匹配表信息
     * @return 更新打版任务用户匹配表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskUserMatchingModifyDto modifyModelSamplingTaskUserMatchingDto) {
        ModelSamplingTaskUserMatching info = ModelSamplingTaskUserMatchingMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskUserMatchingDto);
        if (modifyModelSamplingTaskUserMatchingDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskUserMatchingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskUserMatching> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskUserMatching::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除打版任务用户匹配表信息
     *
     * @param id 打版任务用户匹配表Id
     * @return 删除打版任务用户匹配表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskUserMatching> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskUserMatching::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询打版任务用户匹配表 信息
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表 信息
     */
    @Override
    public ModelSamplingTaskUserMatching queryByModel(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto) {
        QueryWrapper<ModelSamplingTaskUserMatching> queryWrapper = buildQueryWrapper(queryModelSamplingTaskUserMatchingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据打版任务用户匹配表ID查询打版任务用户匹配表信息
     *
     * @param id 打版任务用户匹配表ID
     * @return 根据打版任务用户匹配表ID查询打版任务用户匹配表信息
     */
    @Override
    public ModelSamplingTaskUserMatching queryById(String id) {
        QueryWrapper<ModelSamplingTaskUserMatching> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskUserMatching::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询打版任务用户匹配表列表（不分页）
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表列表
     */
    @Override
    public List<ModelSamplingTaskUserMatching> queryList(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto) {

        // 1、查询打版任务用户匹配表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskUserMatchingDto));
    }


    /**
     * 分页查询打版任务用户匹配表列表
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 打版任务用户匹配表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskUserMatchingViewDto> queryModelSamplingTaskUserMatchingPage(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto) {
        if (queryModelSamplingTaskUserMatchingDto.getIndex() != null && queryModelSamplingTaskUserMatchingDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskUserMatchingDto.getIndex(), queryModelSamplingTaskUserMatchingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询打版任务用户匹配表列表信息
        List<ModelSamplingTaskUserMatching> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskUserMatchingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskUserMatching> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskUserMatchingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询打版任务用户匹配表条件信息
     *
     * @param queryModelSamplingTaskUserMatchingDto 查询打版任务用户匹配表dto
     * @return 查询打版任务用户匹配表条件
     */
    private QueryWrapper<ModelSamplingTaskUserMatching> buildQueryWrapper(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskUserMatchingDto);
    }
}
