package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreMeetingProductionData;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreMeetingProductionDataAddDto;
import com.cnatii.mom.common.product.dto.modify.PreMeetingProductionDataModifyDto;
import com.cnatii.mom.common.product.dto.query.PreMeetingProductionDataQueryDto;
import com.cnatii.mom.common.product.dto.view.PreMeetingProductionDataViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前会议记录-生产信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
public interface PreMeetingProductionDataBiz extends IService<PreMeetingProductionData> {

    /**
     * 新增产前会议记录-生产信息信息
     *
     * @param addPreMeetingProductionDataDto 新增产前会议记录-生产信息信息
     * @return 新增产前会议记录-生产信息信息
     */
    Boolean add(PreMeetingProductionDataAddDto addPreMeetingProductionDataDto);


    /**
     * 批量新增产前会议记录-生产信息信息
     *
     * @param addPreMeetingProductionDataDtoList 批量新增产前会议记录-生产信息信息
     * @return 批量新增产前会议记录-生产信息信息
     */
    Boolean batchAdd(List<PreMeetingProductionDataAddDto> addPreMeetingProductionDataDtoList);


    /**
     * 更新产前会议记录-生产信息信息
     *
     * @param modifyPreMeetingProductionDataDto 更新产前会议记录-生产信息信息
     * @return 更新产前会议记录-生产信息信息
     */
    Boolean update(PreMeetingProductionDataModifyDto modifyPreMeetingProductionDataDto);


    /**
     * 删除产前会议记录-生产信息信息
     *
     * @param id 产前会议记录-生产信息Id
     * @return 删除产前会议记录-生产信息信息
     */
    Boolean delete(String id);


    /**
     * 根据产前会议记录-生产信息ID查询产前会议记录-生产信息信息
     *
     * @param id 产前会议记录-生产信息ID
     * @return 根据产前会议记录-生产信息ID查询产前会议记录-生产信息信息
     */
    PreMeetingProductionData queryById(String id);


    /**
     * 根据条件查询产前会议记录-生产信息 信息
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息 信息
     */
    PreMeetingProductionData queryByModel(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto);


    /**
     * 查询产前会议记录-生产信息列表（不分页）
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息列表
     */
    List<PreMeetingProductionData> queryList(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto);


    /**
     * 分页查询产前会议记录-生产信息列表
     *
     * @param queryPreMeetingProductionDataDto 查询产前会议记录-生产信息dto
     * @return 产前会议记录-生产信息列表
     */
    PageInfo<PreMeetingProductionDataViewDto> queryPreMeetingProductionDataPage(PreMeetingProductionDataQueryDto queryPreMeetingProductionDataDto);

}
