package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataUnitAddDto;
import com.cnatii.mom.common.data.dto.modify.DataUnitModifyDto;
import com.cnatii.mom.common.data.dto.query.DataUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.DataUnitViewDto;
import com.cnatii.mom.data.entity.Unit;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 计量单位 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface UnitBiz extends IService<Unit> {

    /**
     * 新增计量单位信息
     *
     * @param addUnitDto 新增计量单位信息
     * @return 新增计量单位信息
     */
    String add(DataUnitAddDto addUnitDto);


    /**
     * 批量新增计量单位信息
     *
     * @param addUnitDtoList 批量新增计量单位信息
     * @return 批量新增计量单位信息
     */
    Boolean batchAdd(List<DataUnitAddDto> addUnitDtoList);


    /**
     * 更新计量单位信息
     *
     * @param modifyUnitDto 更新计量单位信息
     * @return 更新计量单位信息
     */
    Boolean update(DataUnitModifyDto modifyUnitDto);


    /**
     * 删除计量单位信息
     *
     * @param id 计量单位Id
     * @return 删除计量单位信息
     */
    Boolean delete(String id);


    /**
     * 根据计量单位ID查询计量单位信息
     *
     * @param id 计量单位ID
     * @return 根据计量单位ID查询计量单位信息
     */
    Unit queryById(String id);


    /**
     * 根据条件查询计量单位 信息
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位 信息
     */
    Unit queryByModel(DataUnitQueryDto queryUnitDto);


    /**
     * 查询计量单位列表（不分页）
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位列表
     */
    List<Unit> queryList(DataUnitQueryDto queryUnitDto);


    /**
     * 分页查询计量单位列表
     *
     * @param queryUnitDto 查询计量单位dto
     * @return 计量单位列表
     */
    PageInfo<DataUnitViewDto> queryUnitPage(DataUnitQueryDto queryUnitDto);

}
