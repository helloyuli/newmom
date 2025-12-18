package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.data.dto.add.DataSeriesBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesQueryDto;
import com.cnatii.mom.common.data.dto.query.DataTopicSeriesQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesViewDto;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.data.biz.BusinessPieceBiz;
import com.cnatii.mom.data.biz.SeriesBiz;
import com.cnatii.mom.data.biz.SeriesBusinessPieceBiz;
import com.cnatii.mom.data.biz.TopicSeriesBiz;
import com.cnatii.mom.data.entity.Series;
import com.cnatii.mom.data.entity.SeriesBusinessPiece;
import com.cnatii.mom.data.entity.TopicSeries;
import com.cnatii.mom.data.mapper.SeriesMapper;
import com.cnatii.mom.data.service.SeriesService;
import com.cnatii.mom.data.vo.result.BusinessPieceResultDto;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 系列表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Component
public class SeriesServiceImpl implements SeriesService {


    private final SeriesBiz seriesBiz;

    private final SeriesBusinessPieceBiz connectBiz;

    private final BusinessPieceBiz pieceBiz;

    private final TopicSeriesBiz topicConnectBiz;

    @Autowired
    public SeriesServiceImpl(SeriesBiz seriesBiz, SeriesBusinessPieceBiz connectBiz, BusinessPieceBiz pieceBiz, TopicSeriesBiz topicConnectBiz) {
        this.seriesBiz = seriesBiz;
        this.connectBiz = connectBiz;
        this.pieceBiz = pieceBiz;
        this.topicConnectBiz = topicConnectBiz;
    }

    @Override
    public Boolean addOrUpdate(List<DataSeriesAddDto> list) {

        List<Series> oldList = seriesBiz.list();
        List<Series> addList = new ArrayList<>();
        List<Series> updateList = new ArrayList<>();

        LocalDateTime now = LocalDateTime.now();
        for (DataSeriesAddDto data : list) {
            Series oldData = oldList.stream().filter(s -> s.getCode().equals(data.getCode())
                            && s.getTenantId().equals(data.getTenantId()))
                    .findFirst()
                    .orElse(null);
            if (oldData == null) {
                Series add = Series.builder()
                        .code(data.getCode())
                        .name(data.getName())
                        .source(Source.SAP.getCode())
                        .delFlag(false)
                        .build();
                add.setTenantId(data.getTenantId());
                addList.add(add);
            } else {
                oldData.setName(data.getName());
                oldData.setUpdateTime(now);
                updateList.add(oldData);
            }
        }
        if (!addList.isEmpty()) {
            VOUtil.fillCreateListSpecial(addList);
            seriesBiz.saveBatch(addList);
        }

        if (!updateList.isEmpty()) {
            VOUtil.fillUpdateListSpecial(updateList);
            seriesBiz.updateBatchById(updateList);
        }
        return true;
    }

