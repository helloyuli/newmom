package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreMeetingParticipants;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreMeetingParticipantsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingParticipantsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingParticipantsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingParticipantsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-16
 */
public interface PreMeetingParticipantsBiz extends IService<PreMeetingParticipants> {

    /**
     * 新增产前会议-参会人员信息
     *
     * @param addPreMeetingParticipantsDto 新增产前会议-参会人员信息
     * @return 新增产前会议-参会人员信息
     */
    Boolean add(PreMeetingParticipantsAddDto addPreMeetingParticipantsDto);


    /**
     * 批量新增产前会议-参会人员信息
     *
     * @param addPreMeetingParticipantsDtoList 批量新增产前会议-参会人员信息
     * @return 批量新增产前会议-参会人员信息
     */
    Boolean batchAdd(List<PreMeetingParticipantsAddDto> addPreMeetingParticipantsDtoList);


    /**
     * 更新产前会议-参会人员信息
     *
     * @param modifyPreMeetingParticipantsDto 更新产前会议-参会人员信息
     * @return 更新产前会议-参会人员信息
     */
    Boolean update(PreMeetingParticipantsModifyDto modifyPreMeetingParticipantsDto);


    /**
     * 删除产前会议-参会人员信息
     *
     * @param id 产前会议-参会人员Id
     * @return 删除产前会议-参会人员信息
     */
    Boolean delete(String id);


    /**
     * 根据产前会议-参会人员ID查询产前会议-参会人员信息
     *
     * @param id 产前会议-参会人员ID
     * @return 根据产前会议-参会人员ID查询产前会议-参会人员信息
     */
    PreMeetingParticipants queryById(String id);


    /**
     * 根据条件查询产前会议-参会人员 信息
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员 信息
     */
    PreMeetingParticipants queryByModel(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto);


    /**
     * 查询产前会议-参会人员列表（不分页）
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员列表
     */
    List<PreMeetingParticipants> queryList(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto);


    /**
     * 分页查询产前会议-参会人员列表
     *
     * @param queryPreMeetingParticipantsDto 查询产前会议-参会人员dto
     * @return 产前会议-参会人员列表
     */
    PageInfo<PreMeetingParticipantsViewDto> queryPreMeetingParticipantsPage(PreMeetingParticipantsQueryDto queryPreMeetingParticipantsDto);

}
