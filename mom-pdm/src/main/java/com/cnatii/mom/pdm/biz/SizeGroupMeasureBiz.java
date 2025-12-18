package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SizeGroupMeasure;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupMeasureViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸库-关联尺码 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
public interface SizeGroupMeasureBiz extends IService<SizeGroupMeasure> {

    /**
     * 新增款式尺寸库-关联尺码信息
     *
     * @param addSizeGroupMeasureDto 新增款式尺寸库-关联尺码信息
     * @return 新增款式尺寸库-关联尺码信息
     */
    Boolean add(SizeGroupMeasureAddDto addSizeGroupMeasureDto);


    /**
     * 批量新增款式尺寸库-关联尺码信息
     *
     * @param addSizeGroupMeasureDtoList 批量新增款式尺寸库-关联尺码信息
     * @return 批量新增款式尺寸库-关联尺码信息
     */
    Boolean batchAdd(List<SizeGroupMeasureAddDto> addSizeGroupMeasureDtoList);


    /**
     * 更新款式尺寸库-关联尺码信息
     *
     * @param modifySizeGroupMeasureDto 更新款式尺寸库-关联尺码信息
     * @return 更新款式尺寸库-关联尺码信息
     */
    Boolean update(SizeGroupMeasureModifyDto modifySizeGroupMeasureDto);


    /**
     * 删除款式尺寸库-关联尺码信息
     *
     * @param id 款式尺寸库-关联尺码Id
     * @return 删除款式尺寸库-关联尺码信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸库-关联尺码ID查询款式尺寸库-关联尺码信息
     *
     * @param id 款式尺寸库-关联尺码ID
     * @return 根据款式尺寸库-关联尺码ID查询款式尺寸库-关联尺码信息
     */
    SizeGroupMeasure queryById(String id);


    /**
     * 根据条件查询款式尺寸库-关联尺码 信息
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码 信息
     */
    SizeGroupMeasure queryByModel(SizeGroupMeasureQueryDto querySizeGroupMeasureDto);


    /**
     * 查询款式尺寸库-关联尺码列表（不分页）
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码列表
     */
    List<SizeGroupMeasure> queryList(SizeGroupMeasureQueryDto querySizeGroupMeasureDto);


    /**
     * 分页查询款式尺寸库-关联尺码列表
     *
     * @param querySizeGroupMeasureDto 查询款式尺寸库-关联尺码dto
     * @return 款式尺寸库-关联尺码列表
     */
    PageInfo<SizeGroupMeasureViewDto> querySizeGroupMeasurePage(SizeGroupMeasureQueryDto querySizeGroupMeasureDto);

}
