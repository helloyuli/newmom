package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.DevelopProblem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发问题汇总主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface DevelopProblemBiz extends IService<DevelopProblem> {

    /**
     * 新增开发问题汇总主表信息
     *
     * @param addDevelopProblemDto 新增开发问题汇总主表信息
     * @return 新增开发问题汇总主表信息
     */
    Boolean add(DevelopProblemAddDto addDevelopProblemDto);


    /**
     * 批量新增开发问题汇总主表信息
     *
     * @param addDevelopProblemDtoList 批量新增开发问题汇总主表信息
     * @return 批量新增开发问题汇总主表信息
     */
    Boolean batchAdd(List<DevelopProblemAddDto> addDevelopProblemDtoList);


    /**
     * 更新开发问题汇总主表信息
     *
     * @param modifyDevelopProblemDto 更新开发问题汇总主表信息
     * @return 更新开发问题汇总主表信息
     */
    Boolean update(DevelopProblemModifyDto modifyDevelopProblemDto);


    /**
     * 删除开发问题汇总主表信息
     *
     * @param id 开发问题汇总主表Id
     * @return 删除开发问题汇总主表信息
     */
    Boolean delete(String id);


    /**
     * 根据开发问题汇总主表ID查询开发问题汇总主表信息
     *
     * @param id 开发问题汇总主表ID
     * @return 根据开发问题汇总主表ID查询开发问题汇总主表信息
     */
    DevelopProblem queryById(String id);


    /**
     * 根据条件查询开发问题汇总主表 信息
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表 信息
     */
    DevelopProblem queryByModel(DevelopProblemQueryDto queryDevelopProblemDto);


    /**
     * 查询开发问题汇总主表列表（不分页）
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表列表
     */
    List<DevelopProblem> queryList(DevelopProblemQueryDto queryDevelopProblemDto);


    /**
     * 分页查询开发问题汇总主表列表
     *
     * @param queryDevelopProblemDto 查询开发问题汇总主表dto
     * @return 开发问题汇总主表列表
     */
    PageInfo<DevelopProblemViewDto> queryDevelopProblemPage(DevelopProblemQueryDto queryDevelopProblemDto);

}
