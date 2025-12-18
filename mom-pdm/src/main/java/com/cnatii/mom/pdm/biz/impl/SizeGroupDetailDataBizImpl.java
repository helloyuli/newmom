package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailDataAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailDataModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailDataQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailDataViewDto;
import com.cnatii.mom.pdm.biz.SizeGroupDetailDataBiz;
import com.cnatii.mom.pdm.dao.SizeGroupDetailDataDao;
import com.cnatii.mom.pdm.entity.SizeGroupDetailData;
import com.cnatii.mom.pdm.mapper.SizeGroupDetailDataMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸库尺寸详情数据表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SizeGroupDetailDataBizImpl extends ServiceImpl<SizeGroupDetailDataDao, SizeGroupDetailData> implements SizeGroupDetailDataBiz {

    private final SizeGroupDetailDataDao dao;

    @Autowired(required = false)
    public SizeGroupDetailDataBizImpl(SizeGroupDetailDataDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸库尺寸详情数据表信息
     *
     * @param addSizeGroupDetailDataDto 新增款式尺寸库尺寸详情数据表信息
     * @return 新增款式尺寸库尺寸详情数据表信息
     */
    @Override
    public Boolean add(SizeGroupDetailDataAddDto addSizeGroupDetailDataDto) {
        SizeGroupDetailData info = SizeGroupDetailDataMapper.INSTANCE.addDto2Entity(addSizeGroupDetailDataDto);
        if (addSizeGroupDetailDataDto.getIsAutoFillSpecial() != null && addSizeGroupDetailDataDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSizeGroupDetailDataDto.getIsAutoFill() != null && addSizeGroupDetailDataDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
        info.setSizeGroupDetailId(StringUtils.defaultString(info.getSizeGroupDetailId()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸库尺寸详情数据表信息
     *
     * @param addSizeGroupDetailDataDtoList 批量新增款式尺寸库尺寸详情数据表信息
     * @return 批量新增款式尺寸库尺寸详情数据表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SizeGroupDetailDataAddDto> addSizeGroupDetailDataDtoList) {
        List<SizeGroupDetailData> infoList = SizeGroupDetailDataMapper.INSTANCE.addDtoList2Entity(addSizeGroupDetailDataDtoList);
        if (addSizeGroupDetailDataDtoList.get(0).getIsAutoFill() != null && addSizeGroupDetailDataDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSizeGroupDetailDataDtoList.get(0).getIsAutoFillSpecial() != null && addSizeGroupDetailDataDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SizeGroupDetailData info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
            info.setSizeGroupDetailId(StringUtils.defaultString(info.getSizeGroupDetailId()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸库尺寸详情数据表信息
     *
     * @param modifySizeGroupDetailDataDto 更新款式尺寸库尺寸详情数据表信息
     * @return 更新款式尺寸库尺寸详情数据表信息
     */
    @Override
    public Boolean update(SizeGroupDetailDataModifyDto modifySizeGroupDetailDataDto) {
        SizeGroupDetailData info = SizeGroupDetailDataMapper.INSTANCE.modifyDto2Entity(modifySizeGroupDetailDataDto);
        if (modifySizeGroupDetailDataDto.getIsAutoFillSpecial() != null && modifySizeGroupDetailDataDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySizeGroupDetailDataDto.getIsAutoFill() != null && modifySizeGroupDetailDataDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SizeGroupDetailData> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SizeGroupDetailData::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸库尺寸详情数据表信息
     *
     * @param id 款式尺寸库尺寸详情数据表Id
     * @return 删除款式尺寸库尺寸详情数据表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SizeGroupDetailData> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupDetailData::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸库尺寸详情数据表 信息
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表 信息
     */
    @Override
    public SizeGroupDetailData queryByModel(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto) {
        QueryWrapper<SizeGroupDetailData> queryWrapper = buildQueryWrapper(querySizeGroupDetailDataDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸库尺寸详情数据表ID查询款式尺寸库尺寸详情数据表信息
     *
     * @param id 款式尺寸库尺寸详情数据表ID
     * @return 根据款式尺寸库尺寸详情数据表ID查询款式尺寸库尺寸详情数据表信息
     */
    @Override
    public SizeGroupDetailData queryById(String id) {
        QueryWrapper<SizeGroupDetailData> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SizeGroupDetailData::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸库尺寸详情数据表列表（不分页）
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表列表
     */
    @Override
    public List<SizeGroupDetailData> queryList(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto) {

        // 1、查询款式尺寸库尺寸详情数据表列表信息
        return dao.selectList(buildQueryWrapper(querySizeGroupDetailDataDto));
    }


    /**
     * 分页查询款式尺寸库尺寸详情数据表列表
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 款式尺寸库尺寸详情数据表列表
     */
    @Override
    public PageInfo<SizeGroupDetailDataViewDto> querySizeGroupDetailDataPage(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto) {
        if (querySizeGroupDetailDataDto.getIndex() != null && querySizeGroupDetailDataDto.getSize() != null) {
            PageHelper.startPage(querySizeGroupDetailDataDto.getIndex(), querySizeGroupDetailDataDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸库尺寸详情数据表列表信息
        List<SizeGroupDetailData> infoList = dao.selectList(buildQueryWrapper(querySizeGroupDetailDataDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SizeGroupDetailData> srcPageInfo = new PageInfo<>(infoList);

        return SizeGroupDetailDataMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式尺寸库尺寸详情数据表条件信息
     *
     * @param querySizeGroupDetailDataDto 查询款式尺寸库尺寸详情数据表dto
     * @return 查询款式尺寸库尺寸详情数据表条件
     */
    private QueryWrapper<SizeGroupDetailData> buildQueryWrapper(SizeGroupDetailDataQueryDto querySizeGroupDetailDataDto) {

        return QueryWrapperUtil.buildQueryWrapper(querySizeGroupDetailDataDto);
    }
}
