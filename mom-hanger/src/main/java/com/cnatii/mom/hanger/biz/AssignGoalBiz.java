package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.AssignGoalAddDto;
import com.cnatii.mom.common.hanger.dto.modify.AssignGoalModifyDto;
import com.cnatii.mom.common.hanger.dto.query.AssignGoalQueryDto;
import com.cnatii.mom.common.hanger.dto.view.AssignGoalViewDto;
import com.cnatii.mom.hanger.entity.AssignGoal;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂指定打站记录表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
public interface AssignGoalBiz extends IService<AssignGoal> {

    /**
     * 新增吊挂指定打站记录表信息
     *
     * @param addAssignGoalDto 新增吊挂指定打站记录表信息
     * @return 新增吊挂指定打站记录表信息
     */
    Boolean add(AssignGoalAddDto addAssignGoalDto);


    /**
     * 批量新增吊挂指定打站记录表信息
     *
     * @param addAssignGoalDtoList 批量新增吊挂指定打站记录表信息
     * @return 批量新增吊挂指定打站记录表信息
     */
    Boolean batchAdd(List<AssignGoalAddDto> addAssignGoalDtoList);


    /**
     * 更新吊挂指定打站记录表信息
     *
     * @param modifyAssignGoalDto 更新吊挂指定打站记录表信息
     * @return 更新吊挂指定打站记录表信息
     */
    Boolean update(AssignGoalModifyDto modifyAssignGoalDto);


    /**
     * 删除吊挂指定打站记录表信息
     *
     * @param id 吊挂指定打站记录表Id
     * @return 删除吊挂指定打站记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂指定打站记录表ID查询吊挂指定打站记录表信息
     *
     * @param id 吊挂指定打站记录表ID
     * @return 根据吊挂指定打站记录表ID查询吊挂指定打站记录表信息
     */
    AssignGoal queryById(String id);


    /**
     * 根据条件查询吊挂指定打站记录表 信息
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表 信息
     */
    AssignGoal queryByModel(AssignGoalQueryDto queryAssignGoalDto);


    /**
     * 查询吊挂指定打站记录表列表（不分页）
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表列表
     */
    List<AssignGoal> queryList(AssignGoalQueryDto queryAssignGoalDto);


    /**
     * 分页查询吊挂指定打站记录表列表
     *
     * @param queryAssignGoalDto 查询吊挂指定打站记录表dto
     * @return 吊挂指定打站记录表列表
     */
    PageInfo<AssignGoalViewDto> queryAssignGoalPage(AssignGoalQueryDto queryAssignGoalDto);

}
