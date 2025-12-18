package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.WorkTeam;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 班组管理表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WorkTeamBiz extends IService<WorkTeam> {

    /**
     * 新增班组管理表信息
     *
     * @param addWorkTeamDto 新增班组管理表信息
     * @return 新增班组管理表信息
     */
    Boolean add(WorkTeamAddDto addWorkTeamDto);


    /**
     * 批量新增班组管理表信息
     *
     * @param addWorkTeamDtoList 批量新增班组管理表信息
     * @return 批量新增班组管理表信息
     */
    Boolean batchAdd(List<WorkTeamAddDto> addWorkTeamDtoList);


    /**
     * 更新班组管理表信息
     *
     * @param modifyWorkTeamDto 更新班组管理表信息
     * @return 更新班组管理表信息
     */
    Boolean update(WorkTeamModifyDto modifyWorkTeamDto);


    /**
     * 删除班组管理表信息
     *
     * @param id 班组管理表Id
     * @return 删除班组管理表信息
     */
    Boolean delete(String id);


    /**
     * 根据班组管理表ID查询班组管理表信息
     *
     * @param id 班组管理表ID
     * @return 根据班组管理表ID查询班组管理表信息
     */
    WorkTeam queryById(String id);


    /**
     * 根据条件查询班组管理表 信息
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表 信息
     */
    WorkTeam queryByModel(WorkTeamQueryDto queryWorkTeamDto);


    /**
     * 查询班组管理表列表（不分页）
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表列表
     */
    List<WorkTeam> queryList(WorkTeamQueryDto queryWorkTeamDto);


    /**
     * 分页查询班组管理表列表
     *
     * @param queryWorkTeamDto 查询班组管理表dto
     * @return 班组管理表列表
     */
    PageInfo<WorkTeamViewDto> queryWorkTeamPage(WorkTeamQueryDto queryWorkTeamDto);

    int totoalCount();
}
