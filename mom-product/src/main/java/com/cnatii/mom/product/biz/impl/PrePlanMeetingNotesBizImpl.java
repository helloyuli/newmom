package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingNotesAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingNotesModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingNotesQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingNotesViewDto;
import com.cnatii.mom.product.biz.PrePlanMeetingNotesBiz;
import com.cnatii.mom.product.dao.PrePlanMeetingNotesDao;
import com.cnatii.mom.product.entity.PrePlanMeetingNotes;
import com.cnatii.mom.product.mapper.PrePlanMeetingNotesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 会议注意事项表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@Service
public class PrePlanMeetingNotesBizImpl extends ServiceImpl<PrePlanMeetingNotesDao, PrePlanMeetingNotes> implements PrePlanMeetingNotesBiz {

    private final PrePlanMeetingNotesDao dao;

    @Autowired(required = false)
    public PrePlanMeetingNotesBizImpl(PrePlanMeetingNotesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增会议注意事项表信息
     *
     * @param addPrePlanMeetingNotesDto 新增会议注意事项表信息
     * @return 新增会议注意事项表信息
     */
    @Override
    public Boolean add(PrePlanMeetingNotesAddDto addPrePlanMeetingNotesDto) {
        PrePlanMeetingNotes info = PrePlanMeetingNotesMapper.INSTANCE.addDto2Entity(addPrePlanMeetingNotesDto);
        if (addPrePlanMeetingNotesDto.getIsAutoFillSpecial() != null && addPrePlanMeetingNotesDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addPrePlanMeetingNotesDto.getIsAutoFill() != null && addPrePlanMeetingNotesDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增会议注意事项表信息
     *
     * @param addPrePlanMeetingNotesDtoList 批量新增会议注意事项表信息
     * @return 批量新增会议注意事项表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PrePlanMeetingNotesAddDto> addPrePlanMeetingNotesDtoList) {
        List<PrePlanMeetingNotes> infoList = PrePlanMeetingNotesMapper.INSTANCE.addDtoList2Entity(addPrePlanMeetingNotesDtoList);
        if (addPrePlanMeetingNotesDtoList.get(0).getIsAutoFill() != null && addPrePlanMeetingNotesDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addPrePlanMeetingNotesDtoList.get(0).getIsAutoFillSpecial() != null && addPrePlanMeetingNotesDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (PrePlanMeetingNotes info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMeetingId(StringUtils.defaultString(info.getMeetingId()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新会议注意事项表信息
     *
     * @param modifyPrePlanMeetingNotesDto 更新会议注意事项表信息
     * @return 更新会议注意事项表信息
     */
    @Override
    public Boolean update(PrePlanMeetingNotesModifyDto modifyPrePlanMeetingNotesDto) {
        PrePlanMeetingNotes info = PrePlanMeetingNotesMapper.INSTANCE.modifyDto2Entity(modifyPrePlanMeetingNotesDto);
        if (modifyPrePlanMeetingNotesDto.getIsAutoFillSpecial() != null && modifyPrePlanMeetingNotesDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyPrePlanMeetingNotesDto.getIsAutoFill() != null && modifyPrePlanMeetingNotesDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PrePlanMeetingNotes> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PrePlanMeetingNotes::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除会议注意事项表信息
     *
     * @param id 会议注意事项表Id
     * @return 删除会议注意事项表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PrePlanMeetingNotes> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingNotes::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询会议注意事项表 信息
     *
     * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
     * @return 会议注意事项表 信息
     */
    @Override
    public PrePlanMeetingNotes queryByModel(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto) {
        QueryWrapper<PrePlanMeetingNotes> queryWrapper = buildQueryWrapper(queryPrePlanMeetingNotesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据会议注意事项表ID查询会议注意事项表信息
     *
     * @param id 会议注意事项表ID
     * @return 根据会议注意事项表ID查询会议注意事项表信息
     */
    @Override
    public PrePlanMeetingNotes queryById(String id) {
        QueryWrapper<PrePlanMeetingNotes> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PrePlanMeetingNotes::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询会议注意事项表列表（不分页）
     *
     * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
     * @return 会议注意事项表列表
     */
    @Override
    public List<PrePlanMeetingNotes> queryList(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto) {

        // 1、查询会议注意事项表列表信息
        return dao.selectList(buildQueryWrapper(queryPrePlanMeetingNotesDto));
    }


    /**
     * 分页查询会议注意事项表列表
     *
     * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
     * @return 会议注意事项表列表
     */
    @Override
    public PageInfo<PrePlanMeetingNotesViewDto> queryPrePlanMeetingNotesPage(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto) {
        if (queryPrePlanMeetingNotesDto.getIndex() != null && queryPrePlanMeetingNotesDto.getSize() != null) {
            PageHelper.startPage(queryPrePlanMeetingNotesDto.getIndex(), queryPrePlanMeetingNotesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询会议注意事项表列表信息
        List<PrePlanMeetingNotes> infoList = dao.selectList(buildQueryWrapper(queryPrePlanMeetingNotesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PrePlanMeetingNotes> srcPageInfo = new PageInfo<>(infoList);

        return PrePlanMeetingNotesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询会议注意事项表条件信息
     *
     * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
     * @return 查询会议注意事项表条件
     */
    private QueryWrapper<PrePlanMeetingNotes> buildQueryWrapper(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPrePlanMeetingNotesDto);
    }
}
