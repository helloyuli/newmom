package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.MatingDeliverMeasures;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverMeasuresModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverMeasuresQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverMeasuresViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套交接尺码配套数表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
public interface MatingDeliverMeasuresBiz extends IService<MatingDeliverMeasures> {

    /**
     * 新增配套交接尺码配套数表信息
     *
     * @param addMatingDeliverMeasuresDto 新增配套交接尺码配套数表信息
     * @return 新增配套交接尺码配套数表信息
     */
    Boolean add(MatingDeliverMeasuresAddDto addMatingDeliverMeasuresDto);


    /**
     * 批量新增配套交接尺码配套数表信息
     *
     * @param addMatingDeliverMeasuresDtoList 批量新增配套交接尺码配套数表信息
     * @return 批量新增配套交接尺码配套数表信息
     */
    Boolean batchAdd(List<MatingDeliverMeasuresAddDto> addMatingDeliverMeasuresDtoList);


    /**
     * 更新配套交接尺码配套数表信息
     *
     * @param modifyMatingDeliverMeasuresDto 更新配套交接尺码配套数表信息
     * @return 更新配套交接尺码配套数表信息
     */
    Boolean update(MatingDeliverMeasuresModifyDto modifyMatingDeliverMeasuresDto);


    /**
     * 删除配套交接尺码配套数表信息
     *
     * @param id 配套交接尺码配套数表Id
     * @return 删除配套交接尺码配套数表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套交接尺码配套数表ID查询配套交接尺码配套数表信息
     *
     * @param id 配套交接尺码配套数表ID
     * @return 根据配套交接尺码配套数表ID查询配套交接尺码配套数表信息
     */
    MatingDeliverMeasures queryById(String id);


    /**
     * 根据条件查询配套交接尺码配套数表 信息
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表 信息
     */
    MatingDeliverMeasures queryByModel(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto);


    /**
     * 查询配套交接尺码配套数表列表（不分页）
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表列表
     */
    List<MatingDeliverMeasures> queryList(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto);


    /**
     * 分页查询配套交接尺码配套数表列表
     *
     * @param queryMatingDeliverMeasuresDto 查询配套交接尺码配套数表dto
     * @return 配套交接尺码配套数表列表
     */
    PageInfo<MatingDeliverMeasuresViewDto> queryMatingDeliverMeasuresPage(MatingDeliverMeasuresQueryDto queryMatingDeliverMeasuresDto);

}
