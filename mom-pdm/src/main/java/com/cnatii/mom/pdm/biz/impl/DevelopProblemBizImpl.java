package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.cnatii.mom.pdm.biz.DevelopProblemBiz;
import com.cnatii.mom.pdm.dao.DevelopProblemDao;
import com.cnatii.mom.pdm.entity.DevelopProblem;
import com.cnatii.mom.pdm.mapper.DevelopProblemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 开发问题汇总主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
public class DevelopProblemBizImpl extends ServiceImpl<DevelopProblemDao, DevelopProblem> implements DevelopProblemBiz {

    private final DevelopProblemDao dao;

    @Autowired(required = false)
    public DevelopProblemBizImpl(DevelopProblemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增开发问题汇总主表信息
     *
     * @param addDevelopProblemDto 新增开发问题汇总主表信息
     * @return 新增开发问题汇总主表信息
     */
    @Override
    public Boolean add(DevelopProblemAddDto addDevelopProblemDto) {
        DevelopProblem info = DevelopProblemMapper.INSTANCE.addDto2Entity(addDevelopProblemDto);
        if (addDevelopProblemDto.getIsAutoFillSpecial() != null && addDevelopProblemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addDevelopProblemDto.getIsAutoFill() != null && addDevelopProblemDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setStageName(StringUtils.defaultString(info.getStageName()));
        info.setStageCode(StringUtils.defaultString(info.getStageCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增开发问题汇总主表信息
     *
     * @param addDevelopProblemDtoList 批量新增开发问题汇总主表信息
     * @return 批量新增开发问题汇总主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DevelopProblemAddDto> addDevelopProblemDtoList) {
        List<DevelopProblem> infoList = DevelopProblemMapper.INSTANCE.addDtoList2Entity(addDevelopProblemDtoList);
        if (addDevelopProblemDtoList.get(0).getIsAutoFill() != null && addDevelopProblemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addDevelopProblemDtoList.get(0).getIsAutoFillSpecial() != null && addDevelopProblemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (DevelopProblem info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setStageName(StringUtils.defaultString(info.getStageName()));
            info.setStageCode(StringUtils.defaultString(info.getStageCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新开发问题汇总主表信息
     *
     * @param modifyDevelopProblemDto 更新开发问题汇总主表信息
     * @return 更新开发问题汇总主表信息
     */
    @Override
    public Boolean update(DevelopProblemModifyDto modifyDevelopProblemDto) {
        DevelopProblem info = DevelopProblemMapper.INSTANCE.modifyDto2Entity(modifyDevelopProblemDto);
        if (modifyDevelopProblemDto.getIsAutoFillSpecial() != null && modifyDevelopProblemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyDevelopProblemDto.getIsAutoFill() != null && modifyDevelopProblemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DevelopProblem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DevelopProblem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除开发问题汇总主表信息
     *
     * @param id 开发问题汇总主表Id
     * @return 删除开发问题汇总主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DevelopProblem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopProblem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询开发问题汇总主表 信息
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表 信息
     */
    @Override
    public DevelopProblem queryByModel(DevelopProblemQueryDto queryDevelopProblemDto) {
        QueryWrapper<DevelopProblem> queryWrapper = buildQueryWrapper(queryDevelopProblemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据开发问题汇总主表ID查询开发问题汇总主表信息
     *
     * @param id 开发问题汇总主表ID
     * @return 根据开发问题汇总主表ID查询开发问题汇总主表信息
     */
    @Override
    public DevelopProblem queryById(String id) {
        QueryWrapper<DevelopProblem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DevelopProblem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询开发问题汇总主表列表（不分页）
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表列表
     */
    @Override
    public List<DevelopProblem> queryList(DevelopProblemQueryDto queryDevelopProblemDto) {

        // 1、查询开发问题汇总主表列表信息
        return dao.selectList(buildQueryWrapper(queryDevelopProblemDto));
    }


    /**
     * 分页查询开发问题汇总主表列表
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表列表
     */
    @Override
    public PageInfo<DevelopProblemViewDto> queryDevelopProblemPage(DevelopProblemQueryDto queryDevelopProblemDto) {
        if (queryDevelopProblemDto.getIndex() != null && queryDevelopProblemDto.getSize() != null) {
            PageHelper.startPage(queryDevelopProblemDto.getIndex(), queryDevelopProblemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询开发问题汇总主表列表信息
        List<DevelopProblem> infoList = dao.selectList(buildQueryWrapper(queryDevelopProblemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DevelopProblem> srcPageInfo = new PageInfo<>(infoList);

        return DevelopProblemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询开发问题汇总主表条件信息
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 查询开发问题汇总主表条件
     */
    private QueryWrapper<DevelopProblem> buildQueryWrapper(DevelopProblemQueryDto queryDevelopProblemDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryDevelopProblemDto);
    }
}
