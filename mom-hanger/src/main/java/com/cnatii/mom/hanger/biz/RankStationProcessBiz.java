package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.RankStationProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessViewDto;
import com.cnatii.mom.hanger.entity.RankStationProcess;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位站位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankStationProcessBiz extends IService<RankStationProcess> {

    /**
     * 新增人机排位站位工序表信息
     *
     * @param addRankStationProcessDto 新增人机排位站位工序表信息
     * @return 新增人机排位站位工序表信息
     */
    Boolean add(RankStationProcessAddDto addRankStationProcessDto);


    /**
     * 批量新增人机排位站位工序表信息
     *
     * @param addRankStationProcessDtoList 批量新增人机排位站位工序表信息
     * @return 批量新增人机排位站位工序表信息
     */
    Boolean batchAdd(List<RankStationProcessAddDto> addRankStationProcessDtoList);


    /**
     * 更新人机排位站位工序表信息
     *
     * @param modifyRankStationProcessDto 更新人机排位站位工序表信息
     * @return 更新人机排位站位工序表信息
     */
    Boolean update(RankStationProcessModifyDto modifyRankStationProcessDto);


    /**
     * 删除人机排位站位工序表信息
     *
     * @param id 人机排位站位工序表Id
     * @return 删除人机排位站位工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据人机排位站位工序表ID查询人机排位站位工序表信息
     *
     * @param id 人机排位站位工序表ID
     * @return 根据人机排位站位工序表ID查询人机排位站位工序表信息
     */
    RankStationProcess queryById(String id);


    /**
     * 根据条件查询人机排位站位工序表 信息
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表 信息
     */
    RankStationProcess queryByModel(RankStationProcessQueryDto queryRankStationProcessDto);


    /**
     * 查询人机排位站位工序表列表（不分页）
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表列表
     */
    List<RankStationProcess> queryList(RankStationProcessQueryDto queryRankStationProcessDto);


    /**
     * 分页查询人机排位站位工序表列表
     *
     * @param queryRankStationProcessDto 查询人机排位站位工序表dto
     * @return 人机排位站位工序表列表
     */
    PageInfo<RankStationProcessViewDto> queryRankStationProcessPage(RankStationProcessQueryDto queryRankStationProcessDto);


    /**
     * 查询已经存在站位下的工序信息
     *
     * @param rankId 等级id
     * @return {@link List}<{@link RankStationProcessViewDto}>
     */
    List<RankStationProcessViewDto> queryExistStationProcess(String rankId);
}
