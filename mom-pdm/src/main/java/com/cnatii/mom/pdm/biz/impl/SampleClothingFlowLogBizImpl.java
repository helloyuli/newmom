package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingFlowLogAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingFlowLogModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingFlowLogQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingFlowLogViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingFlowLogBiz;
import com.cnatii.mom.pdm.dao.SampleClothingFlowLogDao;
import com.cnatii.mom.pdm.entity.SampleClothingFlowLog;
import com.cnatii.mom.pdm.mapper.SampleClothingFlowLogMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣流向日志 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Service
public class SampleClothingFlowLogBizImpl extends ServiceImpl<SampleClothingFlowLogDao, SampleClothingFlowLog> implements SampleClothingFlowLogBiz {

    private final SampleClothingFlowLogDao dao;

    @Autowired(required = false)
    public SampleClothingFlowLogBizImpl(SampleClothingFlowLogDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣流向日志信息
     *
     * @param addSampleClothingFlowLogDto 新增样衣流向日志信息
     * @return 新增样衣流向日志信息
     */
    @Override
    public Boolean add(SampleClothingFlowLogAddDto addSampleClothingFlowLogDto) {
        SampleClothingFlowLog info = SampleClothingFlowLogMapper.INSTANCE.addDto2Entity(addSampleClothingFlowLogDto);
        if (addSampleClothingFlowLogDto.getIsAutoFillSpecial() != null && addSampleClothingFlowLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingFlowLogDto.getIsAutoFill() != null && addSampleClothingFlowLogDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLogCode(StringUtils.defaultString(info.getLogCode()));
        info.setLocalId(StringUtils.defaultString(info.getLocalId()));
        info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
        info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣流向日志信息
     *
     * @param addSampleClothingFlowLogDtoList 批量新增样衣流向日志信息
     * @return 批量新增样衣流向日志信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingFlowLogAddDto> addSampleClothingFlowLogDtoList) {
        List<SampleClothingFlowLog> infoList = SampleClothingFlowLogMapper.INSTANCE.addDtoList2Entity(addSampleClothingFlowLogDtoList);

        if (addSampleClothingFlowLogDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingFlowLogDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }

        for (SampleClothingFlowLog info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLogCode(StringUtils.defaultString(info.getLogCode()));
            info.setLocalId(StringUtils.defaultString(info.getLocalId()));
            info.setLocalCode(StringUtils.defaultString(info.getLocalCode()));
            info.setSampleNo(StringUtils.defaultString(info.getSampleNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
        }

        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣流向日志信息
     *
     * @param modifySampleClothingFlowLogDto 更新样衣流向日志信息
     * @return 更新样衣流向日志信息
     */
    @Override
    public Boolean update(SampleClothingFlowLogModifyDto modifySampleClothingFlowLogDto) {
        SampleClothingFlowLog info = SampleClothingFlowLogMapper.INSTANCE.modifyDto2Entity(modifySampleClothingFlowLogDto);
        if (modifySampleClothingFlowLogDto.getIsAutoFillSpecial() != null && modifySampleClothingFlowLogDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingFlowLogDto.getIsAutoFill() != null && modifySampleClothingFlowLogDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingFlowLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingFlowLog::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣流向日志信息
     *
     * @param id 样衣流向日志Id
     * @return 删除样衣流向日志信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingFlowLog::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣流向日志 信息
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志 信息
     */
    @Override
    public SampleClothingFlowLog queryByModel(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto) {
        QueryWrapper<SampleClothingFlowLog> queryWrapper = buildQueryWrapper(querySampleClothingFlowLogDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣流向日志ID查询样衣流向日志信息
     *
     * @param id 样衣流向日志ID
     * @return 根据样衣流向日志ID查询样衣流向日志信息
     */
    @Override
    public SampleClothingFlowLog queryById(String id) {
        QueryWrapper<SampleClothingFlowLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingFlowLog::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣流向日志列表（不分页）
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志列表
     */
    @Override
    public List<SampleClothingFlowLog> queryList(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto) {

        // 1、查询样衣流向日志列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingFlowLogDto));
    }


    /**
     * 分页查询样衣流向日志列表
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志列表
     */
    @Override
    public PageInfo<SampleClothingFlowLogViewDto> querySampleClothingFlowLogPage(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto) {
        if (querySampleClothingFlowLogDto.getIndex() != null && querySampleClothingFlowLogDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingFlowLogDto.getIndex(), querySampleClothingFlowLogDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣流向日志列表信息
        List<SampleClothingFlowLog> infoList = dao.selectList(buildQueryWrapper(querySampleClothingFlowLogDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingFlowLog> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingFlowLogMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣流向日志条件信息
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 查询样衣流向日志条件
     */
    private QueryWrapper<SampleClothingFlowLog> buildQueryWrapper(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingFlowLogDto);
    }
}
