package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamPersonAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamPersonModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 班组人员表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WorkTeamPersonBiz extends IService<WorkTeamPerson> {

    /**
     * 新增班组人员表信息
     *
     * @param addWorkTeamPersonDto 新增班组人员表信息
     * @return 新增班组人员表信息
     */
    Boolean add(WorkTeamPersonAddDto addWorkTeamPersonDto);


    /**
     * 批量新增班组人员表信息
     *
     * @param addWorkTeamPersonDtoList 批量新增班组人员表信息
     * @return 批量新增班组人员表信息
     */
    Boolean batchAdd(List<WorkTeamPersonAddDto> addWorkTeamPersonDtoList);


    /**
     * 更新班组人员表信息
     *
     * @param modifyWorkTeamPersonDto 更新班组人员表信息
     * @return 更新班组人员表信息
     */
    Boolean update(WorkTeamPersonModifyDto modifyWorkTeamPersonDto);


    /**
     * 删除班组人员表信息
     *
     * @param id 班组人员表Id
     * @return 删除班组人员表信息
     */
    Boolean delete(String id);


    /**
     * 根据班组人员表ID查询班组人员表信息
     *
     * @param id 班组人员表ID
     * @return 根据班组人员表ID查询班组人员表信息
     */
    WorkTeamPerson queryById(String id);


    /**
     * 根据条件查询班组人员表 信息
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表 信息
     */
    WorkTeamPerson queryByModel(WorkTeamPersonQueryDto queryWorkTeamPersonDto);


    /**
     * 查询班组人员表列表（不分页）
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表列表
     */
    List<WorkTeamPerson> queryList(WorkTeamPersonQueryDto queryWorkTeamPersonDto);


    /**
     * 分页查询班组人员表列表
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表列表
     */
    PageInfo<WorkTeamPersonViewDto> queryWorkTeamPersonPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto);


    /**
     * 查询班组人员表列表（分页）
     *
     * @param queryWorkTeamPersonDto 查询班组人员表dto
     * @return 班组人员表列表
     */
    PageInfo<WorkTeamPersonViewDto> queryCorrelationPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto);
}
