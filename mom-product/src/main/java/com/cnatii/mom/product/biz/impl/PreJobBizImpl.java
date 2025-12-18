package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.cnatii.mom.product.biz.PreJobBiz;
import com.cnatii.mom.product.dao.PreJobDao;
import com.cnatii.mom.product.entity.PreJob;
import com.cnatii.mom.product.mapper.PreJobMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 产前任务 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@Service
public class PreJobBizImpl extends ServiceImpl<PreJobDao, PreJob> implements PreJobBiz {

    private final PreJobDao dao;

    @Autowired(required = false)
    public PreJobBizImpl(PreJobDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前任务信息
     *
     * @param addPreJobDto 新增产前任务信息
     * @return 新增产前任务信息
     */
    @Override
    public Boolean add(PreJobAddDto addPreJobDto) {
        PreJob info = PreJobMapper.INSTANCE.addDto2Entity(addPreJobDto);
        if (addPreJobDto.getIsAutoFillSpecial() != null && addPreJobDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPreJobDto.getIsAutoFill() != null && addPreJobDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setJobNo(StringUtils.defaultString(info.getJobNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前任务信息
     *
     * @param addPreJobDtoList 批量新增产前任务信息
     * @return 批量新增产前任务信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreJobAddDto> addPreJobDtoList) {
        List<PreJob> infoList = PreJobMapper.INSTANCE.addDtoList2Entity(addPreJobDtoList);
        if (addPreJobDtoList.get(0).getIsAutoFill() != null && addPreJobDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPreJobDtoList.get(0).getIsAutoFillSpecial() != null && addPreJobDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PreJob info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setJobNo(StringUtils.defaultString(info.getJobNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前任务信息
     *
     * @param modifyPreJobDto 更新产前任务信息
     * @return 更新产前任务信息
     */
    @Override
    public Boolean update(PreJobModifyDto modifyPreJobDto) {
        PreJob info = PreJobMapper.INSTANCE.modifyDto2Entity(modifyPreJobDto);
        if (modifyPreJobDto.getIsAutoFillSpecial() != null && modifyPreJobDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPreJobDto.getIsAutoFill() != null && modifyPreJobDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreJob> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreJob::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前任务信息
     *
     * @param id 产前任务Id
     * @return 删除产前任务信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreJob> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreJob::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前任务 信息
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务 信息
     */
    @Override
    public PreJob queryByModel(PreJobQueryDto queryPreJobDto) {
        QueryWrapper<PreJob> queryWrapper = buildQueryWrapper(queryPreJobDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前任务ID查询产前任务信息
     *
     * @param id 产前任务ID
     * @return 根据产前任务ID查询产前任务信息
     */
    @Override
    public PreJob queryById(String id) {
        QueryWrapper<PreJob> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreJob::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前任务列表（不分页）
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    @Override
    public List<PreJob> queryList(PreJobQueryDto queryPreJobDto) {

        // 1、查询产前任务列表信息
        return dao.selectList(buildQueryWrapper(queryPreJobDto));
    }


    /**
     * 分页查询产前任务列表
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    @Override
    public PageInfo<PreJobViewDto> queryPreJobPage(PreJobQueryDto queryPreJobDto) {
        if (queryPreJobDto.getIndex() != null && queryPreJobDto.getSize() != null) {
            PageHelper.startPage(queryPreJobDto.getIndex(), queryPreJobDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前任务列表信息
        List<PreJob> infoList = dao.selectList(buildQueryWrapper(queryPreJobDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreJob> srcPageInfo = new PageInfo<>(infoList);

        return PreJobMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    @Override
    public PageInfo<PreJobViewDto> queryAddInspectPage(PreJobQueryDto queryPreJobDto) {
        if (queryPreJobDto.getIndex() != null && queryPreJobDto.getSize() != null) {
            PageHelper.startPage(queryPreJobDto.getIndex(), queryPreJobDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前任务列表信息
        List<PreJob> infoList = dao.queryAddInspectPage(queryPreJobDto);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreJob> srcPageInfo = new PageInfo<>(infoList);

        return PreJobMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前任务条件信息
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 查询产前任务条件
     */
    private QueryWrapper<PreJob> buildQueryWrapper(PreJobQueryDto queryPreJobDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPreJobDto);
    }


    /**
     * 查询业务流水号
     *
     * @param queryPreJobDto 查询业务流水号dto
     * @return 最大业务流水号
     */
    public Integer queryMaxSerialNumber(PreJobQueryDto queryPreJobDto) {
        return dao.queryMaxSerialNumber(queryPreJobDto);
    }
}
