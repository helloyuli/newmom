package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanMeeting;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前计划会议表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
public interface PrePlanMeetingBiz extends IService<PrePlanMeeting> {

    /**
     * 新增产前计划会议表信息
     *
     * @param addPrePlanMeetingDto 新增产前计划会议表信息
     * @return 新增产前计划会议表信息
     */
    String add(PrePlanMeetingAddDto addPrePlanMeetingDto);


    /**
     * 批量新增产前计划会议表信息
     *
     * @param addPrePlanMeetingDtoList 批量新增产前计划会议表信息
     * @return 批量新增产前计划会议表信息
     */
    Boolean batchAdd(List<PrePlanMeetingAddDto> addPrePlanMeetingDtoList);


    /**
     * 更新产前计划会议表信息
     *
     * @param modifyPrePlanMeetingDto 更新产前计划会议表信息
     * @return 更新产前计划会议表信息
     */
    Boolean update(PrePlanMeetingModifyDto modifyPrePlanMeetingDto);


    /**
     * 删除产前计划会议表信息
     *
     * @param id 产前计划会议表Id
     * @return 删除产前计划会议表信息
     */
    Boolean delete(String id);


    /**
     * 根据产前计划会议表ID查询产前计划会议表信息
     *
     * @param id 产前计划会议表ID
     * @return 根据产前计划会议表ID查询产前计划会议表信息
     */
    PrePlanMeeting queryById(String id);


    /**
     * 根据条件查询产前计划会议表 信息
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表 信息
     */
    PrePlanMeeting queryByModel(PrePlanMeetingQueryDto queryPrePlanMeetingDto);


    /**
     * 查询产前计划会议表列表（不分页）
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表列表
     */
    List<PrePlanMeeting> queryList(PrePlanMeetingQueryDto queryPrePlanMeetingDto);


    /**
     * 分页查询产前计划会议表列表
     *
     * @param queryPrePlanMeetingDto 查询产前计划会议表dto
     * @return 产前计划会议表列表
     */
    PageInfo<PrePlanMeetingViewDto> queryPrePlanMeetingPage(PrePlanMeetingQueryDto queryPrePlanMeetingDto);


    /**
     * 查询最大的数字会议编号
     *
     * @return {@link Integer }
     */
    Integer selectMaxMeetIntNo();

}
