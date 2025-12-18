package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreMeetingParticipantsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.cnatii.mom.product.biz.PreMeetingParticipantsBiz;
import com.cnatii.mom.product.dao.PreMeetingParticipantsDao;
import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.cnatii.mom.product.mapper.PreMeetingParticipantsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前会议-参会人员 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
@Service
public class PreMeetingParticipantsBizImpl extends ServiceImpl<PreMeetingParticipantsDao, PreMeetingParticipants> implements PreMeetingParticipantsBiz {

    private final PreMeetingParticipantsDao dao;

    @Autowired(required = false)
    public PreMeetingParticipantsBizImpl(PreMeetingParticipantsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前会议-参会人员信息
     *
     * @param addPreMeetingParticipantsDto 新增产前会议-参会人员信息
     * @return 新增产前会议-参会人员信息
     */
    @Override
    public Boolean add(PreMeetingParticipantsAddDto addPreMeetingParticipantsDto) {
        PreMeetingParticipants info = PreMeetingParticipantsMapper.INSTANCE.addDto2Entity(addPreMeetingParticipantsDto);
        if (addPreMeetingParticipantsDto.getIsAutoFillSpecial() != null && addPreMeetingParticipantsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
        info.setTaskCode(StringUtils.defaultString(info.getTaskCode()));
        info.setTaskName(StringUtils.defaultString(info.getTaskName()));
        info.setResponsiblePersons(StringUtils.defaultString(info.getResponsiblePersons()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前会议-参会人员信息
     *
     * @param addPreMeetingParticipantsDtoList 批量新增产前会议-参会人员信息
     * @return 批量新增产前会议-参会人员信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreMeetingParticipantsAddDto> addPreMeetingParticipantsDtoList) {
        List<PreMeetingParticipants> infoList = PreMeetingParticipantsMapper.INSTANCE.addDtoList2Entity(addPreMeetingParticipantsDtoList);
        if (addPreMeetingParticipantsDtoList.get(0).getIsAutoFillSpecial() != null && addPreMeetingParticipantsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreMeetingParticipants info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
            info.setTaskCode(StringUtils.defaultString(info.getTaskCode()));
            info.setTaskName(StringUtils.defaultString(info.getTaskName()));
            info.setResponsiblePersons(StringUtils.defaultString(info.getResponsiblePersons()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前会议-参会人员信息
     *
     * @param modifyPreMeetingParticipantsDto 更新产前会议-参会人员信息
     * @return 更新产前会议-参会人员信息
     */
    @Override
    public Boolean update(PreMeetingParticipantsModifyDto modifyPreMeetingParticipantsDto) {
        PreMeetingParticipants info = PreMeetingParticipantsMapper.INSTANCE.modifyDto2Entity(modifyPreMeetingParticipantsDto);
        if (modifyPreMeetingParticipantsDto.getIsAutoFillSpecial() != null && modifyPreMeetingParticipantsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreMeetingParticipants> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreMeetingParticipants::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前会议-参会人员信息
     *
     * @param id 产前会议-参会人员Id
     * @return 删除产前会议-参会人员信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreMeetingParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingParticipants::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前会议-参会人员 信息
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员 信息
     */
    @Override
    public PreMeetingParticipants queryByModel(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto) {
        QueryWrapper<PreMeetingParticipants> queryWrapper = buildQueryWrapper(queryPreMeetingParticipantsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前会议-参会人员ID查询产前会议-参会人员信息
     *
     * @param id 产前会议-参会人员ID
     * @return 根据产前会议-参会人员ID查询产前会议-参会人员信息
     */
    @Override
    public PreMeetingParticipants queryById(String id) {
        QueryWrapper<PreMeetingParticipants> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingParticipants::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前会议-参会人员列表（不分页）
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员列表
     */
    @Override
    public List<PreMeetingParticipants> queryList(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto) {

        // 1、查询产前会议-参会人员列表信息
        return dao.selectList(buildQueryWrapper(queryPreMeetingParticipantsDto));
    }


    /**
     * 分页查询产前会议-参会人员列表
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员列表
     */
    @Override
    public PageInfo<PreMeetingParticipantsViewDto> queryPreMeetingParticipantsPage(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto) {
        if (queryPreMeetingParticipantsDto.getIndex() != null && queryPreMeetingParticipantsDto.getSize() != null) {
            PageHelper.startPage(queryPreMeetingParticipantsDto.getIndex(), queryPreMeetingParticipantsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前会议-参会人员列表信息
        List<PreMeetingParticipants> infoList = dao.selectList(buildQueryWrapper(queryPreMeetingParticipantsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreMeetingParticipants> srcPageInfo = new PageInfo<>(infoList);

        return PreMeetingParticipantsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前会议-参会人员条件信息
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 查询产前会议-参会人员条件
     */
    private QueryWrapper<PreMeetingParticipants> buildQueryWrapper(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPreMeetingParticipantsDto);
    }
}
