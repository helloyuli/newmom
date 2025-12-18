package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.TransferPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.TransferPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.TransferPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.TransferPlanViewDto;
import com.cnatii.mom.product.biz.TransferPlanBiz;
import com.cnatii.mom.product.dao.TransferPlanDao;
import com.cnatii.mom.product.entity.TransferPlan;
import com.cnatii.mom.product.mapper.TransferPlanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 转款计划表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-26
 */
@Service
public class TransferPlanBizImpl extends ServiceImpl<TransferPlanDao, TransferPlan> implements TransferPlanBiz {

    private final TransferPlanDao dao;

    @Autowired(required = false)
    public TransferPlanBizImpl(TransferPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增转款计划表信息
     *
     * @param addTransferPlanDto 新增转款计划表信息
     * @return 新增转款计划表信息
     */
    @Override
    public Boolean add(TransferPlanAddDto addTransferPlanDto) {
        TransferPlan info = TransferPlanMapper.INSTANCE.addDto2Entity(addTransferPlanDto);
        if (addTransferPlanDto.getIsAutoFillSpecial() != null && addTransferPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addTransferPlanDto.getIsAutoFill() != null && addTransferPlanDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMasterPlanId(StringUtils.defaultString(info.getMasterPlanId()));
        info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
        info.setLineId(StringUtils.defaultString(info.getLineId()));
        info.setLineName(StringUtils.defaultString(info.getLineName()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setOldModelId(StringUtils.defaultString(info.getOldModelId()));
        info.setOldModelCode(StringUtils.defaultString(info.getOldModelCode()));
        info.setOrderId(StringUtils.defaultString(info.getOrderId()));
        info.setWaitOrderPoolBindId(StringUtils.defaultString(info.getWaitOrderPoolBindId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增转款计划表信息
     *
     * @param addTransferPlanDtoList 批量新增转款计划表信息
     * @return 批量新增转款计划表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<TransferPlanAddDto> addTransferPlanDtoList) {
        List<TransferPlan> infoList = TransferPlanMapper.INSTANCE.addDtoList2Entity(addTransferPlanDtoList);
        if (addTransferPlanDtoList.get(0).getIsAutoFill() != null && addTransferPlanDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addTransferPlanDtoList.get(0).getIsAutoFillSpecial() != null && addTransferPlanDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (TransferPlan info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMasterPlanId(StringUtils.defaultString(info.getMasterPlanId()));
            info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
            info.setLineId(StringUtils.defaultString(info.getLineId()));
            info.setLineName(StringUtils.defaultString(info.getLineName()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setOldModelId(StringUtils.defaultString(info.getOldModelId()));
            info.setOldModelCode(StringUtils.defaultString(info.getOldModelCode()));
            info.setOrderId(StringUtils.defaultString(info.getOrderId()));
            info.setWaitOrderPoolBindId(StringUtils.defaultString(info.getWaitOrderPoolBindId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新转款计划表信息
     *
     * @param modifyTransferPlanDto 更新转款计划表信息
     * @return 更新转款计划表信息
     */
    @Override
    public Boolean update(TransferPlanModifyDto modifyTransferPlanDto) {
        TransferPlan info = TransferPlanMapper.INSTANCE.modifyDto2Entity(modifyTransferPlanDto);
        if (modifyTransferPlanDto.getIsAutoFillSpecial() != null && modifyTransferPlanDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyTransferPlanDto.getIsAutoFill() != null && modifyTransferPlanDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<TransferPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TransferPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除转款计划表信息
     *
     * @param id 转款计划表Id
     * @return 删除转款计划表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TransferPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询转款计划表 信息
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表 信息
     */
    @Override
    public TransferPlan queryByModel(TransferPlanQueryDto queryTransferPlanDto) {
        QueryWrapper<TransferPlan> queryWrapper = buildQueryWrapper(queryTransferPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据转款计划表ID查询转款计划表信息
     *
     * @param id 转款计划表ID
     * @return 根据转款计划表ID查询转款计划表信息
     */
    @Override
    public TransferPlan queryById(String id) {
        QueryWrapper<TransferPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TransferPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询转款计划表列表（不分页）
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表列表
     */
    @Override
    public List<TransferPlan> queryList(TransferPlanQueryDto queryTransferPlanDto) {

        // 1、查询转款计划表列表信息
        return dao.selectList(buildQueryWrapper(queryTransferPlanDto));
    }


    /**
     * 分页查询转款计划表列表
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 转款计划表列表
     */
    @Override
    public PageInfo<TransferPlanViewDto> queryTransferPlanPage(TransferPlanQueryDto queryTransferPlanDto) {
        if (queryTransferPlanDto.getIndex() != null && queryTransferPlanDto.getSize() != null) {
            PageHelper.startPage(queryTransferPlanDto.getIndex(), queryTransferPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询转款计划表列表信息
        List<TransferPlan> infoList = dao.selectList(buildQueryWrapper(queryTransferPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TransferPlan> srcPageInfo = new PageInfo<>(infoList);

        return TransferPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询转款计划表条件信息
     *
     * @param queryTransferPlanDto 查询转款计划表dto
     * @return 查询转款计划表条件
     */
    private QueryWrapper<TransferPlan> buildQueryWrapper(TransferPlanQueryDto queryTransferPlanDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryTransferPlanDto);
    }
}