    /**
     * 新增系列   实现类
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean insertSeries(DataSeriesAddDto addDto) {

        String seriesId = seriesBiz.add(addDto);
        if (StrUtil.isBlank(seriesId)) {
            return false;
        }

        return addConnect(addDto.getBusinessPieceIdList(), seriesId);
    }


    /**
     * 更新系列   实现类
     *
     * @param dataSeriesModifyDto 系列修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateSeries(DataSeriesModifyDto dataSeriesModifyDto) {

        Boolean update = seriesBiz.update(dataSeriesModifyDto);
        if (!update) {
            return false;
        }

        //关系表先删后插
        removeConnect(dataSeriesModifyDto.getId());
        if (CollUtil.isNotEmpty(dataSeriesModifyDto.getBusinessPieceIdList())) {
            return addConnect(dataSeriesModifyDto.getBusinessPieceIdList(), dataSeriesModifyDto.getId());
        }
        return true;
    }


    /**
     * 通过主键删除系列以及和系列关联的品牌    实现类
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteSeries(String id) {

        List<TopicSeries> topicSeries = topicConnectBiz.queryList(DataTopicSeriesQueryDto.builder().seriesId(id).build());
        if (CollUtil.isNotEmpty(topicSeries)) {
            throw new ServiceException("和主题存在关联关系，无法删除");
        }


        if (!seriesBiz.delete(id)) {
            return false;
        }

        List<SeriesBusinessPiece> pieceList = connectBiz.queryList(DataSeriesBusinessPieceQueryDto.builder().seriesId(id).build());
        if (CollUtil.isNotEmpty(pieceList)) {
            return removeConnect(id);
        }
        return true;

    }

    /**
     * 通过主键查询系列信息    实现类
     *
     * @param id id
     * @return {@link DataSeriesViewDto}
     */
    @Override
    public DataSeriesViewDto querySeriesById(String id) {

        Series series = seriesBiz.queryById(id);
        if (series == null) {
            return null;
        }
        DataSeriesViewDto dataSeriesViewDto = SeriesMapper.INSTANCE.entity2ViewDto(series);

        initVoResult(dataSeriesViewDto);

        return dataSeriesViewDto;
    }

    /**
     * 分页查询系列信息    实现类
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataSeriesViewDto}>
     */
    @Override
    public PageInfo<DataSeriesViewDto> querySeriesPage(DataSeriesQueryDto queryDto) {

        if (!initQuery(queryDto)) {
            return null;
        }

        PageInfo<DataSeriesViewDto> seriesViewDtoPageInfo = seriesBiz.querySeriesPage(queryDto);
        if (seriesViewDtoPageInfo == null) {
            return null;
        }

        initListResult(seriesViewDtoPageInfo.getList());

        return seriesViewDtoPageInfo;
    }

    /**
     * 查询系列信息列表    实现类
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataSeriesViewDto}>
     */
    @Override
    public List<DataSeriesViewDto> querySeriesList(DataSeriesQueryDto queryDto) {

        if (!initQuery(queryDto)) {
            return null;
        }

        List<Series> series = seriesBiz.queryList(queryDto);
        if (CollUtil.isEmpty(series)) {
            return null;
        }
        List<DataSeriesViewDto> dataSeriesViewDtoList = SeriesMapper.INSTANCE.entityList2ViewDtoList(series);

        initListResult(dataSeriesViewDtoList);

        return dataSeriesViewDtoList;
    }

    /**
     * 根据条件查询系列信息
     *
     * @param queryDto 查询dto
     * @return 系列详情
     */
    @Override
    public DataSeriesViewDto queryByModel(DataSeriesQueryDto queryDto) {
        Series series = seriesBiz.queryByModel(queryDto);
        if (series == null) {
            return null;
        }
        DataSeriesViewDto dataSeriesViewDto = SeriesMapper.INSTANCE.entity2ViewDto(series);
        return dataSeriesViewDto;
    }

