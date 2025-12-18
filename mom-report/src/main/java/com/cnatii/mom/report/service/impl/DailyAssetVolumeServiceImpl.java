package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.report.biz.DailyAssetVolumeBiz;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.entity.DailyAssetVolume;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.service.DailyAssetVolumeService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 日件资产量报表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-13
 */
@Service
@Slf4j
public class DailyAssetVolumeServiceImpl implements DailyAssetVolumeService {

    @Resource
    private DailyAssetVolumeBiz dailyAssetVolumeBiz;

    @Resource
    private YieldApproveBiz yieldApproveBiz;

    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Resource
    private ProductModelClient productModelClient;

    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAdd(DailyAssetVolumeBatchAddDto addDto) {
        if (CollUtil.isEmpty(addDto.getDateSpaceList()) && StrUtil.isBlank(addDto.getModelCode())) {
            throw new CheckedException("同步数据请至少填入一个参数");
        }
        LambdaQueryWrapper<DailyAssetVolume> queryWrapper = new LambdaQueryWrapper<>();
        if (CollUtil.isNotEmpty(addDto.getDateSpaceList())) {
            queryWrapper.ge(DailyAssetVolume::getDayDate, addDto.getDateSpaceList().get(0));
            queryWrapper.le(DailyAssetVolume::getDayDate, addDto.getDateSpaceList().get(1));
        }
        if (StrUtil.isNotBlank(addDto.getModelCode())) {
            queryWrapper.eq(DailyAssetVolume::getModelCode, addDto.getModelCode());
        }
        dailyAssetVolumeBiz.remove(queryWrapper);

        //如果数据列表不为空，则说明是定时任务添加，添加之后直接返回
        if (CollUtil.isNotEmpty(addDto.getBatchAddList())) {
            dailyAssetVolumeBiz.batchAdd(addDto.getBatchAddList());
            return ;
        }

        //统计原始数据
        List<YieldApprove> beforeList = yieldApproveBiz.queryList(YieldApproveQueryDto.builder().startBillDate(addDto.getDateSpaceList().get(0))
                .endBillDate(addDto.getDateSpaceList().get(1)).eqModelCode(addDto.getModelCode()).build());
        if (CollUtil.isEmpty(beforeList)) {
            throw new CheckedException("没有可以同步的数据");
        }
        List<String> modelIdList = beforeList.stream().map(YieldApprove::getModelId).distinct().toList();
        List<String> articleNoList = beforeList.stream().map(YieldApprove::getArticleNo).distinct().toList();
        //获取单价键值对
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder()
                .modelIdList(modelIdList).articleNoList(articleNoList).stage(AnalysisStage.WAGES_CREATE.getCode()).build());
        Map<String, List<ModelAnalysisProcessViewDto>> processMap = null;
        if (CollUtil.isNotEmpty(processList)) {
            processMap = processList.stream().collect(Collectors.groupingBy(i->i.getArticleNo() + i.getProcessCode()));
        }
        //获取款式键值对
        List<ModelViewDto> modelList = productModelClient.queryAllModelList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelMap = null;
        if (CollUtil.isNotEmpty(modelList)) {
            modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }
        List<DailyAssetVolumeAddDto> batchAddList = new ArrayList<>();
        if (CollUtil.isNotEmpty(beforeList)) {
            Map<String, List<ModelAnalysisProcessViewDto>> finalProcessMap = processMap;
            Map<String, ModelViewDto> finalModelMap = modelMap;
            beforeList.stream().collect(Collectors.groupingBy(i->i.getBillDate()+i.getLineId()+i.getUserId()+i.getModelId()+i.getArticleNo()+i.getProcessLibCode())).forEach((param, tmpList)->{
                YieldApprove viewDto = tmpList.get(0);
                DailyAssetVolumeAddDto tmpAddVo = new DailyAssetVolumeAddDto();
                tmpAddVo.setLineId(viewDto.getLineId());
                tmpAddVo.setLineCode(viewDto.getLineCode());
                tmpAddVo.setLineName(viewDto.getLineName());
                tmpAddVo.setUserId(viewDto.getUserId());
                tmpAddVo.setWorkNo(viewDto.getUserWorkCode());
                tmpAddVo.setUserName(viewDto.getUserName());
                tmpAddVo.setModelId(viewDto.getModelId());
                tmpAddVo.setModelCode(viewDto.getModelCode());
                if (CollUtil.isNotEmpty(finalModelMap) && finalModelMap.containsKey(viewDto.getModelId())) {
                    ModelViewDto modelViewDto = finalModelMap.get(viewDto.getModelId());
                    tmpAddVo.setStyleClassifyId(modelViewDto.getStyleClassifyId());
                    tmpAddVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                    tmpAddVo.setModelCodeConcat(modelViewDto.getModelCode() + modelViewDto.getStyleClassifyName());
                }
                tmpAddVo.setArticleNo(viewDto.getArticleNo());
                tmpAddVo.setColor(viewDto.getColor());
                tmpAddVo.setProcessLibCode(viewDto.getProcessLibCode());
                tmpAddVo.setProcessLibId(viewDto.getProcessLibId());
                tmpAddVo.setProcessLibName(viewDto.getProcessLibName());
                tmpAddVo.setDayNum(tmpList.stream().mapToInt(YieldApprove::getDayNum).sum());
                tmpAddVo.setDayDate(viewDto.getBillDate());
                tmpAddVo.setPrice(BigDecimal.ZERO);
                if (CollUtil.isNotEmpty(finalProcessMap) && finalProcessMap.containsKey(viewDto.getArticleNo() + viewDto.getProcessLibCode())) {
                    finalProcessMap.get(viewDto.getArticleNo() + viewDto.getProcessLibCode()).stream().findFirst().ifPresent(tmpViewDto -> tmpAddVo.setPrice(tmpViewDto.getWages()));
                }
                tmpAddVo.setAmount(tmpAddVo.getPrice().multiply(new BigDecimal(tmpAddVo.getDayNum())));
                batchAddList.add(tmpAddVo);
            });
        }
        dailyAssetVolumeBiz.batchAdd(batchAddList);
    }
}
