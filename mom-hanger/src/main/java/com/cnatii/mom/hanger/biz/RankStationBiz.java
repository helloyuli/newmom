package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.RankStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationViewDto;
import com.cnatii.mom.hanger.entity.RankStation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位站位表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankStationBiz extends IService<RankStation> {

    /**
     * 新增人机排位站位表信息
     *
     * @param addRankStationDto 新增人机排位站位表信息
     * @return 新增人机排位站位表信息
     */
    Boolean add(RankStationAddDto addRankStationDto);


    /**
     * 批量新增人机排位站位表信息
     *
     * @param addRankStationDtoList 批量新增人机排位站位表信息
     * @return 批量新增人机排位站位表信息
     */
    Boolean batchAdd(List<RankStationAddDto> addRankStationDtoList);


    /**
     * 更新人机排位站位表信息
     *
     * @param modifyRankStationDto 更新人机排位站位表信息
     * @return 更新人机排位站位表信息
     */
    Boolean update(RankStationModifyDto modifyRankStationDto);


    /**
     * 删除人机排位站位表信息
     *
     * @param id 人机排位站位表Id
     * @return 删除人机排位站位表信息
     */
    Boolean delete(String id);


    /**
     * 根据人机排位站位表ID查询人机排位站位表信息
     *
     * @param id 人机排位站位表ID
     * @return 根据人机排位站位表ID查询人机排位站位表信息
     */
    RankStation queryById(String id);


    /**
     * 根据条件查询人机排位站位表 信息
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表 信息
     */
    RankStation queryByModel(RankStationQueryDto queryRankStationDto);


    /**
     * 查询人机排位站位表列表（不分页）
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表列表
     */
    List<RankStation> queryList(RankStationQueryDto queryRankStationDto);


    /**
     * 分页查询人机排位站位表列表
     *
     * @param queryRankStationDto 查询人机排位站位表dto
     * @return 人机排位站位表列表
     */
    PageInfo<RankStationViewDto> queryRankStationPage(RankStationQueryDto queryRankStationDto);

    /**
     * 内连接查询
     *
     * @param rankId 排位ID
     * @param articleNo 货号
     * @param stationId 站位ID
     * @return
     */
    RankStation innerJoinQuery(String rankId, String articleNo, String stationId);
}
