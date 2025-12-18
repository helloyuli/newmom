package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanPrintInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanPrintInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanPrintInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanPrintInfoViewDto;
import com.cnatii.mom.product.biz.PrePlanPrintInfoBiz;
import com.cnatii.mom.product.dao.PrePlanPrintInfoDao;
import com.cnatii.mom.product.entity.PrePlanPrintInfo;
import com.cnatii.mom.product.mapper.PrePlanPrintInfoMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划-印绣花信息 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanPrintInfoBizImpl extends ServiceImpl<PrePlanPrintInfoDao, PrePlanPrintInfo> implements PrePlanPrintInfoBiz {

    private final PrePlanPrintInfoDao dao;

    @Autowired(required = false)
    public PrePlanPrintInfoBizImpl(PrePlanPrintInfoDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划-印绣花信息信息
     *
     * @param addPrePlanPrintInfoDto 新增产前计划-印绣花信息信息
     * @return 新增产前计划-印绣花信息信息
     */
    @Override
    public Boolean add(PrePlanPrintInfoAddDto addPrePlanPrintInfoDto) {
        PrePlanPrintInfo info = PrePlanPrintInfoMapper.INSTANCE.addDto2Entity(addPrePlanPrintInfoDto);
        if (addPrePlanPrintInfoDto.getIsAutoFillSpecial() != null && addPrePlanPrintInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanPrintInfoDto.getIsAutoFill() != null && addPrePlanPrintInfoDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPlanId(StringUtils.defaultString(info.getPlanId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setPrintType(StringUtils.defaultString(info.getPrintType()));
        info.setCusomerInfo(StringUtils.defaultString(info.getCusomerInfo()));
        info.setUsePart(StringUtils.defaultString(info.getUsePart()));
        info.setPrintProcessRequest(StringUtils.defaultString(info.getPrintProcessRequest()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划-印绣花信息信息
     *
     * @param addPrePlanPrintInfoDtoList 批量新增产前计划-印绣花信息信息
     * @return 批量新增产前计划-印绣花信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanPrintInfoAddDto> addPrePlanPrintInfoDtoList) {
        List<PrePlanPrintInfo> infoList = PrePlanPrintInfoMapper.INSTANCE.addDtoList2Entity(addPrePlanPrintInfoDtoList);
        if (addPrePlanPrintInfoDtoList.get(0).getIsAutoFill() != null && addPrePlanPrintInfoDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanPrintInfoDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanPrintInfoDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanPrintInfo info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setPrintType(StringUtils.defaultString(info.getPrintType()));
            info.setCusomerInfo(StringUtils.defaultString(info.getCusomerInfo()));
            info.setUsePart(StringUtils.defaultString(info.getUsePart()));
            info.setPrintProcessRequest(StringUtils.defaultString(info.getPrintProcessRequest()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setCreateTime(LocalDateTime.now());
            info.setUpdateTime(LocalDateTime.now());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划-印绣花信息信息
     *
     * @param modifyPrePlanPrintInfoDto 更新产前计划-印绣花信息信息
     * @return 更新产前计划-印绣花信息信息
     */
    @Override
    public Boolean update(PrePlanPrintInfoModifyDto modifyPrePlanPrintInfoDto) {
        PrePlanPrintInfo info = PrePlanPrintInfoMapper.INSTANCE.modifyDto2Entity(modifyPrePlanPrintInfoDto);
        if (modifyPrePlanPrintInfoDto.getIsAutoFillSpecial() != null && modifyPrePlanPrintInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanPrintInfoDto.getIsAutoFill() != null && modifyPrePlanPrintInfoDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanPrintInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanPrintInfo::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划-印绣花信息信息
     *
     * @param id 产前计划-印绣花信息Id
     * @return 删除产前计划-印绣花信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanPrintInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanPrintInfo::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划-印绣花信息 信息
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息 信息
     */
    @Override
    public PrePlanPrintInfo queryByModel(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto) {
        QueryWrapper<PrePlanPrintInfo> queryWrapper = buildQueryWrapper(queryPrePlanPrintInfoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划-印绣花信息ID查询产前计划-印绣花信息信息
     *
     * @param id 产前计划-印绣花信息ID
     * @return 根据产前计划-印绣花信息ID查询产前计划-印绣花信息信息
     */
    @Override
    public PrePlanPrintInfo queryById(String id) {
        QueryWrapper<PrePlanPrintInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanPrintInfo::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划-印绣花信息列表（不分页）
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息列表
     */
    @Override
    public List<PrePlanPrintInfo> queryList(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto) {

        // 1、查询产前计划-印绣花信息列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanPrintInfoDto));
    }


    /**
     * 分页查询产前计划-印绣花信息列表
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 产前计划-印绣花信息列表
     */
    @Override
    public PageInfo<PrePlanPrintInfoViewDto> queryPrePlanPrintInfoPage(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto) {
        if (queryPrePlanPrintInfoDto.getIndex() != null && queryPrePlanPrintInfoDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanPrintInfoDto.getIndex(), queryPrePlanPrintInfoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划-印绣花信息列表信息
        List<PrePlanPrintInfo> infoList = dao.selectList(buildQueryWrapper(queryPrePlanPrintInfoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanPrintInfo> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanPrintInfoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划-印绣花信息条件信息
     *
     * @param queryPrePlanPrintInfoDto 查询产前计划-印绣花信息dto
     * @return 查询产前计划-印绣花信息条件
     */
    private QueryWrapper<PrePlanPrintInfo> buildQueryWrapper(PrePlanPrintInfoQueryDto queryPrePlanPrintInfoDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanPrintInfoDto);
    }
}
