package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.DevelopProblemItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发问题汇总明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface DevelopProblemItemBiz extends IService<DevelopProblemItem> {

    /**
     * 新增开发问题汇总明细表信息
     *
     * @param addDevelopProblemItemDto 新增开发问题汇总明细表信息
     * @return 新增开发问题汇总明细表信息
     */
    Boolean add(DevelopProblemItemAddDto addDevelopProblemItemDto);


    /**
     * 批量新增开发问题汇总明细表信息
     *
     * @param addDevelopProblemItemDtoList 批量新增开发问题汇总明细表信息
     * @return 批量新增开发问题汇总明细表信息
     */
    Boolean batchAdd(List<DevelopProblemItemAddDto> addDevelopProblemItemDtoList);


    /**
     * 更新开发问题汇总明细表信息
     *
     * @param modifyDevelopProblemItemDto 更新开发问题汇总明细表信息
     * @return 更新开发问题汇总明细表信息
     */
    Boolean update(DevelopProblemItemModifyDto modifyDevelopProblemItemDto);


    /**
     * 删除开发问题汇总明细表信息
     *
     * @param id 开发问题汇总明细表Id
     * @return 删除开发问题汇总明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据开发问题汇总明细表ID查询开发问题汇总明细表信息
     *
     * @param id 开发问题汇总明细表ID
     * @return 根据开发问题汇总明细表ID查询开发问题汇总明细表信息
     */
    DevelopProblemItem queryById(String id);


    /**
     * 根据条件查询开发问题汇总明细表 信息
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表 信息
     */
    DevelopProblemItem queryByModel(DevelopProblemItemQueryDto queryDevelopProblemItemDto);


    /**
     * 查询开发问题汇总明细表列表（不分页）
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表列表
     */
    List<DevelopProblemItem> queryList(DevelopProblemItemQueryDto queryDevelopProblemItemDto);

    /**
     * 查询开发问题汇总明细表列表多表联查
     */
    List<DevelopProblemItemViewDto> queryItemList(DevelopProblemItemQueryDto queryDevelopProblemItemDto);


    /**
     * 分页查询开发问题汇总明细表列表
     *
     * @param queryDevelopProblemItemDto 查询开发问题汇总明细表dto
     * @return 开发问题汇总明细表列表
     */
    PageInfo<DevelopProblemItemViewDto> queryDevelopProblemItemPage(DevelopProblemItemQueryDto queryDevelopProblemItemDto);

}
