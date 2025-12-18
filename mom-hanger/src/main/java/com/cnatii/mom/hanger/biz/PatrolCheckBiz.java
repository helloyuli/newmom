package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.PatrolCheckAddDto;
import com.cnatii.mom.common.hanger.dto.modify.PatrolCheckModifyDto;
import com.cnatii.mom.common.hanger.dto.query.PatrolCheckQueryDto;
import com.cnatii.mom.common.hanger.dto.view.PatrolCheckViewDto;
import com.cnatii.mom.hanger.entity.PatrolCheck;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
public interface PatrolCheckBiz extends IService<PatrolCheck> {

    /**
     * 新增信息
     *
     * @param addPatrolCheckDto 新增信息
     * @return 新增信息
     */
    PatrolCheck add(PatrolCheckAddDto addPatrolCheckDto);


    /**
     * 批量新增信息
     *
     * @param addPatrolCheckDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<PatrolCheckAddDto> addPatrolCheckDtoList);


    /**
     * 更新信息
     *
     * @param modifyPatrolCheckDto 更新信息
     * @return 更新信息
     */
    Boolean update(PatrolCheckModifyDto modifyPatrolCheckDto);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    PatrolCheck queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 信息
     */
    PatrolCheck queryByModel(PatrolCheckQueryDto queryPatrolCheckDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 列表
     */
    List<PatrolCheck> queryList(PatrolCheckQueryDto queryPatrolCheckDto);


    /**
     * 分页查询列表
     *
     * @param queryPatrolCheckDto 查询dto
     * @return 列表
     */
    PageInfo<PatrolCheckViewDto> queryPatrolCheckPage(PatrolCheckQueryDto queryPatrolCheckDto);

}
