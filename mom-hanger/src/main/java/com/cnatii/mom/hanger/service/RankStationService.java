package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.github.pagehelper.PageInfo;
import com.cnatii.mom.hanger.vo.output.RankStationByProcessFlowGetVo;

import java.util.List;

/**
 * <p>
 * 人机排位站位表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankStationService {


    /**
     * 查询人机排位站位表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankStationViewDto}>
     */
    List<RankStationViewDto> queryList(RankStationQueryDto queryDto);

    /**
     * 分页查询人机排位站位列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link RankStationViewDto}>
     */
    PageInfo<RankStationViewDto> queryPage(RankStationQueryDto queryDto);


    /**
     * 人机排位站位新增工序
     *
     * @param rankStationModifyDto 秩站修改dto
     * @return {@link Boolean}
     */
    Boolean addProcess(RankStationModifyDto rankStationModifyDto);


    /**
     * 修改站位信息
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyStation(RankStationModifyDto modifyDto);


    /**
     * 复制站位
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean copyStation(RankStationModifyDto modifyDto);


    /**
     * 修改站位状态
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyStationStatus(RankStationModifyDto modifyDto);


    /**
     * 添加跨线站位
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean addSpanStation(RankStationAddDto addDto);

    /**
     * 检查站位停用前，站位下的工序是否是唯一工序
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    String checkStationStatus(RankStationQueryDto queryDto);

    List<RankStationByProcessFlowGetVo> rankStationView(String rankId);

    /**
     * 修复人机排位站位下关联字段的历史数据
     *
     * @return {@link Boolean}
     */
    Boolean fixData(RankStationQueryDto rankStationQueryDto);
}
