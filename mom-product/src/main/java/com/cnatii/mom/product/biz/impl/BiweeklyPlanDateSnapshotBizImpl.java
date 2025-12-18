package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateSnapshotAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateSnapshotModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanDateSnapshotQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanDateSnapshotViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanDateSnapshotBiz;
import com.cnatii.mom.product.dao.BiweeklyPlanDateSnapshotDao;
import com.cnatii.mom.product.entity.BiweeklyPlanDateSnapshot;
import com.cnatii.mom.product.mapper.BiweeklyPlanDateSnapshotMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 双周计划日期关联表推送副本 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@Service
public class BiweeklyPlanDateSnapshotBizImpl extends ServiceImpl<BiweeklyPlanDateSnapshotDao, BiweeklyPlanDateSnapshot> implements BiweeklyPlanDateSnapshotBiz {

    private final BiweeklyPlanDateSnapshotDao dao;

    @Autowired(required = false)
    public BiweeklyPlanDateSnapshotBizImpl(BiweeklyPlanDateSnapshotDao dao) {
        this.dao = dao;
    }


    /**
     * 新增双周计划日期关联表推送副本信息
     *
     * @param addBiweeklyPlanDateSnapshotDto 新增双周计划日期关联表推送副本信息
     * @return 新增双周计划日期关联表推送副本信息
     */
    @Override
    public Boolean add(BiweeklyPlanDateSnapshotAddDto addBiweeklyPlanDateSnapshotDto) {
        BiweeklyPlanDateSnapshot info = BiweeklyPlanDateSnapshotMapper.INSTANCE.addDto2Entity(addBiweeklyPlanDateSnapshotDto);
        if (addBiweeklyPlanDateSnapshotDto.getIsAutoFillSpecial() != null && addBiweeklyPlanDateSnapshotDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addBiweeklyPlanDateSnapshotDto.getIsAutoFill() != null && addBiweeklyPlanDateSnapshotDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
        info.setDeptId(StringUtils.defaultString(info.getDeptId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增双周计划日期关联表推送副本信息
     *
     * @param addBiweeklyPlanDateSnapshotDtoList 批量新增双周计划日期关联表推送副本信息
     * @return 批量新增双周计划日期关联表推送副本信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<BiweeklyPlanDateSnapshotAddDto> addBiweeklyPlanDateSnapshotDtoList) {
        List<BiweeklyPlanDateSnapshot> infoList = BiweeklyPlanDateSnapshotMapper.INSTANCE.addDtoList2Entity(addBiweeklyPlanDateSnapshotDtoList);
        if (addBiweeklyPlanDateSnapshotDtoList.get(0).getIsAutoFill() != null && addBiweeklyPlanDateSnapshotDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addBiweeklyPlanDateSnapshotDtoList.get(0).getIsAutoFillSpecial() != null && addBiweeklyPlanDateSnapshotDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (BiweeklyPlanDateSnapshot info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductBiweeklyPlanId(StringUtils.defaultString(info.getProductBiweeklyPlanId()));
            info.setDeptId(StringUtils.defaultString(info.getDeptId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新双周计划日期关联表推送副本信息
     *
     * @param modifyBiweeklyPlanDateSnapshotDto 更新双周计划日期关联表推送副本信息
     * @return 更新双周计划日期关联表推送副本信息
     */
    @Override
    public Boolean update(BiweeklyPlanDateSnapshotModifyDto modifyBiweeklyPlanDateSnapshotDto) {
        BiweeklyPlanDateSnapshot info = BiweeklyPlanDateSnapshotMapper.INSTANCE.modifyDto2Entity(modifyBiweeklyPlanDateSnapshotDto);
        if (modifyBiweeklyPlanDateSnapshotDto.getIsAutoFillSpecial() != null && modifyBiweeklyPlanDateSnapshotDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyBiweeklyPlanDateSnapshotDto.getIsAutoFill() != null && modifyBiweeklyPlanDateSnapshotDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<BiweeklyPlanDateSnapshot> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(BiweeklyPlanDateSnapshot::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除双周计划日期关联表推送副本信息
     *
     * @param id 双周计划日期关联表推送副本Id
     * @return 删除双周计划日期关联表推送副本信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<BiweeklyPlanDateSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanDateSnapshot::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询双周计划日期关联表推送副本 信息
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本 信息
     */
    @Override
    public BiweeklyPlanDateSnapshot queryByModel(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto) {
        QueryWrapper<BiweeklyPlanDateSnapshot> queryWrapper = buildQueryWrapper(queryBiweeklyPlanDateSnapshotDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据双周计划日期关联表推送副本ID查询双周计划日期关联表推送副本信息
     *
     * @param id 双周计划日期关联表推送副本ID
     * @return 根据双周计划日期关联表推送副本ID查询双周计划日期关联表推送副本信息
     */
    @Override
    public BiweeklyPlanDateSnapshot queryById(String id) {
        QueryWrapper<BiweeklyPlanDateSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BiweeklyPlanDateSnapshot::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询双周计划日期关联表推送副本列表（不分页）
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本列表
     */
    @Override
    public List<BiweeklyPlanDateSnapshot> queryList(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto) {

        // 1、查询双周计划日期关联表推送副本列表信息
        return dao.selectList(buildQueryWrapper(queryBiweeklyPlanDateSnapshotDto));
    }


    /**
     * 分页查询双周计划日期关联表推送副本列表
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 双周计划日期关联表推送副本列表
     */
    @Override
    public PageInfo<BiweeklyPlanDateSnapshotViewDto> queryBiweeklyPlanDateSnapshotPage(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto) {
        if (queryBiweeklyPlanDateSnapshotDto.getIndex() != null && queryBiweeklyPlanDateSnapshotDto.getSize() != null) {
            PageHelper.startPage(queryBiweeklyPlanDateSnapshotDto.getIndex(), queryBiweeklyPlanDateSnapshotDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询双周计划日期关联表推送副本列表信息
        List<BiweeklyPlanDateSnapshot> infoList = dao.selectList(buildQueryWrapper(queryBiweeklyPlanDateSnapshotDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<BiweeklyPlanDateSnapshot> srcPageInfo = new PageInfo<>(infoList);

        return BiweeklyPlanDateSnapshotMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean batchDelete(List<String> list) {
        QueryWrapper<BiweeklyPlanDateSnapshot> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(BiweeklyPlanDateSnapshot::getId, list);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 组装查询双周计划日期关联表推送副本条件信息
     *
     * @param queryBiweeklyPlanDateSnapshotDto 查询双周计划日期关联表推送副本dto
     * @return 查询双周计划日期关联表推送副本条件
     */
    private QueryWrapper<BiweeklyPlanDateSnapshot> buildQueryWrapper(BiweeklyPlanDateSnapshotQueryDto queryBiweeklyPlanDateSnapshotDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryBiweeklyPlanDateSnapshotDto);
    }
}
