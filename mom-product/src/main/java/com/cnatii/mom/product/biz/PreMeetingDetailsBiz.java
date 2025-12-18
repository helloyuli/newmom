package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreMeetingDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreMeetingDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前会议记录-会议记录明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreMeetingDetailsBiz extends IService<PreMeetingDetails> {

    /**
     * 新增产前会议记录-会议记录明细信息
     *
     * @param addPreMeetingDetailsDto 新增产前会议记录-会议记录明细信息
     * @return 新增产前会议记录-会议记录明细信息
     */
    Boolean add(PreMeetingDetailsAddDto addPreMeetingDetailsDto);


    /**
     * 批量新增产前会议记录-会议记录明细信息
     *
     * @param addPreMeetingDetailsDtoList 批量新增产前会议记录-会议记录明细信息
     * @return 批量新增产前会议记录-会议记录明细信息
     */
    Boolean batchAdd(List<PreMeetingDetailsAddDto> addPreMeetingDetailsDtoList);


    /**
     * 更新产前会议记录-会议记录明细信息
     *
     * @param modifyPreMeetingDetailsDto 更新产前会议记录-会议记录明细信息
     * @return 更新产前会议记录-会议记录明细信息
     */
    Boolean update(PreMeetingDetailsModifyDto modifyPreMeetingDetailsDto);


    /**
     * 删除产前会议记录-会议记录明细信息
     *
     * @param id 产前会议记录-会议记录明细Id
     * @return 删除产前会议记录-会议记录明细信息
     */
    Boolean delete(String id);


    /**
     * 根据产前会议记录-会议记录明细ID查询产前会议记录-会议记录明细信息
     *
     * @param id 产前会议记录-会议记录明细ID
     * @return 根据产前会议记录-会议记录明细ID查询产前会议记录-会议记录明细信息
     */
    PreMeetingDetails queryById(String id);


    /**
     * 根据条件查询产前会议记录-会议记录明细 信息
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细 信息
     */
    PreMeetingDetails queryByModel(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto);


    /**
     * 查询产前会议记录-会议记录明细列表（不分页）
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细列表
     */
    List<PreMeetingDetails> queryList(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto);


    /**
     * 分页查询产前会议记录-会议记录明细列表
     *
     * @param queryPreMeetingDetailsDto 查询产前会议记录-会议记录明细dto
     * @return 产前会议记录-会议记录明细列表
     */
    PageInfo<PreMeetingDetailsViewDto> queryPreMeetingDetailsPage(PreMeetingDetailsQueryDto queryPreMeetingDetailsDto);

}
