package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.biz.MarkerPropBedBiz;
import com.cnatii.mom.product.biz.MarkerPropBedNumBiz;
import com.cnatii.mom.product.entity.MarkerPropBed;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import com.cnatii.mom.product.mapper.MarkerPropBedMapper;
import com.cnatii.mom.product.mapper.MarkerPropBedNumMapper;
import com.cnatii.mom.product.service.MarkerPropBedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架床次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class MarkerPropBedServiceImpl implements MarkerPropBedService {

    private final MarkerPropBedBiz biz;

    private final MarkerPropBedNumBiz bedNumBiz;


    @Autowired
    public MarkerPropBedServiceImpl(MarkerPropBedBiz biz, MarkerPropBedNumBiz bedNumBiz) {
        this.biz = biz;
        this.bedNumBiz = bedNumBiz;
    }


    /**
     * 唛架床次列表查询   实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropBedViewDto}>
     */
    @Override
    public List<MarkerPropBedViewDto> queryList(MarkerPropBedQueryDto queryDto) {
        List<MarkerPropBed> markerPropBeds = biz.queryList(queryDto);
        if (CollUtil.isEmpty(markerPropBeds)) {
            return null;
        }
        List<MarkerPropBedViewDto> markerPropBedList = MarkerPropBedMapper.INSTANCE.entityList2ViewDtoList(markerPropBeds);
        initListResult(markerPropBedList);
        return markerPropBedList;
    }

    /**
     * 初始化列表查询结果
     *
     * @param markerPropBedList 标记支柱床列表
     */
    private void initListResult(List<MarkerPropBedViewDto> markerPropBedList){
        if (CollUtil.isNotEmpty(markerPropBedList)) {
            Map<String, List<MarkerPropBedNum>> propBedMap = null;
            List<String> bedIdList = markerPropBedList.stream().map(MarkerPropBedViewDto::getId).toList();
            if (CollUtil.isNotEmpty(bedIdList)) {
                List<MarkerPropBedNum> bedNumList = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propBedIdList(bedIdList).build());
                if (CollUtil.isNotEmpty(bedNumList)) {
                    propBedMap = bedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
                }
            }


            for (MarkerPropBedViewDto viewDto : markerPropBedList) {
                if (CollUtil.isNotEmpty(propBedMap)) {
                    List<MarkerPropBedNum> bedNumList = propBedMap.get(viewDto.getId());
                    if (CollUtil.isNotEmpty(bedNumList)) {
                        List<MarkerPropBedNumViewDto> propBedNumViewDtoList = MarkerPropBedNumMapper.INSTANCE.entityList2ViewDtoList(bedNumList);
                        viewDto.setBedNumList(propBedNumViewDtoList);
                        viewDto.setAllMeasure(bedNumList.stream().map(MarkerPropBedNum::getMeasures).collect(Collectors.joining(",")));
                        viewDto.setAllMeasureList(bedNumList.stream().map(MarkerPropBedNum::getMeasures).toList());
                        viewDto.setRealMarker(bedNumList.stream().mapToInt(MarkerPropBedNum::getSizeMaker).min().orElse(0));
                        viewDto.setMeasureNum(bedNumList.size());
                    }
                }
            }
        }
    }
}
