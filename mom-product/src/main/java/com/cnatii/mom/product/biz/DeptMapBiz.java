package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.dto.add.DeptMapAddDto;
import com.cnatii.mom.product.dto.modify.DeptMapModifyDto;
import com.cnatii.mom.product.dto.query.DeptMapQueryDto;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import com.cnatii.mom.product.entity.DeptMap;
import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
public interface DeptMapBiz extends IService<DeptMap> {

    /**
     * 新增信息
     *
     * @param addDeptMapDto 新增信息
     * @return 新增信息
     */
    Boolean add(DeptMapAddDto addDeptMapDto);


    /**
     * 批量新增信息
     *
     * @param addDeptMapDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<DeptMapAddDto> addDeptMapDtoList);


    /**
     * 更新信息
     *
     * @param modifyDeptMapDto 更新信息
     * @return 更新信息
     */
    Boolean update(DeptMapModifyDto modifyDeptMapDto);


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
    DeptMap queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryDeptMapDto 查询dto
     * @return 信息
     */
    DeptMap queryByModel(DeptMapQueryDto queryDeptMapDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryDeptMapDto 查询dto
     * @return 列表
     */
    List<DeptMap> queryList(DeptMapQueryDto queryDeptMapDto);


    /**
     * 分页查询列表
     *
     * @param queryDeptMapDto 查询dto
     * @return 列表
     */
    PageInfo<DeptMapViewDto> queryDeptMapPage(DeptMapQueryDto queryDeptMapDto);

}
