package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 系列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface SeriesService {

    /**
     * 同步数据
     *
     * @param list
     * @return
     */
    Boolean addOrUpdate(List<DataSeriesAddDto> list);

    /**
     * 新增系列
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertSeries(DataSeriesAddDto addDto);


    /**
     * 更新系列
     *
     * @param dataSeriesModifyDto 系列修改dto
     * @return {@link Boolean}
     */
    Boolean updateSeries(DataSeriesModifyDto dataSeriesModifyDto);


    /**
     * 通过主键删除系列以及和系列关联的品牌
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean deleteSeries(String id);


    /**
     * 通过主键查询系列信息
     *
     * @param id id
     * @return {@link DataSeriesViewDto}
     */
    @GetMapping(value = "/queryById")
    DataSeriesViewDto querySeriesById(@RequestParam("id") String id);

    /**
     * 分页查询系列信息
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataSeriesViewDto}>
     */
    PageInfo<DataSeriesViewDto> querySeriesPage(DataSeriesQueryDto queryDto);

    /**
     * 查询系列信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSeriesViewDto}>
     */
    List<DataSeriesViewDto> querySeriesList(DataSeriesQueryDto queryDto);

    /**
     * 根据条件查询系列信息
     *
     * @param queryDto 查询dto
     * @return 系列详情
     */
    DataSeriesViewDto queryByModel(DataSeriesQueryDto queryDto);
}
