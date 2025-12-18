package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.product.entity.TeamPositioning;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.TeamPositioningAddDto;
import com.cnatii.mom.common.product.dto.modify.TeamPositioningModifyDto;
import com.cnatii.mom.common.product.dto.query.TeamPositioningQueryDto;
import com.cnatii.mom.common.product.dto.view.TeamPositioningViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 班组定位 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface TeamPositioningBiz extends IService<TeamPositioning> {

    /**
     * 新增班组定位信息
     *
     * @param addTeamPositioningDto 新增班组定位信息
     * @return 新增班组定位信息
     */
    Boolean add(TeamPositioningAddDto addTeamPositioningDto);


    /**
     * 批量新增班组定位信息
     *
     * @param addTeamPositioningDtoList 批量新增班组定位信息
     * @return 批量新增班组定位信息
     */
    Boolean batchAdd(List<TeamPositioningAddDto> addTeamPositioningDtoList);


    /**
     * 更新班组定位信息
     *
     * @param modifyTeamPositioningDto 更新班组定位信息
     * @return 更新班组定位信息
     */
    Boolean update(TeamPositioningModifyDto modifyTeamPositioningDto);


    /**
     * 删除班组定位信息
     *
     * @param id 班组定位Id
     * @return 删除班组定位信息
     */
    Boolean delete(String id);


    /**
     * 根据班组定位ID查询班组定位信息
     *
     * @param id 班组定位ID
     * @return 根据班组定位ID查询班组定位信息
     */
    TeamPositioning queryById(String id);


    /**
     * 根据条件查询班组定位 信息
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位 信息
     */
    TeamPositioning queryByModel(TeamPositioningQueryDto queryTeamPositioningDto);


    /**
     * 查询班组定位列表（不分页）
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位列表
     */
    List<TeamPositioning> queryList(TeamPositioningQueryDto queryTeamPositioningDto);


    /**
     * 分页查询班组定位列表
     *
     * @param queryTeamPositioningDto 查询班组定位dto
     * @return 班组定位列表
     */
    PageInfo<TeamPositioningViewDto> queryTeamPositioningPage(TeamPositioningQueryDto queryTeamPositioningDto);


    List<TeamPositioning> queryByWrapper(QueryWrapper<TeamPositioning> dateQueryWrapper);
}