    /**
     * 初始化查询
     * 初始化查询条件
     * 如果关联查询没有查出结果，则返回false，否则将查询结果加入查询条件中
     *
     * @param queryDto 查询dto
     * @return boolean
     */
    private boolean initQuery(DataSeriesQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getBusinessPieceId())) {
            List<SeriesBusinessPiece> brandSeriesList = connectBiz.queryList(DataSeriesBusinessPieceQueryDto.builder().businessPieceId(queryDto.getBusinessPieceId()).build());
            if (CollUtil.isNotEmpty(brandSeriesList)) {
                List<String> seriesList = brandSeriesList.stream().map(SeriesBusinessPiece::getSeriesId).filter(StrUtil::isNotBlank).distinct().toList();
                if (CollUtil.isEmpty(seriesList)) {
                    return false;
                }
                queryDto.setIdList(seriesList);
            } else {
                return false;
            }
        }
        return true;
    }


    /**
     * 初始化对象结果
     *
     * @param dataSeriesViewDto 系列视图dto
     */
    private void initVoResult(DataSeriesViewDto dataSeriesViewDto) {
        if (dataSeriesViewDto != null) {
            List<SeriesBusinessPiece> pieceList = connectBiz.queryList(DataSeriesBusinessPieceQueryDto.builder().seriesId(dataSeriesViewDto.getId()).build());
            if (CollUtil.isNotEmpty(pieceList)) {
                dataSeriesViewDto.setBusinessPieceIdList(pieceList.stream().map(SeriesBusinessPiece::getBusinessPieceId).filter(StrUtil::isNotBlank).distinct().toList());
            }
        }
    }


    /**
     * 初始化列表查询结果
     *
     * @param dataSeriesViewDtoList 系列视图dto列表
     */
    private void initListResult(List<DataSeriesViewDto> dataSeriesViewDtoList) {
        if (CollUtil.isNotEmpty(dataSeriesViewDtoList)) {

            List<String> idList = dataSeriesViewDtoList.stream().map(DataSeriesViewDto::getId).toList();
            //所有系列品牌的关联关系
            Map<String, List<BusinessPieceResultDto>> seriesMap = new HashMap<>();
            if (CollUtil.isNotEmpty(idList)) {
                List<BusinessPieceResultDto> dtoList = pieceBiz.queryBusinessPieceBySeriesIdList(idList);
                if (CollUtil.isNotEmpty(dtoList)) {
                    seriesMap = dtoList.stream().collect(Collectors.groupingBy(BusinessPieceResultDto::getSeriesId));
                }
            }

            for (DataSeriesViewDto dataSeriesViewDto : dataSeriesViewDtoList) {
                dataSeriesViewDto.setSourceName(Source.getNameByCode(dataSeriesViewDto.getSource()));
                if (Source.INSERT.getCode().equals(dataSeriesViewDto.getSource())) {
//                    dataSeriesViewDto.setNeedOperation(Boolean.TRUE);
                    dataSeriesViewDto.setBtnsStatus(BooleanEnum.YES.getIntCode());
                } else {
//                    dataSeriesViewDto.setNeedOperation(Boolean.FALSE);
                    dataSeriesViewDto.setBtnsStatus(BooleanEnum.NO.getIntCode());
                }
                if (CollUtil.isNotEmpty(seriesMap)) {
                    List<BusinessPieceResultDto> dtoList = seriesMap.get(dataSeriesViewDto.getId());
                    if (CollUtil.isNotEmpty(dtoList)) {
                        dataSeriesViewDto.setBusinessPieceNameStr(dtoList.stream().map(BusinessPieceResultDto::getName)
                                .filter(StrUtil::isNotBlank).distinct().collect(Collectors.joining(",")));
                    }
                }
            }
        }
    }

    /**
     * 添加系列的关联
     *
     * @param businessPieceIdList 业务板块主键列表
     * @param seriesId            系列主键
     * @return boolean
     */
    private boolean addConnect(List<String> businessPieceIdList, String seriesId) {
        List<DataSeriesBusinessPieceAddDto> addList = new ArrayList<>();
        if (CollUtil.isNotEmpty(businessPieceIdList)) {
            for (String pieceId : businessPieceIdList) {
                DataSeriesBusinessPieceAddDto tmpDto = new DataSeriesBusinessPieceAddDto();
                tmpDto.setTenantId(LoginHelper.getTenantId());
                tmpDto.setBusinessPieceId(pieceId);
                tmpDto.setSeriesId(seriesId);
                addList.add(tmpDto);
            }
            return connectBiz.batchAdd(addList);
        }
        return true;
    }

    /**
     * 删除关联
     *
     * @param id 系列表主键
     */
    private boolean removeConnect(String id) {
        return connectBiz.remove(new QueryWrapper<SeriesBusinessPiece>().lambda()
                .eq(SeriesBusinessPiece::getSeriesId, id));
    }
}
