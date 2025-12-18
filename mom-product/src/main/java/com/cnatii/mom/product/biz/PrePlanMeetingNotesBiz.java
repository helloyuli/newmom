package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanMeetingNotes;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingNotesAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingNotesModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingNotesQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingNotesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 会议注意事项表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
public interface PrePlanMeetingNotesBiz extends IService<PrePlanMeetingNotes> {

        /**
         * 新增会议注意事项表信息
         *
         * @param addPrePlanMeetingNotesDto 新增会议注意事项表信息
         * @return 新增会议注意事项表信息
         */
        Boolean add(PrePlanMeetingNotesAddDto addPrePlanMeetingNotesDto);


        /**
         * 批量新增会议注意事项表信息
         *
         * @param addPrePlanMeetingNotesDtoList 批量新增会议注意事项表信息
         * @return 批量新增会议注意事项表信息
         */
        Boolean batchAdd(List<PrePlanMeetingNotesAddDto> addPrePlanMeetingNotesDtoList);


        /**
         * 更新会议注意事项表信息
         *
         * @param modifyPrePlanMeetingNotesDto 更新会议注意事项表信息
         * @return 更新会议注意事项表信息
         */
        Boolean update(PrePlanMeetingNotesModifyDto modifyPrePlanMeetingNotesDto);


        /**
         * 删除会议注意事项表信息
         *
         * @param id 会议注意事项表Id
         * @return 删除会议注意事项表信息
         */
        Boolean delete(String id);


        /**
         * 根据会议注意事项表ID查询会议注意事项表信息
         *
         * @param id 会议注意事项表ID
         * @return 根据会议注意事项表ID查询会议注意事项表信息
         */
    PrePlanMeetingNotes queryById(String id);


        /**
         * 根据条件查询会议注意事项表 信息
         *
         * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
         * @return 会议注意事项表 信息
         */
    PrePlanMeetingNotes queryByModel(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto);


        /**
         * 查询会议注意事项表列表（不分页）
         *
         * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
         * @return 会议注意事项表列表
         */
        List<PrePlanMeetingNotes> queryList(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto);


        /**
         * 分页查询会议注意事项表列表
         *
         * @param queryPrePlanMeetingNotesDto 查询会议注意事项表dto
         * @return 会议注意事项表列表
         */
        PageInfo<PrePlanMeetingNotesViewDto> queryPrePlanMeetingNotesPage(PrePlanMeetingNotesQueryDto queryPrePlanMeetingNotesDto);

        }
