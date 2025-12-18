package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.SeriesBiz;
import com.cnatii.mom.data.dao.SeriesDao;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.mapper.SeriesMapper;
import com.cnatii.mom.data.vo.result.SeriesResultDto;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 系列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class SeriesBizImpl extends ServiceImpl<SeriesDao, Series> implements SeriesBiz {

    private final SeriesDao dao;

    @Autowired(required = false)
    public SeriesBizImpl(SeriesDao dao) {
        this.dao = dao;
    }


    /**
     * 新增系列表信息
     *
     * @param addSeriesDto 新增系列表信息
     * @return 新增系列表信息
     */
    @Override
    public String add(DataSeriesAddDto addSeriesDto) {
        Series info = SeriesMapper.INSTANCE.addDto2Entity(addSeriesDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setCode(StringUtils.defaultString(info.getCode()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSource(StringUtils.defaultString(info.getSource()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增系列表信息
     *
     * @param addSeriesDtoList 批量新增系列表信息
     * @return 批量新增系列表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataSeriesAddDto> addSeriesDtoList) {
        List<Series> infoList = SeriesMapper.INSTANCE.addDtoList2Entity(addSeriesDtoList);

        int size = infoList.size();
        int count = 0;
        for (Series info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setCode(StringUtils.defaultString(info.getCode()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSource(StringUtils.defaultString(info.getSource()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新系列表信息
     *
     * @param modifySeriesDto 更新系列表信息
     * @return 更新系列表信息
     */
    @Override
    public Boolean update(DataSeriesModifyDto modifySeriesDto) {
        Series info = SeriesMapper.INSTANCE.modifyDto2Entity(modifySeriesDto);

        UpdateWrapper<Series> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Series::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除系列表信息
     *
     * @param id 系列表Id
     * @return 删除系列表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Series> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Series::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询系列表 信息
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表 信息
     */
    @Override
    public Series queryByModel(DataSeriesQueryDto querySeriesDto) {
        QueryWrapper<Series> queryWrapper = buildQueryWrapper(querySeriesDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据系列表ID查询系列表信息
     *
     * @param id 系列表ID
     * @return 根据系列表ID查询系列表信息
     */
    @Override
    public Series queryById(String id) {
        QueryWrapper<Series> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Series::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询系列表列表（不分页）
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表列表
     */
    @Override
    public List<Series> queryList(DataSeriesQueryDto querySeriesDto) {
        // 1、查询系列表列表信息
        return dao.selectList(buildQueryWrapper(querySeriesDto));
    }

    /**
     * 通过主题主键查询系列列表    实现方法
     *
     * @param topicIdList 主题id列表
     * @return {@link List}<{@link SeriesResultDto}>
     */
    @Override
    public List<SeriesResultDto> querySeriesByTopicIdList(List<String> topicIdList) {
        return dao.querySeriesByTopicIdList(topicIdList);
    }


    /**
     * 分页查询系列表列表
     *
     * @param querySeriesDto 查询系列表dto
     * @return 系列表列表
     */
    @Override
    public PageInfo<DataSeriesViewDto> querySeriesPage(DataSeriesQueryDto querySeriesDto) {
        if (querySeriesDto.getIndex() != null && querySeriesDto.getSize() != null) {
            PageHelper.startPage(querySeriesDto.getIndex(), querySeriesDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询系列表列表信息
        List<Series> infoList = dao.selectList(buildQueryWrapper(querySeriesDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Series> srcPageInfo = new PageInfo<>(infoList);

        return SeriesMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询系列表条件信息
     *
     * @param querySeriesDto 查询系列表dto
     * @return 查询系列表条件
     */
    private QueryWrapper<Series> buildQueryWrapper(DataSeriesQueryDto querySeriesDto) {
        return QueryWrapperUtil.buildQueryWrapper(querySeriesDto);
    }
}
