package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanConfJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfJobViewDto;
import com.cnatii.mom.product.biz.PrePlanConfJobBiz;
import com.cnatii.mom.product.dao.PrePlanConfJobDao;
import com.cnatii.mom.product.entity.PrePlanConfJob;
import com.cnatii.mom.product.mapper.PrePlanConfJobMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 产前计划-当前计划任务表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Service
public class PrePlanConfJobBizImpl extends ServiceImpl<PrePlanConfJobDao, PrePlanConfJob> implements PrePlanConfJobBiz {

    private final PrePlanConfJobDao dao;

    @Autowired(required = false)
    public PrePlanConfJobBizImpl(PrePlanConfJobDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划-当前计划任务表信息
     *
     * @param addPrePlanConfJobDto 新增产前计划-当前计划任务表信息
     * @return 新增产前计划-当前计划任务表信息
     */
    @Override
    public Boolean add(PrePlanConfJobAddDto addPrePlanConfJobDto) {
        PrePlanConfJob info = PrePlanConfJobMapper.INSTANCE.addDto2Entity(addPrePlanConfJobDto);
        if (addPrePlanConfJobDto.getIsAutoFillSpecial() != null && addPrePlanConfJobDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanConfJobDto.getIsAutoFill() != null && addPrePlanConfJobDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setResponsiblePerson(StringUtils.defaultString(info.getResponsiblePerson()));
        info.setResponsiblePersonName(StringUtils.defaultString(info.getResponsiblePersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划-当前计划任务表信息
     *
     * @param addPrePlanConfJobDtoList 批量新增产前计划-当前计划任务表信息
     * @return 批量新增产前计划-当前计划任务表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanConfJobAddDto> addPrePlanConfJobDtoList) {
        List<PrePlanConfJob> infoList = PrePlanConfJobMapper.INSTANCE.addDtoList2Entity(addPrePlanConfJobDtoList);
        if (addPrePlanConfJobDtoList.get(0).getIsAutoFill() != null && addPrePlanConfJobDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanConfJobDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanConfJobDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanConfJob info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setResponsiblePerson(StringUtils.defaultString(info.getResponsiblePerson()));
            info.setResponsiblePersonName(StringUtils.defaultString(info.getResponsiblePersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划-当前计划任务表信息
     *
     * @param modifyPrePlanConfJobDto 更新产前计划-当前计划任务表信息
     * @return 更新产前计划-当前计划任务表信息
     */
    @Override
    public Boolean update(PrePlanConfJobModifyDto modifyPrePlanConfJobDto) {
        PrePlanConfJob info = PrePlanConfJobMapper.INSTANCE.modifyDto2Entity(modifyPrePlanConfJobDto);
        if (modifyPrePlanConfJobDto.getIsAutoFillSpecial() != null && modifyPrePlanConfJobDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanConfJobDto.getIsAutoFill() != null && modifyPrePlanConfJobDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanConfJob> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanConfJob::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划-当前计划任务表信息
     *
     * @param id 产前计划-当前计划任务表Id
     * @return 删除产前计划-当前计划任务表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanConfJob> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConfJob::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划-当前计划任务表 信息
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表 信息
     */
    @Override
    public PrePlanConfJob queryByModel(PrePlanConfJobQueryDto queryPrePlanConfJobDto) {
        QueryWrapper<PrePlanConfJob> queryWrapper = buildQueryWrapper(queryPrePlanConfJobDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划-当前计划任务表ID查询产前计划-当前计划任务表信息
     *
     * @param id 产前计划-当前计划任务表ID
     * @return 根据产前计划-当前计划任务表ID查询产前计划-当前计划任务表信息
     */
    @Override
    public PrePlanConfJob queryById(String id) {
        QueryWrapper<PrePlanConfJob> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConfJob::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划-当前计划任务表列表（不分页）
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表列表
     */
    @Override
    public List<PrePlanConfJob> queryList(PrePlanConfJobQueryDto queryPrePlanConfJobDto) {

        // 1、查询产前计划-当前计划任务表列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanConfJobDto));
    }


    /**
     * 分页查询产前计划-当前计划任务表列表
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 产前计划-当前计划任务表列表
     */
    @Override
    public PageInfo<PrePlanConfJobViewDto> queryPrePlanConfJobPage(PrePlanConfJobQueryDto queryPrePlanConfJobDto) {
        if (queryPrePlanConfJobDto.getIndex() != null && queryPrePlanConfJobDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanConfJobDto.getIndex(), queryPrePlanConfJobDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划-当前计划任务表列表信息
        List<PrePlanConfJob> infoList = dao.selectList(buildQueryWrapper(queryPrePlanConfJobDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanConfJob> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanConfJobMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划-当前计划任务表条件信息
     *
     * @param queryPrePlanConfJobDto 查询产前计划-当前计划任务表dto
     * @return 查询产前计划-当前计划任务表条件
     */
    private QueryWrapper<PrePlanConfJob> buildQueryWrapper(PrePlanConfJobQueryDto queryPrePlanConfJobDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanConfJobDto);
    }
}
