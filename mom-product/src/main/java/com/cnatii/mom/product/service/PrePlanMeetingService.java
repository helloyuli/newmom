package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PrePlanMeetingAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingViewDto;
import com.cnatii.mom.product.vo.input.PrePlanMeetingPostVo;
import com.cnatii.mom.product.vo.output.CommonOwnerGetVo;
import com.cnatii.mom.product.vo.output.CommonWorkshopGetVo;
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
public interface PrePlanMeetingService {


    /**
     * 创建会议
     *
     * @param addDto 添加dto
     */
    void createMeeting(PrePlanMeetingAddDto addDto);


    /**
     * 更新会议
     *
     * @param modifyDto 修改数据
     */
    void updateMeeting(PrePlanMeetingModifyDto modifyDto);


    /**
     * 保存会议记录列表
     *
     * @param meetingModifyDto 会议修改数据
     */
    void saveNoteList(PrePlanMeetingModifyDto meetingModifyDto);


    /**
     * 分页查询
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link PrePlanMeetingViewDto }>
     */
    PageInfo<PrePlanMeetingViewDto> queryPage(PrePlanMeetingQueryDto queryDto);


    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link PrePlanMeetingViewDto }
     */
    PrePlanMeetingViewDto queryById(String id);


    /**
     * 初始化工段列表
     *
     * @return {@link List }<{@link CommonWorkshopGetVo }>
     */
    List<CommonWorkshopGetVo> initWorkshopList();


    /**
     * 初始化工段责任人列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link CommonOwnerGetVo }>
     */
    List<CommonOwnerGetVo> initWorkshopAccountList(PrePlanMeetingQueryDto queryDto);

    /**
     * 发起会议 (同安)
     * @param addDto
     * @return
     */
    Boolean taCreateMeeting(PrePlanMeetingAddDto addDto);

    /**
     * 编辑会议 (同安)
     * @param modifyDto
     * @return
     */
    Boolean taUpdate(PrePlanMeetingModifyDto modifyDto);

    /**
     * 分页查询产前计划会议表列表 (同安)
     * @param queryPrePlanMeetingDto
     * @return
     */
    PageInfo<PrePlanMeetingViewDto> taQueryPage(PrePlanMeetingQueryDto queryPrePlanMeetingDto);

    /**
     * 会议记录查询(同安)
     * @param queryPrePlanMeetingDto
     * @return
     */
    PrePlanMeetingViewDto queryMeetingMinutes(PrePlanMeetingQueryDto queryPrePlanMeetingDto);

    /**
     * 会议记录保存(同安)
     * @param postPrePlanMeetingVo
     * @return
     */
    Boolean taCreateMeetings(PrePlanMeetingPostVo postPrePlanMeetingVo);

    /**
     * 会议通知(同安)
     * @param postPrePlanMeetingVo
     * @return
     */
    Boolean taMeetingNotice(PrePlanMeetingPostVo postPrePlanMeetingVo);

    /**
     * 查询产前计划会议表详情 (同安)
      * @param id 产前会议主键
     * @return
     */
    PrePlanMeetingViewDto taQueryById(String id);
}
