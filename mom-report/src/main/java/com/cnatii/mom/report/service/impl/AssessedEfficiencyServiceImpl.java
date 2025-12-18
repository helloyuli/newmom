package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.hanger.ClassRoom;
import com.cnatii.mom.common.hanger.client.YieldDayClient;
import com.cnatii.mom.common.hanger.dto.query.YieldDayQueryDto;
import com.cnatii.mom.common.hanger.dto.view.YieldDayViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.cnatii.mom.report.biz.AssessedEfficiencyBiz;
import com.cnatii.mom.report.entity.AssessedEfficiency;
import com.cnatii.mom.report.service.AssessedEfficiencyService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 核定效率维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
@Service
public class AssessedEfficiencyServiceImpl implements AssessedEfficiencyService {


    @Resource
    private AssessedEfficiencyBiz biz;

    @Resource
    private YieldDayClient yieldDayClient;

    @Resource
    private ProductModelClient productModelClient;

    /**
     * 动态查询核定效率表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AssessedEfficiencyViewDto }>
     */
    @Override
    public List<AssessedEfficiencyViewDto> queryAssessedEfficiencyList(AssessedEfficiencyQueryDto queryDto) {
        if (queryDto.getDate() == null) {
            throw new CheckedException("查询时间不能为空");
        }
        List<AssessedEfficiencyViewDto> returnList = new ArrayList<>();
        // AT01-AT16的产线id
        List<String> lineIdList = ClassRoom.getAllLineId();
        // 当日的产量信息
        List<YieldDayViewDto> allYieldDayList = yieldDayClient.queryList(YieldDayQueryDto.builder().lineIdList(lineIdList)
                .startDayDate(queryDto.getDate()).modelCode(queryDto.getModelCode())
                .endDayDate(queryDto.getDate()).build());
        //获取款号列表
        if (CollUtil.isEmpty(allYieldDayList)) {
            return null;
        }
        List<String> modelCodeList = allYieldDayList.stream().map(YieldDayViewDto::getModelCode).distinct().toList();
        //获取当前的数据的键值对
        List<AssessedEfficiency> assessedEfficiencies = biz.queryList(AssessedEfficiencyQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, AssessedEfficiency> assessedEfficiencyMap = null;
        if (CollUtil.isNotEmpty(assessedEfficiencies)) {
            assessedEfficiencyMap = assessedEfficiencies.stream().collect(Collectors.toMap(AssessedEfficiency::getModelCode, Function.identity()));
        }
        //获取款式的键值对
        List<ModelViewDto> modelList = productModelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        Map<String, List<ModelViewDto>> modelMap = null;
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.groupingBy(ModelViewDto::getModelCode));
        }

        int i = 1;
        for (String modelCode : modelCodeList) {
            if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(modelCode)) {
                List<ModelViewDto> tmpModelList = modelMap.get(modelCode);
                tmpModelList.sort(Comparator.comparing(ModelViewDto::getCreateTime).reversed());
                ModelViewDto modelViewDto = tmpModelList.get(0);
                AssessedEfficiencyViewDto viewDto = new AssessedEfficiencyViewDto();
                viewDto.setId(String.valueOf(i));
                viewDto.setModelId(modelViewDto.getId());
                viewDto.setModelCode(modelViewDto.getModelCode());
                viewDto.setBrandId(modelViewDto.getBrandId());
                viewDto.setBrandName(modelViewDto.getBrandName());
                viewDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
                viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                viewDto.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
                viewDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
                if (CollUtil.isNotEmpty(assessedEfficiencyMap) && assessedEfficiencyMap.containsKey(modelCode)) {
                    AssessedEfficiency assessedEfficiency = assessedEfficiencyMap.get(modelCode);
                    viewDto.setRate(assessedEfficiency.getRate());
                }else {
                    viewDto.setRate(new BigDecimal("100"));
                }
                i++;
                returnList.add(viewDto);
            }
        }



        return returnList;
    }

    /**
     * 新增或修改核定效率
     *
     * @param addDto 添加dto
     */
    @Override
    public void create(AssessedEfficiencyAddDto addDto) {
        //是否可以查到对应数据
        AssessedEfficiency assessedEfficiency = biz.queryByModel(AssessedEfficiencyQueryDto.builder().modelCode(addDto.getModelCode()).build());
        if (assessedEfficiency == null) {
            biz.add(addDto);
        }else {
            biz.update(new LambdaUpdateWrapper<AssessedEfficiency>().set(AssessedEfficiency::getRate, addDto.getRate())
                    .eq(AssessedEfficiency::getId, assessedEfficiency.getId()));
        }
    }
}
