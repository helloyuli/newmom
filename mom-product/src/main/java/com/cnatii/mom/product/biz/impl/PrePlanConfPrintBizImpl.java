package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanConfPrintAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfPrintModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfPrintQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfPrintViewDto;
import com.cnatii.mom.product.biz.PrePlanConfPrintBiz;
import com.cnatii.mom.product.dao.PrePlanConfPrintDao;
import com.cnatii.mom.product.entity.PrePlanConfPrint;
import com.cnatii.mom.product.mapper.PrePlanConfPrintMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 产前任务-菲票表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@Service
public class PrePlanConfPrintBizImpl extends ServiceImpl<PrePlanConfPrintDao, PrePlanConfPrint> implements PrePlanConfPrintBiz {

    private final PrePlanConfPrintDao dao;

    @Autowired(required = false)
    public PrePlanConfPrintBizImpl(PrePlanConfPrintDao dao) {
        this.dao = dao;
    }


    /**
     * 新增 产前任务-菲票表信息
     *
     * @param addPrePlanConfPrintDto 新增 产前任务-菲票表信息
     * @return 新增 产前任务-菲票表信息
     */
    @Override
    public Boolean add(PrePlanConfPrintAddDto addPrePlanConfPrintDto) {
        PrePlanConfPrint info = PrePlanConfPrintMapper.INSTANCE.addDto2Entity(addPrePlanConfPrintDto);
        if (addPrePlanConfPrintDto.getIsAutoFillSpecial() != null && addPrePlanConfPrintDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanConfPrintDto.getIsAutoFill() != null && addPrePlanConfPrintDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setPlanSizeId(StringUtils.defaultString(info.getPlanSizeId()));
        info.setJobId(StringUtils.defaultString(info.getJobId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增 产前任务-菲票表信息
     *
     * @param addPrePlanConfPrintDtoList 批量新增 产前任务-菲票表信息
     * @return 批量新增 产前任务-菲票表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanConfPrintAddDto> addPrePlanConfPrintDtoList) {
        List<PrePlanConfPrint> infoList = PrePlanConfPrintMapper.INSTANCE.addDtoList2Entity(addPrePlanConfPrintDtoList);
        if (addPrePlanConfPrintDtoList.get(0).getIsAutoFill() != null && addPrePlanConfPrintDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanConfPrintDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanConfPrintDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanConfPrint info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setPlanSizeId(StringUtils.defaultString(info.getPlanSizeId()));
            info.setJobId(StringUtils.defaultString(info.getJobId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新 产前任务-菲票表信息
     *
     * @param modifyPrePlanConfPrintDto 更新 产前任务-菲票表信息
     * @return 更新 产前任务-菲票表信息
     */
    @Override
    public Boolean update(PrePlanConfPrintModifyDto modifyPrePlanConfPrintDto) {
        PrePlanConfPrint info = PrePlanConfPrintMapper.INSTANCE.modifyDto2Entity(modifyPrePlanConfPrintDto);
        if (modifyPrePlanConfPrintDto.getIsAutoFillSpecial() != null && modifyPrePlanConfPrintDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanConfPrintDto.getIsAutoFill() != null && modifyPrePlanConfPrintDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanConfPrint> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanConfPrint::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除 产前任务-菲票表信息
     *
     * @param id 产前任务-菲票表Id
     * @return 删除 产前任务-菲票表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanConfPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConfPrint::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 产前任务-菲票表 信息
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表 信息
     */
    @Override
    public PrePlanConfPrint queryByModel(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto) {
        QueryWrapper<PrePlanConfPrint> queryWrapper = buildQueryWrapper(queryPrePlanConfPrintDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据 产前任务-菲票表ID查询 产前任务-菲票表信息
     *
     * @param id 产前任务-菲票表ID
     * @return 根据 产前任务-菲票表ID查询 产前任务-菲票表信息
     */
    @Override
    public PrePlanConfPrint queryById(String id) {
        QueryWrapper<PrePlanConfPrint> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConfPrint::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询 产前任务-菲票表列表（不分页）
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表列表
     */
    @Override
    public List<PrePlanConfPrint> queryList(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto) {

        // 1、查询 产前任务-菲票表列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanConfPrintDto));
    }


    /**
     * 分页查询 产前任务-菲票表列表
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 产前任务-菲票表列表
     */
    @Override
    public PageInfo<PrePlanConfPrintViewDto> queryPrePlanConfPrintPage(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto) {
        if (queryPrePlanConfPrintDto.getIndex() != null && queryPrePlanConfPrintDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanConfPrintDto.getIndex(), queryPrePlanConfPrintDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询 产前任务-菲票表列表信息
        List<PrePlanConfPrint> infoList = dao.selectList(buildQueryWrapper(queryPrePlanConfPrintDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanConfPrint> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanConfPrintMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询 产前任务-菲票表条件信息
     *
     * @param queryPrePlanConfPrintDto 查询 产前任务-菲票表dto
     * @return 查询 产前任务-菲票表条件
     */
    private QueryWrapper<PrePlanConfPrint> buildQueryWrapper(PrePlanConfPrintQueryDto queryPrePlanConfPrintDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanConfPrintDto);
    }
}
