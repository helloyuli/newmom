package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataTopicAddDto;
import com.cnatii.mom.common.data.dto.add.DataTopicSeriesAddDto;
import com.cnatii.mom.common.data.dto.modify.DataTopicModifyDto;
import com.cnatii.mom.common.data.dto.query.DataTopicQueryDto;
import com.cnatii.mom.common.data.dto.query.DataTopicSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataTopicViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.SeriesBiz;
import com.cnatii.mom.data.biz.TopicBiz;
import com.cnatii.mom.data.biz.TopicSeriesBiz;
import com.cnatii.mom.data.entity.Topic;
import com.cnatii.mom.data.entity.TopicSeries;
import com.cnatii.mom.data.mapper.TopicMapper;
import com.cnatii.mom.data.service.TopicService;
import com.cnatii.mom.data.vo.result.SeriesResultDto;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 业务板块库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class TopicServiceImpl implements TopicService {

    private final TopicBiz biz;

    private final TopicSeriesBiz connectBiz;

    private final SeriesBiz seriesBiz;

    @Autowired
    public TopicServiceImpl(TopicBiz biz, TopicSeriesBiz connectBiz, SeriesBiz seriesBiz) {
        this.biz = biz;
        this.connectBiz = connectBiz;
        this.seriesBiz = seriesBiz;
    }

    /**
     * 插入主题    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertTopic(DataTopicAddDto addDto) {

        String topicId = biz.add(addDto);
        if (StrUtil.isBlank(topicId)) {
            return false;
        }
        if (CollUtil.isNotEmpty(addDto.getSeriesIdList())) {
            return addConnect(addDto.getSeriesIdList(), topicId);
        }

        return true;
    }


    /**
     * 更新主题    实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateTopic(DataTopicModifyDto modifyDto) {
        if (!biz.update(modifyDto)) {
            return false;
        }
        removeConnect(modifyDto.getId());
        if (CollUtil.isNotEmpty(modifyDto.getSeriesIdList())) {
            return addConnect(modifyDto.getSeriesIdList(), modifyDto.getId());
        }
        return true;
    }

    /**
     * 通过主键删除主题信息
     *
     * @param topicId 主题id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteTopic(String topicId) {
        List<TopicSeries> topicSeriesList = connectBiz.queryList(DataTopicSeriesQueryDto.builder().topicId(topicId).build());
        if (CollUtil.isNotEmpty(topicSeriesList)) {
            throw new ServiceException("当前主题已被引用，无法删除");
        }
        biz.delete(topicId);


//        if (CollUtil.isNotEmpty(topicSeriesList)) {
//            this.removeConnect(topicId);
//        }
        return true;
    }

    /**
     * 根据主键查询主题    实现方法
     *
     * @param id id
     * @return {@link DataTopicViewDto}
     */
    @Override
    public DataTopicViewDto queryById(String id) {
        Topic topic = biz.queryById(id);
        if (topic == null) {
            return null;
        }
        DataTopicViewDto dataTopicViewDto = TopicMapper.INSTANCE.entity2ViewDto(topic);
        initVoResult(dataTopicViewDto);
        return dataTopicViewDto;
    }

    /**
     * 列表查询主题    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataTopicViewDto}>
     */
    @Override
    public List<DataTopicViewDto> queryList(DataTopicQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        List<Topic> topics = biz.queryList(queryDto);
        if (CollUtil.isEmpty(topics)) {
            return null;
        }
        List<DataTopicViewDto> viewDtoList = TopicMapper.INSTANCE.entityList2ViewDtoList(topics);
        initListResult(viewDtoList);
        return viewDtoList;
    }


    /**
     * 分页查询主题   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataTopicViewDto}>
     */
    @Override
    public PageInfo<DataTopicViewDto> queryPage(DataTopicQueryDto queryDto) {
        if (!initQuery(queryDto)) {
            return null;
        }
        PageInfo<DataTopicViewDto> pageInfo = biz.queryTopicPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }

    /**
     * 根据条件查询主题信息
     * @param queryDto 查询dto
     * @return 主题详情
     */
    @Override
    public DataTopicViewDto queryByModel(DataTopicQueryDto queryDto) {
        Topic topic = biz.queryByModel(queryDto);
        if (topic == null) {
            return null;
        }
        DataTopicViewDto dataTopicViewDto = TopicMapper.INSTANCE.entity2ViewDto(topic);
        return dataTopicViewDto;
    }


    /**
     * 初始化查询
     *
     * @param queryDto 查询dto
     */
    private boolean initQuery(DataTopicQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getSeriesId())) {
            List<TopicSeries> topicSeries = connectBiz.queryList(DataTopicSeriesQueryDto.builder().seriesId(queryDto.getSeriesId()).build());
            if (CollUtil.isNotEmpty(topicSeries)) {
                queryDto.setIdList(topicSeries.stream().map(TopicSeries::getTopicId).filter(StrUtil::isNotBlank).distinct().toList());
                return true;
            }
            return false;
        }
        return true;
    }


    /**
     * 初始化对象查询结果
     *
     * @param dataTopicViewDto 主题视图dto
     */
    private void initVoResult(DataTopicViewDto dataTopicViewDto) {
        if (dataTopicViewDto != null) {
            List<TopicSeries> topicSeriesList = connectBiz.queryList(DataTopicSeriesQueryDto.builder().topicId(dataTopicViewDto.getId()).build());
            if (CollUtil.isNotEmpty(topicSeriesList)) {
                dataTopicViewDto.setSeriesIdList(topicSeriesList.stream()
                        .map(TopicSeries::getSeriesId).filter(StrUtil::isNotBlank).distinct().toList());
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<DataTopicViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> idList = viewDtoList.stream().map(DataTopicViewDto::getId).filter(StrUtil::isNotBlank).distinct().toList();
            Map<String, List<SeriesResultDto>> topicMap = null;
            if (CollUtil.isNotEmpty(idList)) {
                List<SeriesResultDto> resultDtoList = seriesBiz.querySeriesByTopicIdList(idList);
                if (CollUtil.isNotEmpty(resultDtoList)) {
                    topicMap = resultDtoList.stream().collect(Collectors.groupingBy(SeriesResultDto::getTopicId));
                }
            }

            for (DataTopicViewDto dataTopicViewDto : viewDtoList) {
                dataTopicViewDto.setSourceName(Source.getNameByCode(dataTopicViewDto.getSourceName()));
                if (Source.INSERT.getCode().equals(dataTopicViewDto.getSource())) {
//                    dataTopicViewDto.setNeedOperation(Boolean.TRUE);
                    dataTopicViewDto.setBtnsStatus(BooleanEnum.YES.getIntCode());
                } else {
//                    dataTopicViewDto.setNeedOperation(Boolean.FALSE);
                    dataTopicViewDto.setBtnsStatus(BooleanEnum.NO.getIntCode());
                }

                if (CollUtil.isNotEmpty(topicMap)) {
                    List<SeriesResultDto> resultDtoList = topicMap.get(dataTopicViewDto.getId());
                    if (CollUtil.isNotEmpty(resultDtoList)) {
                        dataTopicViewDto.setSeriesNameStr(resultDtoList.stream().map(SeriesResultDto::getName)
                                .filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining()));
                    }
                }
            }
        }
    }

    /**
     * 添加关联
     *
     * @param seriesIdList 序列id列表
     * @param topicId      主题id
     * @return {@link Boolean}
     */
    private Boolean addConnect(List<String> seriesIdList, String topicId) {
        if (CollUtil.isNotEmpty(seriesIdList)) {
            List<DataTopicSeriesAddDto> connectList = new ArrayList<>();
            for (String seriesId : seriesIdList) {
                DataTopicSeriesAddDto tmpDto = new DataTopicSeriesAddDto();
                tmpDto.setTenantId(LoginHelper.getTenantId());
                tmpDto.setSeriesId(seriesId);
                tmpDto.setTopicId(topicId);
                connectList.add(tmpDto);
            }
            return connectBiz.batchAdd(connectList);
        }
        return true;
    }


    /**
     * 删除关联
     *
     * @param topic 话题
     */
    private void removeConnect(String topic) {
        connectBiz.remove(new QueryWrapper<TopicSeries>()
                .lambda().eq(TopicSeries::getTopicId, topic));
    }
}
