package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.entity.Rank;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankBiz extends IService<Rank> {

    /**
     * 新增人机排位主表信息
     *
     * @param addRankDto 新增人机排位主表信息
     * @return 新增人机排位主表信息
     */
    Boolean add(RankAddDto addRankDto);


    /**
     * 批量新增人机排位主表信息
     *
     * @param addRankDtoList 批量新增人机排位主表信息
     * @return 批量新增人机排位主表信息
     */
    List<Rank> batchAdd(List<RankAddDto> addRankDtoList);


    /**
     * 更新人机排位主表信息
     *
     * @param modifyRankDto 更新人机排位主表信息
     * @return 更新人机排位主表信息
     */
    Boolean update(RankModifyDto modifyRankDto);


    /**
     * 删除人机排位主表信息
     *
     * @param id 人机排位主表Id
     * @return 删除人机排位主表信息
     */
    Boolean delete(String id);


    /**
     * 根据人机排位主表ID查询人机排位主表信息
     *
     * @param id 人机排位主表ID
     * @return 根据人机排位主表ID查询人机排位主表信息
     */
    Rank queryById(String id);


    /**
     * 根据条件查询人机排位主表 信息
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表 信息
     */
    Rank queryByModel(RankQueryDto queryRankDto);


    /**
     * 查询人机排位主表列表（不分页）
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表列表
     */
    List<Rank> queryList(RankQueryDto queryRankDto);


    /**
     * 分页查询人机排位主表列表
     *
     * @param queryRankDto 查询人机排位主表dto
     * @return 人机排位主表列表
     */
    PageInfo<RankViewDto> queryRankPage(RankQueryDto queryRankDto);

}
