package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanConfAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanConfModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanConfQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanConfViewDto;
import com.cnatii.mom.product.biz.PrePlanConfBiz;
import com.cnatii.mom.product.dao.PrePlanConfDao;
import com.cnatii.mom.product.entity.PrePlanConf;
import com.cnatii.mom.product.mapper.PrePlanConfMapper;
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
 * 产前计划-计划配置 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@Service
public class PrePlanConfBizImpl extends ServiceImpl<PrePlanConfDao, PrePlanConf> implements PrePlanConfBiz {

    private final PrePlanConfDao dao;

    @Autowired(required = false)
    public PrePlanConfBizImpl(PrePlanConfDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划-计划配置信息
     *
     * @param addPrePlanConfDto 新增产前计划-计划配置信息
     * @return 新增产前计划-计划配置信息
     */
    @Override
    public Boolean add(PrePlanConfAddDto addPrePlanConfDto) {
        PrePlanConf info = PrePlanConfMapper.INSTANCE.addDto2Entity(addPrePlanConfDto);
        if (addPrePlanConfDto.getIsAutoFillSpecial() != null && addPrePlanConfDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanConfDto.getIsAutoFill() != null && addPrePlanConfDto.getIsAutoFill()) {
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
        info.setConfirmPerson(StringUtils.defaultString(info.getConfirmPerson()));
        info.setConfirmPersonName(StringUtils.defaultString(info.getConfirmPersonName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前计划-计划配置信息
     *
     * @param addPrePlanConfDtoList 批量新增产前计划-计划配置信息
     * @return 批量新增产前计划-计划配置信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanConfAddDto> addPrePlanConfDtoList) {
        List<PrePlanConf> infoList = PrePlanConfMapper.INSTANCE.addDtoList2Entity(addPrePlanConfDtoList);
        if (addPrePlanConfDtoList.get(0).getIsAutoFill() != null && addPrePlanConfDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanConfDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanConfDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanConf info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPlanId(StringUtils.defaultString(info.getPlanId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setResponsiblePerson(StringUtils.defaultString(info.getResponsiblePerson()));
            info.setResponsiblePersonName(StringUtils.defaultString(info.getResponsiblePersonName()));
            info.setConfirmPerson(StringUtils.defaultString(info.getConfirmPerson()));
            info.setConfirmPersonName(StringUtils.defaultString(info.getConfirmPersonName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            info.setCreateTime(LocalDateTime.now());
            info.setUpdateTime(LocalDateTime.now());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划-计划配置信息
     *
     * @param modifyPrePlanConfDto 更新产前计划-计划配置信息
     * @return 更新产前计划-计划配置信息
     */
    @Override
    public Boolean update(PrePlanConfModifyDto modifyPrePlanConfDto) {
        PrePlanConf info = PrePlanConfMapper.INSTANCE.modifyDto2Entity(modifyPrePlanConfDto);
        if (modifyPrePlanConfDto.getIsAutoFillSpecial() != null && modifyPrePlanConfDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanConfDto.getIsAutoFill() != null && modifyPrePlanConfDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanConf> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanConf::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划-计划配置信息
     *
     * @param id 产前计划-计划配置Id
     * @return 删除产前计划-计划配置信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanConf> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConf::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划-计划配置 信息
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置 信息
     */
    @Override
    public PrePlanConf queryByModel(PrePlanConfQueryDto queryPrePlanConfDto) {
        QueryWrapper<PrePlanConf> queryWrapper = buildQueryWrapper(queryPrePlanConfDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划-计划配置ID查询产前计划-计划配置信息
     *
     * @param id 产前计划-计划配置ID
     * @return 根据产前计划-计划配置ID查询产前计划-计划配置信息
     */
    @Override
    public PrePlanConf queryById(String id) {
        QueryWrapper<PrePlanConf> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanConf::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划-计划配置列表（不分页）
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置列表
     */
    @Override
    public List<PrePlanConf> queryList(PrePlanConfQueryDto queryPrePlanConfDto) {

        // 1、查询产前计划-计划配置列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanConfDto));
    }


    /**
     * 分页查询产前计划-计划配置列表
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 产前计划-计划配置列表
     */
    @Override
    public PageInfo<PrePlanConfViewDto> queryPrePlanConfPage(PrePlanConfQueryDto queryPrePlanConfDto) {
        if (queryPrePlanConfDto.getIndex() != null && queryPrePlanConfDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanConfDto.getIndex(), queryPrePlanConfDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划-计划配置列表信息
        List<PrePlanConf> infoList = dao.selectList(buildQueryWrapper(queryPrePlanConfDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanConf> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanConfMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前计划-计划配置条件信息
     *
     * @param queryPrePlanConfDto 查询产前计划-计划配置dto
     * @return 查询产前计划-计划配置条件
     */
    private QueryWrapper<PrePlanConf> buildQueryWrapper(PrePlanConfQueryDto queryPrePlanConfDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanConfDto);
    }
}
