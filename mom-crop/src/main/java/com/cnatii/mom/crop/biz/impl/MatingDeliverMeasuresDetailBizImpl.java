package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresDetailViewDto;
import com.cnatii.mom.crop.biz.MatingDeliverMeasuresDetailBiz;
import com.cnatii.mom.crop.dao.MatingDeliverMeasuresDetailDao;
import com.cnatii.mom.crop.entity.MatingDeliverMeasuresDetail;
import com.cnatii.mom.crop.mapper.MatingDeliverMeasuresDetailMapper;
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
 * 配套交接尺码配套明细 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-20
 */
@Service
public class MatingDeliverMeasuresDetailBizImpl extends ServiceImpl<MatingDeliverMeasuresDetailDao, MatingDeliverMeasuresDetail> implements MatingDeliverMeasuresDetailBiz {

    private final MatingDeliverMeasuresDetailDao dao;

    @Autowired(required = false)
    public MatingDeliverMeasuresDetailBizImpl(MatingDeliverMeasuresDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套交接尺码配套明细信息
     *
     * @param addMatingDeliverMeasuresDetailDto 新增配套交接尺码配套明细信息
     * @return 新增配套交接尺码配套明细信息
     */
    @Override
    public Boolean add(MatingDeliverMeasuresDetailAddDto addMatingDeliverMeasuresDetailDto) {
        MatingDeliverMeasuresDetail info = MatingDeliverMeasuresDetailMapper.INSTANCE.addDto2Entity(addMatingDeliverMeasuresDetailDto);
        if (addMatingDeliverMeasuresDetailDto.getIsAutoFillSpecial() != null && addMatingDeliverMeasuresDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMatingDeliverId(StringUtils.defaultString(info.getMatingDeliverId()));
        info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
        info.setMatingDeliverMeasuresId(StringUtils.defaultString(info.getMatingDeliverMeasuresId()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setMeasuresSort(StringUtils.defaultString(info.getMeasuresSort()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setCarId(StringUtils.defaultString(info.getCarId()));
        info.setCarCode(StringUtils.defaultString(info.getCarCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套交接尺码配套明细信息
     *
     * @param addMatingDeliverMeasuresDetailDtoList 批量新增配套交接尺码配套明细信息
     * @return 批量新增配套交接尺码配套明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingDeliverMeasuresDetailAddDto> addMatingDeliverMeasuresDetailDtoList) {
        List<MatingDeliverMeasuresDetail> infoList = MatingDeliverMeasuresDetailMapper.INSTANCE.addDtoList2Entity(addMatingDeliverMeasuresDetailDtoList);
        if (addMatingDeliverMeasuresDetailDtoList.get(0).getIsAutoFillSpecial() != null && addMatingDeliverMeasuresDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MatingDeliverMeasuresDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMatingDeliverId(StringUtils.defaultString(info.getMatingDeliverId()));
            info.setMatingDeliverCode(StringUtils.defaultString(info.getMatingDeliverCode()));
            info.setMatingDeliverMeasuresId(StringUtils.defaultString(info.getMatingDeliverMeasuresId()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setMeasuresSort(StringUtils.defaultString(info.getMeasuresSort()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setCarId(StringUtils.defaultString(info.getCarId()));
            info.setCarCode(StringUtils.defaultString(info.getCarCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套交接尺码配套明细信息
     *
     * @param modifyMatingDeliverMeasuresDetailDto 更新配套交接尺码配套明细信息
     * @return 更新配套交接尺码配套明细信息
     */
    @Override
    public Boolean update(MatingDeliverMeasuresDetailModifyDto modifyMatingDeliverMeasuresDetailDto) {
        MatingDeliverMeasuresDetail info = MatingDeliverMeasuresDetailMapper.INSTANCE.modifyDto2Entity(modifyMatingDeliverMeasuresDetailDto);
        if (modifyMatingDeliverMeasuresDetailDto.getIsAutoFillSpecial() != null && modifyMatingDeliverMeasuresDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatingDeliverMeasuresDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatingDeliverMeasuresDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套交接尺码配套明细信息
     *
     * @param id 配套交接尺码配套明细Id
     * @return 删除配套交接尺码配套明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingDeliverMeasuresDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliverMeasuresDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套交接尺码配套明细 信息
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细 信息
     */
    @Override
    public MatingDeliverMeasuresDetail queryByModel(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto) {
        QueryWrapper<MatingDeliverMeasuresDetail> queryWrapper = buildQueryWrapper(queryMatingDeliverMeasuresDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套交接尺码配套明细ID查询配套交接尺码配套明细信息
     *
     * @param id 配套交接尺码配套明细ID
     * @return 根据配套交接尺码配套明细ID查询配套交接尺码配套明细信息
     */
    @Override
    public MatingDeliverMeasuresDetail queryById(String id) {
        QueryWrapper<MatingDeliverMeasuresDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingDeliverMeasuresDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套交接尺码配套明细列表（不分页）
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细列表
     */
    @Override
    public List<MatingDeliverMeasuresDetail> queryList(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto) {

        // 1、查询配套交接尺码配套明细列表信息
        return dao.selectList(buildQueryWrapper(queryMatingDeliverMeasuresDetailDto));
    }


    /**
     * 分页查询配套交接尺码配套明细列表
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 配套交接尺码配套明细列表
     */
    @Override
    public PageInfo<MatingDeliverMeasuresDetailViewDto> queryMatingDeliverMeasuresDetailPage(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto) {
        if (queryMatingDeliverMeasuresDetailDto.getIndex() != null && queryMatingDeliverMeasuresDetailDto.getSize() != null) {
            PageHelper.startPage(queryMatingDeliverMeasuresDetailDto.getIndex(), queryMatingDeliverMeasuresDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套交接尺码配套明细列表信息
        List<MatingDeliverMeasuresDetail> infoList = dao.selectList(buildQueryWrapper(queryMatingDeliverMeasuresDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatingDeliverMeasuresDetail> srcPageInfo = new PageInfo<>(infoList);

        return MatingDeliverMeasuresDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询配套交接尺码配套明细条件信息
     *
     * @param queryMatingDeliverMeasuresDetailDto 查询配套交接尺码配套明细dto
     * @return 查询配套交接尺码配套明细条件
     */
    private QueryWrapper<MatingDeliverMeasuresDetail> buildQueryWrapper(MatingDeliverMeasuresDetailQueryDto queryMatingDeliverMeasuresDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMatingDeliverMeasuresDetailDto);
    }

}