package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HangerWorktionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerWorktionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerWorktionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerWorktionViewDto;
import com.cnatii.mom.hanger.entity.Worktion;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂工位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
public interface WorktionBiz extends IService<Worktion> {

    /**
     * 新增吊挂工位管理信息
     *
     * @param addWorktionDto 新增吊挂工位管理信息
     * @return 新增吊挂工位管理信息
     */
    Boolean add(HangerWorktionAddDto addWorktionDto);


    /**
     * 批量新增吊挂工位管理信息
     *
     * @param addWorktionDtoList 批量新增吊挂工位管理信息
     * @return 批量新增吊挂工位管理信息
     */
    Boolean batchAdd(List<HangerWorktionAddDto> addWorktionDtoList);


    /**
     * 更新吊挂工位管理信息
     *
     * @param modifyWorktionDto 更新吊挂工位管理信息
     * @return 更新吊挂工位管理信息
     */
    Boolean update(HangerWorktionModifyDto modifyWorktionDto);


    /**
     * 删除吊挂工位管理信息
     *
     * @param id 吊挂工位管理Id
     * @return 删除吊挂工位管理信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂工位管理ID查询吊挂工位管理信息
     *
     * @param id 吊挂工位管理ID
     * @return 根据吊挂工位管理ID查询吊挂工位管理信息
     */
    Worktion queryById(String id);


    /**
     * 根据条件查询吊挂工位管理 信息
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理 信息
     */
    Worktion queryByModel(HangerWorktionQueryDto queryWorktionDto);


    /**
     * 查询吊挂工位管理列表（不分页）
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理列表
     */
    List<Worktion> queryList(HangerWorktionQueryDto queryWorktionDto);


    /**
     * 分页查询吊挂工位管理列表
     *
     * @param queryWorktionDto 查询吊挂工位管理dto
     * @return 吊挂工位管理列表
     */
    PageInfo<HangerWorktionViewDto> queryWorktionPage(HangerWorktionQueryDto queryWorktionDto);

}
