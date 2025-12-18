package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresViewDto;
import com.cnatii.mom.crop.biz.MatingDeliverMeasuresBiz;
import com.cnatii.mom.crop.dao.MatingDeliverMeasuresDao;
import com.cnatii.mom.crop.entity.MatingDeliverMeasures;
import com.cnatii.mom.crop.mapper.MatingDeliverMeasuresMapper;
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
 * 配套交接尺码配套数表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Service
public class MatingDeliverMeasuresBizImpl extends ServiceImpl<MatingDeliverMeasuresDao, MatingDeliverMeasures> implements MatingDeliverMeasuresBiz {

    private final MatingDeliverMeasuresDao dao;

    @Autowired(required = false)
    public MatingDeliverMeasuresBizImpl(MatingDeliverMeasuresDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套交接尺码配套数表信息
     *
     * @param addMatingDeliverMeasuresDto 新增配套交接尺码配套数表信息
     * @return 新增配套交接尺码配套数表信息
     */
    @Override
    public Boolean add(MatingDeliverMeasuresAddDto addMatingDeliverMeasuresDto) {
        MatingDeliverMeasures info = MatingDeliverMeasuresMapper.INSTANCE.addDto2Entity(addMatingDeliverMeasuresDto);
        if (addMatingDeliverMeasuresDto.getIsAutoFillSpecial() != null && addMatingDeliverMeasuresDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMatingDeliverId(StringUtils.defaultString(info.getMatingDeliverId()));
        info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套交接尺码配套数表信息
     *
     * @param addMatingDeliverMeasuresDtoList 批量新增配套交接尺码配套数表信息
     * @return 批量新增配套交接尺码配套数表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingDeliverMeasuresAddDto> addMatingDeliverMeasuresDtoList) {
        List<MatingDeliverMeasures> infoList = MatingDeliverMeasuresMapper.INSTANCE.addDtoList2Entity(addMatingDeliverMeasuresDtoList);
        if (addMatingDeliverMeasuresDtoList.get(0).getIsAutoFillSpecial() != null && addMatingDeliverMeasuresDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MatingDeliverMeasures info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMatingDeliverId(StringUtils.defaultString(info.getMatingDeliverId()));
            info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套交接尺码配套数表信息
     *
     * @param modifyMatingDeliverMeasuresDto 更新配套交接尺码配套数表信息
     * @return 更新配套交接尺码配套数表信息
     */
    @Override
    public Boolean update(MatingDeliverMeasuresModifyDto modifyMatingDeliverMeasuresDto) {
        MatingDeliverMeasures info = MatingDeliverMeasuresMapper.INSTANCE.modifyDto2Entity(modifyMatingDeliverMeasuresDto);
        if (modifyMatingDeliverMeasuresDto.getIsAutoFillSpecial() != null && modifyMatingDeliverMeasuresDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatingDeliverMeasures> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatingDeliverMeasures::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套交接尺码配套数表信息
     *
     * @param id 配套交接尺码配套数表Id
     * @return 删除配套交接尺码配套数表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingDeliverMeasures> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliverMeasures::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套交接尺码配套数表 信息
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表 信息
     */
    @Override
    public MatingDeliverMeasures queryByModel(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto) {
        QueryWrapper<MatingDeliverMeasures> queryWrapper = buildQueryWrapper(queryMatingDeliverMeasuresDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套交接尺码配套数表ID查询配套交接尺码配套数表信息
     *
     * @param id 配套交接尺码配套数表ID
     * @return 根据配套交接尺码配套数表ID查询配套交接尺码配套数表信息
     */
    @Override
    public MatingDeliverMeasures queryById(String id) {
        QueryWrapper<MatingDeliverMeasures> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliverMeasures::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套交接尺码配套数表列表（不分页）
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表列表
     */
    @Override
    public List<MatingDeliverMeasures> queryList(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto) {

        // 1、查询配套交接尺码配套数表列表信息
        return dao.selectList(buildQueryWrapper(queryMatingDeliverMeasuresDto));
    }


    /**
     * 分页查询配套交接尺码配套数表列表
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表列表
     */
    @Override
    public PageInfo<MatingDeliverMeasuresViewDto> queryMatingDeliverMeasuresPage(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto) {
        if (queryMatingDeliverMeasuresDto.getIndex() != null && queryMatingDeliverMeasuresDto.getSize() != null) {
            PageHelper.startPage(queryMatingDeliverMeasuresDto.getIndex(), queryMatingDeliverMeasuresDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套交接尺码配套数表列表信息
        List<MatingDeliverMeasures> infoList = dao.selectList(buildQueryWrapper(queryMatingDeliverMeasuresDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatingDeliverMeasures> srcPageInfo = new PageInfo<>(infoList);

        return MatingDeliverMeasuresMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询配套交接尺码配套数表条件信息
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 查询配套交接尺码配套数表条件
     */
    private QueryWrapper<MatingDeliverMeasures> buildQueryWrapper(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMatingDeliverMeasuresDto);
    }
}