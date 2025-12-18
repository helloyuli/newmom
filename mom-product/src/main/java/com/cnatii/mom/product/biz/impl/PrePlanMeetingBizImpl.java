package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingBiz;
import com.cnatii.mom.product.dao.PrePlanMeetingDao;
import com.cnatii.mom.product.entity.PrePlanMeeting;
import com.cnatii.mom.product.mapper.PrePlanMeetingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 产前计划会议表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Service
public class PrePlanMeetingBizImpl extends ServiceImpl<PrePlanMeetingDao, PrePlanMeeting> implements PrePlanMeetingBiz {

    private final PrePlanMeetingDao dao;

    @Autowired(required = false)
    public PrePlanMeetingBizImpl(PrePlanMeetingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增产前计划会议表信息
     *
     * @param addPrePlanMeetingDto 新增产前计划会议表信息
     * @return 新增产前计划会议表信息
     */
    @Override
    public String add(PrePlanMeetingAddDto addPrePlanMeetingDto) {
        PrePlanMeeting info = PrePlanMeetingMapper.INSTANCE.addDto2Entity(addPrePlanMeetingDto);
        if (addPrePlanMeetingDto.getIsAutoFillSpecial() != null && addPrePlanMeetingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanMeetingDto.getIsAutoFill() != null && addPrePlanMeetingDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setMeetNo(StringUtils.defaultString(info.getMeetNo()));
        info.setMeetAddr(StringUtils.defaultString(info.getMeetAddr()));
        info.setMeetJoinUser(StringUtils.defaultString(info.getMeetJoinUser()));

        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增产前计划会议表信息
     *
     * @param addPrePlanMeetingDtoList 批量新增产前计划会议表信息
     * @return 批量新增产前计划会议表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanMeetingAddDto> addPrePlanMeetingDtoList) {
        List<PrePlanMeeting> infoList = PrePlanMeetingMapper.INSTANCE.addDtoList2Entity(addPrePlanMeetingDtoList);
        if (addPrePlanMeetingDtoList.get(0).getIsAutoFill() != null && addPrePlanMeetingDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanMeetingDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanMeetingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanMeeting info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setMeetNo(StringUtils.defaultString(info.getMeetNo()));
            info.setMeetAddr(StringUtils.defaultString(info.getMeetAddr()));
            info.setMeetJoinUser(StringUtils.defaultString(info.getMeetJoinUser()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新产前计划会议表信息
     *
     * @param modifyPrePlanMeetingDto 更新产前计划会议表信息
     * @return 更新产前计划会议表信息
     */
    @Override
    public Boolean update(PrePlanMeetingModifyDto modifyPrePlanMeetingDto) {
        PrePlanMeeting info = PrePlanMeetingMapper.INSTANCE.modifyDto2Entity(modifyPrePlanMeetingDto);
        if (modifyPrePlanMeetingDto.getIsAutoFillSpecial() != null && modifyPrePlanMeetingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanMeetingDto.getIsAutoFill() != null && modifyPrePlanMeetingDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanMeeting> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanMeeting::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除产前计划会议表信息
     *
     * @param id 产前计划会议表Id
     * @return 删除产前计划会议表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanMeeting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeeting::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询产前计划会议表 信息
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表 信息
     */
    @Override
    public PrePlanMeeting queryByModel(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {
        QueryWrapper<PrePlanMeeting> queryWrapper = buildQueryWrapper(queryPrePlanMeetingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据产前计划会议表ID查询产前计划会议表信息
     *
     * @param id 产前计划会议表ID
     * @return 根据产前计划会议表ID查询产前计划会议表信息
     */
    @Override
    public PrePlanMeeting queryById(String id) {
        QueryWrapper<PrePlanMeeting> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeeting::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询产前计划会议表列表（不分页）
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表列表
     */
    @Override
    public List<PrePlanMeeting> queryList(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {

        // 1、查询产前计划会议表列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanMeetingDto));
    }


    /**
     * 分页查询产前计划会议表列表
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表列表
     */
    @Override
    public PageInfo<PrePlanMeetingViewDto> queryPrePlanMeetingPage(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {
        if (queryPrePlanMeetingDto.getIndex() != null && queryPrePlanMeetingDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanMeetingDto.getIndex(), queryPrePlanMeetingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询产前计划会议表列表信息
        List<PrePlanMeeting> infoList = dao.selectList(buildQueryWrapper(queryPrePlanMeetingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanMeeting> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanMeetingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 查询最大的数字会议编号
     *
     * @return {@link Integer }
     */
    @Override
    public Integer selectMaxMeetIntNo() {
        return dao.selectMaxMeetIntNo();
    }


    /**
     * 组装查询产前计划会议表条件信息
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 查询产前计划会议表条件
     */
    private QueryWrapper<PrePlanMeeting> buildQueryWrapper(PrePlanMeetingQueryDto queryPrePlanMeetingDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanMeetingDto);
    }
}
