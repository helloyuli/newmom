package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreMeetingDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingDetailsViewDto;
import com.cnatii.mom.product.biz.PreMeetingDetailsBiz;
import com.cnatii.mom.product.dao.PreMeetingDetailsDao;
import com.cnatii.mom.product.entity.PreMeetingDetails;
import com.cnatii.mom.product.mapper.PreMeetingDetailsMapper;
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
 * 产前会议记录-会议记录明细 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
public class PreMeetingDetailsBizImpl extends ServiceImpl<PreMeetingDetailsDao, PreMeetingDetails> implements PreMeetingDetailsBiz {

    private final PreMeetingDetailsDao dao;

    @Autowired(required = false)
    public PreMeetingDetailsBizImpl(PreMeetingDetailsDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前会议记录-会议记录明细信息
     *
     * @param addPreMeetingDetailsDto 新增产前会议记录-会议记录明细信息
     * @return 新增产前会议记录-会议记录明细信息
     */
    @Override
    public Boolean add(PreMeetingDetailsAddDto addPreMeetingDetailsDto) {
        PreMeetingDetails info = PreMeetingDetailsMapper.INSTANCE.addDto2Entity(addPreMeetingDetailsDto);
        if (addPreMeetingDetailsDto.getIsAutoFillSpecial() != null && addPreMeetingDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
        info.setMeetingRecordProjectCode(StringUtils.defaultString(info.getMeetingRecordProjectCode()));
        info.setMeetingRecordProjectName(StringUtils.defaultString(info.getMeetingRecordProjectName()));
        info.setReviewOpinion(StringUtils.defaultString(info.getReviewOpinion()));
        info.setAppraisalOpinion(StringUtils.defaultString(info.getAppraisalOpinion()));
        info.setContentDetails(StringUtils.defaultString(info.getContentDetails()));
        info.setResponsiblePerson(StringUtils.defaultString(info.getResponsiblePerson()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增产前会议记录-会议记录明细信息
     *
     * @param addPreMeetingDetailsDtoList 批量新增产前会议记录-会议记录明细信息
     * @return 批量新增产前会议记录-会议记录明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreMeetingDetailsAddDto> addPreMeetingDetailsDtoList) {
        List<PreMeetingDetails> infoList = PreMeetingDetailsMapper.INSTANCE.addDtoList2Entity(addPreMeetingDetailsDtoList);
        if (addPreMeetingDetailsDtoList.get(0).getIsAutoFillSpecial() != null && addPreMeetingDetailsDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreMeetingDetails info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPrePlanMeetingId(StringUtils.defaultString(info.getPrePlanMeetingId()));
            info.setMeetingRecordProjectCode(StringUtils.defaultString(info.getMeetingRecordProjectCode()));
            info.setMeetingRecordProjectName(StringUtils.defaultString(info.getMeetingRecordProjectName()));
            info.setReviewOpinion(StringUtils.defaultString(info.getReviewOpinion()));
            info.setAppraisalOpinion(StringUtils.defaultString(info.getAppraisalOpinion()));
            info.setContentDetails(StringUtils.defaultString(info.getContentDetails()));
            info.setResponsiblePerson(StringUtils.defaultString(info.getResponsiblePerson()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前会议记录-会议记录明细信息
     *
     * @param modifyPreMeetingDetailsDto 更新产前会议记录-会议记录明细信息
     * @return 更新产前会议记录-会议记录明细信息
     */
    @Override
    public Boolean update(PreMeetingDetailsModifyDto modifyPreMeetingDetailsDto) {
        PreMeetingDetails info = PreMeetingDetailsMapper.INSTANCE.modifyDto2Entity(modifyPreMeetingDetailsDto);
        if (modifyPreMeetingDetailsDto.getIsAutoFillSpecial() != null && modifyPreMeetingDetailsDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreMeetingDetails> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreMeetingDetails::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前会议记录-会议记录明细信息
     *
     * @param id 产前会议记录-会议记录明细Id
     * @return 删除产前会议记录-会议记录明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreMeetingDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingDetails::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前会议记录-会议记录明细 信息
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细 信息
     */
    @Override
    public PreMeetingDetails queryByModel(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto) {
        QueryWrapper<PreMeetingDetails> queryWrapper = buildQueryWrapper(queryPreMeetingDetailsDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前会议记录-会议记录明细ID查询产前会议记录-会议记录明细信息
     *
     * @param id 产前会议记录-会议记录明细ID
     * @return 根据产前会议记录-会议记录明细ID查询产前会议记录-会议记录明细信息
     */
    @Override
    public PreMeetingDetails queryById(String id) {
        QueryWrapper<PreMeetingDetails> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreMeetingDetails::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前会议记录-会议记录明细列表（不分页）
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细列表
     */
    @Override
    public List<PreMeetingDetails> queryList(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto) {

        // 1、查询产前会议记录-会议记录明细列表信息
        return dao.selectList(buildQueryWrapper(queryPreMeetingDetailsDto));
    }


    /**
     * 分页查询产前会议记录-会议记录明细列表
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细列表
     */
    @Override
    public PageInfo<PreMeetingDetailsViewDto> queryPreMeetingDetailsPage(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto) {
        if (queryPreMeetingDetailsDto.getIndex() != null && queryPreMeetingDetailsDto.getSize() != null) {
            PageHelper.startPage(queryPreMeetingDetailsDto.getIndex(), queryPreMeetingDetailsDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前会议记录-会议记录明细列表信息
        List<PreMeetingDetails> infoList = dao.selectList(buildQueryWrapper(queryPreMeetingDetailsDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreMeetingDetails> srcPageInfo = new PageInfo<>(infoList);

        return PreMeetingDetailsMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询产前会议记录-会议记录明细条件信息
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 查询产前会议记录-会议记录明细条件
     */
    private QueryWrapper<PreMeetingDetails> buildQueryWrapper(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPreMeetingDetailsDto);
    }
}