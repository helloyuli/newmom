package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataTopicSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicSeriesViewDto;
import com.cnatii.mom.data.entity.TopicSeries;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 主题系列关联表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
public interface TopicSeriesBiz extends IService<TopicSeries> {

    /**
     * 新增主题系列关联表信息
     *
     * @param addTopicSeriesDto 新增主题系列关联表信息
     * @return 新增主题系列关联表信息
     */
    Boolean add(DataTopicSeriesAddDto addTopicSeriesDto);


    /**
     * 批量新增主题系列关联表信息
     *
     * @param addTopicSeriesDtoList 批量新增主题系列关联表信息
     * @return 批量新增主题系列关联表信息
     */
    Boolean batchAdd(List<DataTopicSeriesAddDto> addTopicSeriesDtoList);


    /**
     * 更新主题系列关联表信息
     *
     * @param modifyTopicSeriesDto 更新主题系列关联表信息
     * @return 更新主题系列关联表信息
     */
    Boolean update(DataTopicSeriesModifyDto modifyTopicSeriesDto);


    /**
     * 删除主题系列关联表信息
     *
     * @param id 主题系列关联表Id
     * @return 删除主题系列关联表信息
     */
    Boolean delete(String id);


    /**
     * 根据主题系列关联表ID查询主题系列关联表信息
     *
     * @param id 主题系列关联表ID
     * @return 根据主题系列关联表ID查询主题系列关联表信息
     */
    TopicSeries queryById(String id);


    /**
     * 根据条件查询主题系列关联表 信息
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表 信息
     */
    TopicSeries queryByModel(DataTopicSeriesQueryDto queryTopicSeriesDto);


    /**
     * 查询主题系列关联表列表（不分页）
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表列表
     */
    List<TopicSeries> queryList(DataTopicSeriesQueryDto queryTopicSeriesDto);


    /**
     * 分页查询主题系列关联表列表
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表列表
     */
    PageInfo<DataTopicSeriesViewDto> queryTopicSeriesPage(DataTopicSeriesQueryDto queryTopicSeriesDto);

}
