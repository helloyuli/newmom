package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.TransferEfficiencySpecifyTime;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 转款效率指定时间表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
public interface TransferEfficiencySpecifyTimeBiz extends IService<TransferEfficiencySpecifyTime> {

    /**
     * 新增转款效率指定时间表信息
     *
     * @param addTransferEfficiencySpecifyTimeDto 新增转款效率指定时间表信息
     * @return 新增转款效率指定时间表信息
     */
    Boolean add(TransferEfficiencySpecifyTimeAddDto addTransferEfficiencySpecifyTimeDto);


    /**
     * 批量新增转款效率指定时间表信息
     *
     * @param addTransferEfficiencySpecifyTimeDtoList 批量新增转款效率指定时间表信息
     * @return 批量新增转款效率指定时间表信息
     */
    Boolean batchAdd(List<TransferEfficiencySpecifyTimeAddDto> addTransferEfficiencySpecifyTimeDtoList);


    /**
     * 更新转款效率指定时间表信息
     *
     * @param modifyTransferEfficiencySpecifyTimeDto 更新转款效率指定时间表信息
     * @return 更新转款效率指定时间表信息
     */
    Boolean update(TransferEfficiencySpecifyTimeModifyDto modifyTransferEfficiencySpecifyTimeDto);


    /**
     * 删除转款效率指定时间表信息
     *
     * @param id 转款效率指定时间表Id
     * @return 删除转款效率指定时间表信息
     */
    Boolean delete(String id);


    /**
     * 根据转款效率指定时间表ID查询转款效率指定时间表信息
     *
     * @param id 转款效率指定时间表ID
     * @return 根据转款效率指定时间表ID查询转款效率指定时间表信息
     */
    TransferEfficiencySpecifyTime queryById(String id);


    /**
     * 根据条件查询转款效率指定时间表 信息
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表 信息
     */
    TransferEfficiencySpecifyTime queryByModel(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto);


    /**
     * 查询转款效率指定时间表列表（不分页）
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表列表
     */
    List<TransferEfficiencySpecifyTime> queryList(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto);


    /**
     * 分页查询转款效率指定时间表列表
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询转款效率指定时间表dto
     * @return 转款效率指定时间表列表
     */
    PageInfo<TransferEfficiencySpecifyTimeViewDto> queryTransferEfficiencySpecifyTimePage(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto);

}
