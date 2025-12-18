package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemSnapshotViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanItemSnapshotBiz;
import com.cnatii.mom.product.dao.BiweeklyPlanItemSnapshotDao;
import com.cnatii.mom.product.entity.BiweeklyPlanItemSnapshot;
import com.cnatii.mom.product.mapper.BiweeklyPlanItemSnapshotMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 双周计划明细表推送副本 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Service
public class BiweeklyPlanItemSnapshotBizImpl extends ServiceImpl<BiweeklyPlanItemSnapshotDao, BiweeklyPlanItemSnapshot> implements BiweeklyPlanItemSnapshotBiz {

    private final BiweeklyPlanItemSnapshotDao dao;

    @Autowired(required = false)
    public BiweeklyPlanItemSnapshotBizImpl(BiweeklyPlanItemSnapshotDao dao) {
        this.dao = dao;
    }


    /**
     * 新增双周计划明细表推送副本信息
     *
     * @param addBiweeklyPlanItemSnapshotDto 新增双周计划明细表推送副本信息
     * @return 新增双周计划明细表推送副本信息
     */
    @Override
    public Boolean add(BiweeklyPlanItemSnapshotAddDto addBiweeklyPlanItemSnapshotDto) {
        BiweeklyPlanItemSnapshot info = BiweeklyPlanItemSnapshotMapper.INSTANCE.addDto2Entity(addBiweeklyPlanItemSnapshotDto);
        if (addBiweeklyPlanItemSnapshotDto.getIsAutoFillSpecial() != null && addBiweeklyPlanItemSnapshotDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBiweeklyPlanItemSnapshotDto.getIsAutoFill() != null && addBiweeklyPlanItemSnapshotDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
        info.setProductBiweeklyPlanDateId(StringUtils.defaultString(info.getProductBiweeklyPlanDateId()));
        info.setInstructFormCropSortId(StringUtils.defaultString(info.getInstructFormCropSortId()));
        info.setProductInstructFormId(StringUtils.defaultString(info.getProductInstructFormId()));
        info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
        info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
        info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));
        info.setDeptName(StringUtils.defaultString(info.getDeptName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        info.setMemoSelect(StringUtils.defaultString(info.getMemoSelect()));
        info.setYxhReply(StringUtils.defaultString(info.getYxhReply()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增双周计划明细表推送副本信息
     *
     * @param addBiweeklyPlanItemSnapshotDtoList 批量新增双周计划明细表推送副本信息
     * @return 批量新增双周计划明细表推送副本信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BiweeklyPlanItemSnapshotAddDto> addBiweeklyPlanItemSnapshotDtoList) {
        List<BiweeklyPlanItemSnapshot> infoList = BiweeklyPlanItemSnapshotMapper.INSTANCE.addDtoList2Entity(addBiweeklyPlanItemSnapshotDtoList);
        if (addBiweeklyPlanItemSnapshotDtoList.get(0).getIsAutoFill() != null && addBiweeklyPlanItemSnapshotDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBiweeklyPlanItemSnapshotDtoList.get(0).getIsAutoFillSpecial() != null && addBiweeklyPlanItemSnapshotDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BiweeklyPlanItemSnapshot info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
            info.setProductBiweeklyPlanDateId(StringUtils.defaultString(info.getProductBiweeklyPlanDateId()));
            info.setInstructFormCropSortId(StringUtils.defaultString(info.getInstructFormCropSortId()));
            info.setProductInstructFormId(StringUtils.defaultString(info.getProductInstructFormId()));
            info.setHangerLineId(StringUtils.defaultString(info.getHangerLineId()));
            info.setHangerLineCode(StringUtils.defaultString(info.getHangerLineCode()));
            info.setHangerLineName(StringUtils.defaultString(info.getHangerLineName()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));
            info.setDeptName(StringUtils.defaultString(info.getDeptName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setMemoSelect(StringUtils.defaultString(info.getMemoSelect()));
            info.setYxhReply(StringUtils.defaultString(info.getYxhReply()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新双周计划明细表推送副本信息
     *
     * @param modifyBiweeklyPlanItemSnapshotDto 更新双周计划明细表推送副本信息
     * @return 更新双周计划明细表推送副本信息
     */
    @Override
    public Boolean update(BiweeklyPlanItemSnapshotModifyDto modifyBiweeklyPlanItemSnapshotDto) {
        BiweeklyPlanItemSnapshot info = BiweeklyPlanItemSnapshotMapper.INSTANCE.modifyDto2Entity(modifyBiweeklyPlanItemSnapshotDto);
        if (modifyBiweeklyPlanItemSnapshotDto.getIsAutoFillSpecial() != null && modifyBiweeklyPlanItemSnapshotDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBiweeklyPlanItemSnapshotDto.getIsAutoFill() != null && modifyBiweeklyPlanItemSnapshotDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BiweeklyPlanItemSnapshot> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BiweeklyPlanItemSnapshot::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除双周计划明细表推送副本信息
     *
     * @param id 双周计划明细表推送副本Id
     * @return 删除双周计划明细表推送副本信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BiweeklyPlanItemSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanItemSnapshot::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<BiweeklyPlanItemSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BiweeklyPlanItemSnapshot::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询双周计划明细表推送副本 信息
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本 信息
     */
    @Override
    public BiweeklyPlanItemSnapshot queryByModel(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto) {
        QueryWrapper<BiweeklyPlanItemSnapshot> queryWrapper = buildQueryWrapper(queryBiweeklyPlanItemSnapshotDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据双周计划明细表推送副本ID查询双周计划明细表推送副本信息
     *
     * @param id 双周计划明细表推送副本ID
     * @return 根据双周计划明细表推送副本ID查询双周计划明细表推送副本信息
     */
    @Override
    public BiweeklyPlanItemSnapshot queryById(String id) {
        QueryWrapper<BiweeklyPlanItemSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanItemSnapshot::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询双周计划明细表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本列表
     */
    @Override
    public List<BiweeklyPlanItemSnapshot> queryList(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto) {

        // 1、查询双周计划明细表推送副本列表信息
        return dao.selectList(buildQueryWrapper(queryBiweeklyPlanItemSnapshotDto));
    }


    /**
     * 分页查询双周计划明细表推送副本列表
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 双周计划明细表推送副本列表
     */
    @Override
    public PageInfo<BiweeklyPlanItemSnapshotViewDto> queryBiweeklyPlanItemSnapshotPage(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto) {
        if (queryBiweeklyPlanItemSnapshotDto.getIndex() != null && queryBiweeklyPlanItemSnapshotDto.getSize() != null) {
            PageHelper.startPage(queryBiweeklyPlanItemSnapshotDto.getIndex(), queryBiweeklyPlanItemSnapshotDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划明细表推送副本列表信息
        List<BiweeklyPlanItemSnapshot> infoList = dao.selectList(buildQueryWrapper(queryBiweeklyPlanItemSnapshotDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BiweeklyPlanItemSnapshot> srcPageInfo = new PageInfo<>(infoList);

        return BiweeklyPlanItemSnapshotMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询双周计划明细表推送副本条件信息
     *
     * @param queryBiweeklyPlanItemSnapshotDto 查询双周计划明细表推送副本dto
     * @return 查询双周计划明细表推送副本条件
     */
    private QueryWrapper<BiweeklyPlanItemSnapshot> buildQueryWrapper(BiweeklyPlanItemSnapshotQueryDto queryBiweeklyPlanItemSnapshotDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryBiweeklyPlanItemSnapshotDto);
    }
}
