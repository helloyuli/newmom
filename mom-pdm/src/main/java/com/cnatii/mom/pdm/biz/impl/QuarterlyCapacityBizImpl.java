package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.QuarterlyCapacityViewDto;
import com.cnatii.mom.pdm.biz.QuarterlyCapacityBiz;
import com.cnatii.mom.pdm.dao.QuarterlyCapacityDao;
import com.cnatii.mom.pdm.entity.QuarterlyCapacity;
import com.cnatii.mom.pdm.mapper.QuarterlyCapacityMapper;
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
 * 开发季度产能表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
@Service
public class QuarterlyCapacityBizImpl extends ServiceImpl<QuarterlyCapacityDao, QuarterlyCapacity> implements QuarterlyCapacityBiz {

    private final QuarterlyCapacityDao dao;

    @Autowired(required = false)
    public QuarterlyCapacityBizImpl(QuarterlyCapacityDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发季度产能表信息
     *
     * @param addQuarterlyCapacityDto 新增开发季度产能表信息
     * @return 新增开发季度产能表信息
     */
    @Override
    public Boolean add(QuarterlyCapacityAddDto addQuarterlyCapacityDto) {
        QuarterlyCapacity info = QuarterlyCapacityMapper.INSTANCE.addDto2Entity(addQuarterlyCapacityDto);
        if (addQuarterlyCapacityDto.getIsAutoFillSpecial() != null && addQuarterlyCapacityDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStyleCategoryCode(StringUtils.defaultString(info.getStyleCategoryCode()));
        info.setStyleCategoryName(StringUtils.defaultString(info.getStyleCategoryName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发季度产能表信息
     *
     * @param addQuarterlyCapacityDtoList 批量新增开发季度产能表信息
     * @return 批量新增开发季度产能表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<QuarterlyCapacityAddDto> addQuarterlyCapacityDtoList) {
        List<QuarterlyCapacity> infoList = QuarterlyCapacityMapper.INSTANCE.addDtoList2Entity(addQuarterlyCapacityDtoList);
        if (addQuarterlyCapacityDtoList.get(0).getIsAutoFillSpecial() != null && addQuarterlyCapacityDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (QuarterlyCapacity info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStyleCategoryCode(StringUtils.defaultString(info.getStyleCategoryCode()));
            info.setStyleCategoryName(StringUtils.defaultString(info.getStyleCategoryName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发季度产能表信息
     *
     * @param modifyQuarterlyCapacityDto 更新开发季度产能表信息
     * @return 更新开发季度产能表信息
     */
    @Override
    public Boolean update(QuarterlyCapacityModifyDto modifyQuarterlyCapacityDto) {
        QuarterlyCapacity info = QuarterlyCapacityMapper.INSTANCE.modifyDto2Entity(modifyQuarterlyCapacityDto);
        if (modifyQuarterlyCapacityDto.getIsAutoFillSpecial() != null && modifyQuarterlyCapacityDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<QuarterlyCapacity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(QuarterlyCapacity::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发季度产能表信息
     *
     * @param id 开发季度产能表Id
     * @return 删除开发季度产能表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<QuarterlyCapacity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QuarterlyCapacity::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发季度产能表 信息
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表 信息
     */
    @Override
    public QuarterlyCapacity queryByModel(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto) {
        QueryWrapper<QuarterlyCapacity> queryWrapper = buildQueryWrapper(queryQuarterlyCapacityDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发季度产能表ID查询开发季度产能表信息
     *
     * @param id 开发季度产能表ID
     * @return 根据开发季度产能表ID查询开发季度产能表信息
     */
    @Override
    public QuarterlyCapacity queryById(String id) {
        QueryWrapper<QuarterlyCapacity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(QuarterlyCapacity::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发季度产能表列表（不分页）
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表列表
     */
    @Override
    public List<QuarterlyCapacity> queryList(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto) {

        // 1、查询开发季度产能表列表信息
        return dao.selectList(buildQueryWrapper(queryQuarterlyCapacityDto));
    }


    /**
     * 分页查询开发季度产能表列表
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表列表
     */
    @Override
    public PageInfo<QuarterlyCapacityViewDto> queryQuarterlyCapacityPage(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto) {
        if (queryQuarterlyCapacityDto.getIndex() != null && queryQuarterlyCapacityDto.getSize() != null) {
            PageHelper.startPage(queryQuarterlyCapacityDto.getIndex(), queryQuarterlyCapacityDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发季度产能表列表信息
        List<QuarterlyCapacity> infoList = dao.selectList(buildQueryWrapper(queryQuarterlyCapacityDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<QuarterlyCapacity> srcPageInfo = new PageInfo<>(infoList);

        return QuarterlyCapacityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发季度产能表条件信息
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 查询开发季度产能表条件
     */
    private QueryWrapper<QuarterlyCapacity> buildQueryWrapper(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryQuarterlyCapacityDto);
    }
}
