package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.cnatii.mom.pdm.biz.DevelopProblemItemBiz;
import com.cnatii.mom.pdm.dao.DevelopProblemItemDao;
import com.cnatii.mom.pdm.entity.DevelopProblemItem;
import com.cnatii.mom.pdm.mapper.DevelopProblemItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 开发问题汇总明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
public class DevelopProblemItemBizImpl extends ServiceImpl<DevelopProblemItemDao, DevelopProblemItem> implements DevelopProblemItemBiz {

    private final DevelopProblemItemDao dao;

    @Autowired(required = false)
    public DevelopProblemItemBizImpl(DevelopProblemItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发问题汇总明细表信息
     *
     * @param addDevelopProblemItemDto 新增开发问题汇总明细表信息
     * @return 新增开发问题汇总明细表信息
     */
    @Override
    public Boolean add(DevelopProblemItemAddDto addDevelopProblemItemDto) {
        DevelopProblemItem info = DevelopProblemItemMapper.INSTANCE.addDto2Entity(addDevelopProblemItemDto);
        if (addDevelopProblemItemDto.getIsAutoFillSpecial() != null && addDevelopProblemItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDevelopProblemItemDto.getIsAutoFill() != null && addDevelopProblemItemDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDevelopProblemId(StringUtils.defaultString(info.getDevelopProblemId()));
        info.setDataProcessConfigId(StringUtils.defaultString(info.getDataProcessConfigId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setProblemDescribe(StringUtils.defaultString(info.getProblemDescribe()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发问题汇总明细表信息
     *
     * @param addDevelopProblemItemDtoList 批量新增开发问题汇总明细表信息
     * @return 批量新增开发问题汇总明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DevelopProblemItemAddDto> addDevelopProblemItemDtoList) {
        List<DevelopProblemItem> infoList = DevelopProblemItemMapper.INSTANCE.addDtoList2Entity(addDevelopProblemItemDtoList);
        if (addDevelopProblemItemDtoList.get(0).getIsAutoFill() != null && addDevelopProblemItemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDevelopProblemItemDtoList.get(0).getIsAutoFillSpecial() != null && addDevelopProblemItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DevelopProblemItem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDevelopProblemId(StringUtils.defaultString(info.getDevelopProblemId()));
            info.setDataProcessConfigId(StringUtils.defaultString(info.getDataProcessConfigId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setProblemDescribe(StringUtils.defaultString(info.getProblemDescribe()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发问题汇总明细表信息
     *
     * @param modifyDevelopProblemItemDto 更新开发问题汇总明细表信息
     * @return 更新开发问题汇总明细表信息
     */
    @Override
    public Boolean update(DevelopProblemItemModifyDto modifyDevelopProblemItemDto) {
        DevelopProblemItem info = DevelopProblemItemMapper.INSTANCE.modifyDto2Entity(modifyDevelopProblemItemDto);
        if (modifyDevelopProblemItemDto.getIsAutoFillSpecial() != null && modifyDevelopProblemItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDevelopProblemItemDto.getIsAutoFill() != null && modifyDevelopProblemItemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DevelopProblemItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DevelopProblemItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发问题汇总明细表信息
     *
     * @param id 开发问题汇总明细表Id
     * @return 删除开发问题汇总明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DevelopProblemItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopProblemItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发问题汇总明细表 信息
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表 信息
     */
    @Override
    public DevelopProblemItem queryByModel(DevelopProblemItemQueryDto queryDevelopProblemItemDto) {
        QueryWrapper<DevelopProblemItem> queryWrapper = buildQueryWrapper(queryDevelopProblemItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发问题汇总明细表ID查询开发问题汇总明细表信息
     *
     * @param id 开发问题汇总明细表ID
     * @return 根据开发问题汇总明细表ID查询开发问题汇总明细表信息
     */
    @Override
    public DevelopProblemItem queryById(String id) {
        QueryWrapper<DevelopProblemItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopProblemItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发问题汇总明细表列表（不分页）
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表列表
     */
    @Override
    public List<DevelopProblemItem> queryList(DevelopProblemItemQueryDto queryDevelopProblemItemDto) {

        // 1、查询开发问题汇总明细表列表信息
        return dao.selectList(buildQueryWrapper(queryDevelopProblemItemDto));
    }

    @Override
    public List<DevelopProblemItemViewDto> queryItemList(DevelopProblemItemQueryDto queryDevelopProblemItemDto) {
        return dao.queryItemList(buildQueryItemWrapper(queryDevelopProblemItemDto));
    }

    /**
     *  构建查询参数
     *
     * @param queryDto 查询参数
     * @return {@link QueryWrapper }<{@link DevelopProblemItem }>
     */
    private QueryWrapper<DevelopProblemItem> buildQueryItemWrapper(DevelopProblemItemQueryDto queryDto) {
        QueryWrapper<DevelopProblemItem> queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(queryDto.getQuarterCodedList())) {
            queryWrapper.in("b.quarter_code", queryDto.getQuarterCodedList());
        }
        if (CollUtil.isNotEmpty(queryDto.getStageCodedList())) {
            queryWrapper.in("b.stage_code", queryDto.getStageCodedList());
        }
        if (StrUtil.isNotBlank(queryDto.getProblemReasonCode())) {
            queryWrapper.eq("a.problem_reason_code", queryDto.getProblemReasonCode());
        }
        if (CollUtil.isNotEmpty(queryDto.getProblemReasonCodeList())) {
            queryWrapper.in("a.problem_reason_code", queryDto.getProblemReasonCodeList());
        }
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryDto.getEndCreateTime());
        }
        queryWrapper.eq("a.del_flag", 0);
        return queryWrapper;
    }


    /**
     * 分页查询开发问题汇总明细表列表
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表列表
     */
    @Override
    public PageInfo<DevelopProblemItemViewDto> queryDevelopProblemItemPage(DevelopProblemItemQueryDto queryDevelopProblemItemDto) {
        if (queryDevelopProblemItemDto.getIndex() != null && queryDevelopProblemItemDto.getSize() != null) {
            PageHelper.startPage(queryDevelopProblemItemDto.getIndex(), queryDevelopProblemItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发问题汇总明细表列表信息
        List<DevelopProblemItem> infoList = dao.selectList(buildQueryWrapper(queryDevelopProblemItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DevelopProblemItem> srcPageInfo = new PageInfo<>(infoList);

        return DevelopProblemItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发问题汇总明细表条件信息
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 查询开发问题汇总明细表条件
     */
    private QueryWrapper<DevelopProblemItem> buildQueryWrapper(DevelopProblemItemQueryDto queryDevelopProblemItemDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryDevelopProblemItemDto);
    }
}
