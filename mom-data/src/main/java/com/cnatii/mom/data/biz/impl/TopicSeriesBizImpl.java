package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataTopicSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicSeriesViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.TopicSeriesBiz;
import com.cnatii.mom.data.dao.TopicSeriesDao;
import com.cnatii.mom.data.entity.TopicSeries;
import com.cnatii.mom.data.mapper.TopicSeriesMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 主题系列关联表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class TopicSeriesBizImpl extends ServiceImpl<TopicSeriesDao, TopicSeries> implements TopicSeriesBiz {

    private final TopicSeriesDao dao;

    @Autowired(required = false)
    public TopicSeriesBizImpl(TopicSeriesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增主题系列关联表信息
     *
     * @param addTopicSeriesDto 新增主题系列关联表信息
     * @return 新增主题系列关联表信息
     */
    @Override
    public Boolean add(DataTopicSeriesAddDto addTopicSeriesDto) {
        TopicSeries info = TopicSeriesMapper.INSTANCE.addDto2Entity(addTopicSeriesDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));
        info.setTopicId(StringUtils.defaultString(info.getTopicId()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增主题系列关联表信息
     *
     * @param addTopicSeriesDtoList 批量新增主题系列关联表信息
     * @return 批量新增主题系列关联表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataTopicSeriesAddDto> addTopicSeriesDtoList) {
        List<TopicSeries> infoList = TopicSeriesMapper.INSTANCE.addDtoList2Entity(addTopicSeriesDtoList);

        int size = infoList.size();
        int count = 0;
        for (TopicSeries info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSeriesId(StringUtils.defaultString(info.getSeriesId()));
            info.setTopicId(StringUtils.defaultString(info.getTopicId()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新主题系列关联表信息
     *
     * @param modifyTopicSeriesDto 更新主题系列关联表信息
     * @return 更新主题系列关联表信息
     */
    @Override
    public Boolean update(DataTopicSeriesModifyDto modifyTopicSeriesDto) {
        TopicSeries info = TopicSeriesMapper.INSTANCE.modifyDto2Entity(modifyTopicSeriesDto);


        UpdateWrapper<TopicSeries> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(TopicSeries::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除主题系列关联表信息
     *
     * @param id 主题系列关联表Id
     * @return 删除主题系列关联表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<TopicSeries> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TopicSeries::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询主题系列关联表 信息
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表 信息
     */
    @Override
    public TopicSeries queryByModel(DataTopicSeriesQueryDto queryTopicSeriesDto) {
        QueryWrapper<TopicSeries> queryWrapper = buildQueryWrapper(queryTopicSeriesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据主题系列关联表ID查询主题系列关联表信息
     *
     * @param id 主题系列关联表ID
     * @return 根据主题系列关联表ID查询主题系列关联表信息
     */
    @Override
    public TopicSeries queryById(String id) {
        QueryWrapper<TopicSeries> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TopicSeries::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询主题系列关联表列表（不分页）
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表列表
     */
    @Override
    public List<TopicSeries> queryList(DataTopicSeriesQueryDto queryTopicSeriesDto) {

        // 1、查询主题系列关联表列表信息
        return dao.selectList(buildQueryWrapper(queryTopicSeriesDto));
    }


    /**
     * 分页查询主题系列关联表列表
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 主题系列关联表列表
     */
    @Override
    public PageInfo<DataTopicSeriesViewDto> queryTopicSeriesPage(DataTopicSeriesQueryDto queryTopicSeriesDto) {
        if (queryTopicSeriesDto.getIndex() != null && queryTopicSeriesDto.getSize() != null) {
            PageHelper.startPage(queryTopicSeriesDto.getIndex(), queryTopicSeriesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询主题系列关联表列表信息
        List<TopicSeries> infoList = dao.selectList(buildQueryWrapper(queryTopicSeriesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<TopicSeries> srcPageInfo = new PageInfo<>(infoList);

        return TopicSeriesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询主题系列关联表条件信息
     *
     * @param queryTopicSeriesDto 查询主题系列关联表dto
     * @return 查询主题系列关联表条件
     */
    private QueryWrapper<TopicSeries> buildQueryWrapper(DataTopicSeriesQueryDto queryTopicSeriesDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryTopicSeriesDto);
    }
}
