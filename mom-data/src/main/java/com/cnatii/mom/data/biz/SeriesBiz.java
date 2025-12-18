package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.vo.result.SeriesResultDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 系列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface SeriesBiz extends IService<Series> {

    /**
     * 新增系列表信息
     *
     * @param addSeriesDto 新增系列表信息
     * @return 新增系列表信息
     */
    String add(DataSeriesAddDto addSeriesDto);


    /**
     * 批量新增系列表信息
     *
     * @param addSeriesDtoList 批量新增系列表信息
     * @return 批量新增系列表信息
     */
    Boolean batchAdd(List<DataSeriesAddDto> addSeriesDtoList);


    /**
     * 更新系列表信息
     *
     * @param modifySeriesDto 更新系列表信息
     * @return 更新系列表信息
     */
    Boolean update(DataSeriesModifyDto modifySeriesDto);


    /**
     * 删除系列表信息
     *
     * @param id 系列表Id
     * @return 删除系列表信息
     */
    Boolean delete(String id);


    /**
     * 根据系列表ID查询系列表信息
     *
     * @param id 系列表ID
     * @return 根据系列表ID查询系列表信息
     */
    Series queryById(String id);


    /**
     * 根据条件查询系列表 信息
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表 信息
     */
    Series queryByModel(DataSeriesQueryDto querySeriesDto);


    /**
     * 查询系列表列表（不分页）
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表列表
     */
    List<Series> queryList(DataSeriesQueryDto querySeriesDto);


    /**
     * 通过主题主键查询系列列表
     *
     * @param topicIdList 主题id列表
     * @return {@link List}<{@link SeriesResultDto}>
     */
    List<SeriesResultDto> querySeriesByTopicIdList(List<String> topicIdList);

    /**
     * 分页查询系列表列表
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表列表
     */
    PageInfo<DataSeriesViewDto> querySeriesPage(DataSeriesQueryDto querySeriesDto);

}
