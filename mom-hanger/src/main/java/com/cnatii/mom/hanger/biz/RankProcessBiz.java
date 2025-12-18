package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.RankProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankProcessBiz extends IService<RankProcess> {

    /**
     * 新增人机排位工序表信息
     *
     * @param addRankProcessDto 新增人机排位工序表信息
     * @return 新增人机排位工序表信息
     */
    Boolean add(RankProcessAddDto addRankProcessDto);


    /**
     * 批量新增人机排位工序表信息
     *
     * @param addRankProcessDtoList 批量新增人机排位工序表信息
     * @return 批量新增人机排位工序表信息
     */
    Boolean batchAdd(List<RankProcessAddDto> addRankProcessDtoList);


    /**
     * 更新人机排位工序表信息
     *
     * @param modifyRankProcessDto 更新人机排位工序表信息
     * @return 更新人机排位工序表信息
     */
    Boolean update(RankProcessModifyDto modifyRankProcessDto);


    /**
     * 删除人机排位工序表信息
     *
     * @param id 人机排位工序表Id
     * @return 删除人机排位工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据人机排位工序表ID查询人机排位工序表信息
     *
     * @param id 人机排位工序表ID
     * @return 根据人机排位工序表ID查询人机排位工序表信息
     */
    RankProcess queryById(String id);


    /**
     * 根据条件查询人机排位工序表 信息
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表 信息
     */
    RankProcess queryByModel(RankProcessQueryDto queryRankProcessDto);


    /**
     * 查询人机排位工序表列表（不分页）
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表列表
     */
    List<RankProcess> queryList(RankProcessQueryDto queryRankProcessDto);


    /**
     * 分页查询人机排位工序表列表
     *
     * @param queryRankProcessDto 查询人机排位工序表dto
     * @return 人机排位工序表列表
     */
    PageInfo<RankProcessViewDto> queryRankProcessPage(RankProcessQueryDto queryRankProcessDto);

}
