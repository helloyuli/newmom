package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.InspectionAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.cnatii.mom.product.biz.InspectionBiz;
import com.cnatii.mom.product.dao.InspectionDao;
import com.cnatii.mom.product.entity.Inspection;
import com.cnatii.mom.product.mapper.InspectionMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 巡检管理主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Service
public class InspectionBizImpl extends ServiceImpl<InspectionDao, Inspection> implements InspectionBiz {

    private final InspectionDao dao;

    @Autowired(required = false)
    public InspectionBizImpl(InspectionDao dao) {
        this.dao = dao;
    }


    /**
     * 新增巡检管理主表信息
     *
     * @param addInspectionDto 新增巡检管理主表信息
     * @return 新增巡检管理主表信息
     */
    @Override
    public String add(InspectionAddDto addInspectionDto) {
        Inspection info = InspectionMapper.INSTANCE.addDto2Entity(addInspectionDto);
        if (addInspectionDto.getIsAutoFillSpecial() != null && addInspectionDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addInspectionDto.getIsAutoFill() != null && addInspectionDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setInspectionNumber(StringUtils.defaultString(info.getInspectionNumber()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setInspectionTypeCode(StringUtils.defaultString(info.getInspectionTypeCode()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSizeName(StringUtils.defaultString(info.getSizeName()));
        info.setResultRuling(StringUtils.defaultString(info.getResultRuling()));
        info.setInspectionResults(StringUtils.defaultString(info.getInspectionResults()));
        info.setRecommendation(StringUtils.defaultString(info.getRecommendation()));
        info.setRemark(StringUtils.defaultString(info.getRemark()));
        dao.insert(info);

        return info.getId();
    }


    /**
     * 批量新增巡检管理主表信息
     *
     * @param addInspectionDtoList 批量新增巡检管理主表信息
     * @return 批量新增巡检管理主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InspectionAddDto> addInspectionDtoList) {
        List<Inspection> infoList = InspectionMapper.INSTANCE.addDtoList2Entity(addInspectionDtoList);
        if (addInspectionDtoList.get(0).getIsAutoFill() != null && addInspectionDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addInspectionDtoList.get(0).getIsAutoFillSpecial() != null && addInspectionDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (Inspection info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInspectionNumber(StringUtils.defaultString(info.getInspectionNumber()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setInspectionTypeCode(StringUtils.defaultString(info.getInspectionTypeCode()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSizeName(StringUtils.defaultString(info.getSizeName()));
            info.setResultRuling(StringUtils.defaultString(info.getResultRuling()));
            info.setInspectionResults(StringUtils.defaultString(info.getInspectionResults()));
            info.setRecommendation(StringUtils.defaultString(info.getRecommendation()));
            info.setRemark(StringUtils.defaultString(info.getRemark()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新巡检管理主表信息
     *
     * @param modifyInspectionDto 更新巡检管理主表信息
     * @return 更新巡检管理主表信息
     */
    @Override
    public Boolean update(InspectionModifyDto modifyInspectionDto) {
        Inspection info = InspectionMapper.INSTANCE.modifyDto2Entity(modifyInspectionDto);
        if (modifyInspectionDto.getIsAutoFillSpecial() != null && modifyInspectionDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyInspectionDto.getIsAutoFill() != null && modifyInspectionDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<Inspection> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Inspection::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除巡检管理主表信息
     *
     * @param id 巡检管理主表Id
     * @return 删除巡检管理主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Inspection> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Inspection::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询巡检管理主表 信息
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表 信息
     */
    @Override
    public Inspection queryByModel(InspectionQueryDto queryInspectionDto) {
        QueryWrapper<Inspection> queryWrapper = buildQueryWrapper(queryInspectionDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据巡检管理主表ID查询巡检管理主表信息
     *
     * @param id 巡检管理主表ID
     * @return 根据巡检管理主表ID查询巡检管理主表信息
     */
    @Override
    public Inspection queryById(String id) {
        QueryWrapper<Inspection> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Inspection::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询巡检管理主表列表（不分页）
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表列表
     */
    @Override
    public List<Inspection> queryList(InspectionQueryDto queryInspectionDto) {

        // 1、查询巡检管理主表列表信息
        return dao.selectList(buildQueryWrapper(queryInspectionDto));
    }


    /**
     * 分页查询巡检管理主表列表
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 巡检管理主表列表
     */
    @Override
    public PageInfo<InspectionViewDto> queryInspectionPage(InspectionQueryDto queryInspectionDto) {
        if (queryInspectionDto.getIndex() != null && queryInspectionDto.getSize() != null) {
            PageHelper.startPage(queryInspectionDto.getIndex(), queryInspectionDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询巡检管理主表列表信息
        List<Inspection> infoList = dao.selectList(buildQueryWrapper(queryInspectionDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Inspection> srcPageInfo = new PageInfo<>(infoList);

        return InspectionMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询巡检管理主表条件信息
     *
     * @param queryInspectionDto 查询巡检管理主表dto
     * @return 查询巡检管理主表条件
     */
    private QueryWrapper<Inspection> buildQueryWrapper(InspectionQueryDto queryInspectionDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryInspectionDto);
    }
}
