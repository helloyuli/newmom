package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.product.client.ModelAnalysisProcessClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ReportGroupClient;
import com.cnatii.mom.common.product.client.ReportGroupPrintClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessSimpleQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.report.client.DailyAssetVolumeClient;
import com.cnatii.mom.common.report.client.ReportYieldApproveClient;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeAddDto;
import com.cnatii.mom.common.report.dto.add.DailyAssetVolumeBatchAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * 报工记录 定时任务
 *
 * @author leon
 */
@Component
@Slf4j
public class ReportJob {

    @Resource
    private ReportGroupClient groupClient;
    @Resource
    private ReportGroupPrintClient printClient;

    @Resource
    private DailyAssetVolumeClient dailyAssetVolumeClient;

    @Resource
    private ReportYieldApproveClient yieldApproveClient;

    @Resource
    private ModelAnalysisProcessClient modelAnalysisProcessClient;

    @Resource
    private ProductModelClient productModelClient;

    /**
     * 统计前一天的报工记录信息
     */
    @XxlJob("recordGroupJobHandler")
    public void recordGroupJobHandler(String date) {
        date = XxlJobHelper.getJobParam();
        if (CommonStringUtils.isEmpty(date)) {
            date = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, LocalDateTime.now().minusDays(1));
        }
        XxlJobHelper.log("统计前一天的报工记录信息：{}", groupClient.recordGroup(date));
    }

    @XxlJob("recordGroupPrintJobHandler")
    public void recordGroupPrintJobHandler(String date) {
        date = XxlJobHelper.getJobParam();
        if (CommonStringUtils.isEmpty(date)) {
            date = CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD, LocalDateTime.now());
        }
        XxlJobHelper.log("每小时统计一次车缝报工记录信息：{}", printClient.recordGroup(date));
    }


    /**
     * 每日件资产量报表
     */
    @XxlJob("dailyAssetVolumeJobHandler")
    public void dailyAssetVolumeJobHandler(){
        //获取上个月的时间戳
        LocalDate lastMonth = LocalDate.now().minusMonths(1);
        //获取上个月的开始时间和结束时间
        LocalDate startDate = YearMonth.of(lastMonth.getYear(), lastMonth.getMonth()).atDay(1);
        LocalDate endDate = YearMonth.of(lastMonth.getYear(), lastMonth.getMonth()).atEndOfMonth();
        //统计原始数据
        List<YieldApproveViewDto> beforeList = yieldApproveClient.queryList(YieldApproveQueryDto.builder().startBillDate(startDate).endBillDate(endDate).build());
        if (CollUtil.isEmpty(beforeList)) {
            log.info("每日件资产量报表获取统计原始数据为空");
        }
        List<String> modelIdList = beforeList.stream().map(YieldApproveViewDto::getModelId).distinct().toList();
        List<String> articleNoList = beforeList.stream().map(YieldApproveViewDto::getArticleNo).distinct().toList();
        //获取单价键值对
        List<ModelAnalysisProcessViewDto> processList = modelAnalysisProcessClient.querySimpleList(ModelAnalysisProcessSimpleQueryDto.builder().modelIdList(modelIdList)
                .articleNoList(articleNoList).stage(AnalysisStage.WAGES_CREATE.getCode()).build());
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
                YieldApproveViewDto viewDto = tmpList.get(0);
                DailyAssetVolumeAddDto tmpAddVo = new DailyAssetVolumeAddDto();
                tmpAddVo.setTenantId(TenantEnum.CHANGTING.getCode());
                tmpAddVo.setCreator("admin");
                tmpAddVo.setCreateName("admin");
                tmpAddVo.setCreateTime(LocalDateTime.now());
                tmpAddVo.setUpdater("admin");
                tmpAddVo.setUpdateName("admin");
                tmpAddVo.setUpdateTime(LocalDateTime.now());
                tmpAddVo.setLineId(viewDto.getLineId());
                tmpAddVo.setLineCode(viewDto.getLineCode());
                tmpAddVo.setLineName(viewDto.getLineName());
                tmpAddVo.setUserId(viewDto.getUserId());
                tmpAddVo.setWorkNo(viewDto.getUserWorkCode());
                tmpAddVo.setUserName(viewDto.getUserName());
                tmpAddVo.setModelId(viewDto.getModelId());
                if (CollUtil.isNotEmpty(finalModelMap) && finalModelMap.containsKey(viewDto.getModelId())) {
                    ModelViewDto modelViewDto = finalModelMap.get(viewDto.getModelId());
                    tmpAddVo.setStyleClassifyId(modelViewDto.getStyleClassifyId());
                    tmpAddVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                    tmpAddVo.setModelCodeConcat(modelViewDto.getModelCode() + modelViewDto.getStyleClassifyName());
                }
                tmpAddVo.setModelCode(viewDto.getModelCode());
                tmpAddVo.setArticleNo(viewDto.getArticleNo());
                tmpAddVo.setColor(viewDto.getColor());
                tmpAddVo.setProcessLibCode(viewDto.getProcessLibCode());
                tmpAddVo.setProcessLibId(viewDto.getProcessLibId());
                tmpAddVo.setProcessLibName(viewDto.getProcessLibName());
                tmpAddVo.setDayNum(tmpList.stream().mapToInt(YieldApproveViewDto::getDayNum).sum());
                tmpAddVo.setDayDate(viewDto.getBillDate());
                tmpAddVo.setPrice(BigDecimal.ZERO);
                if (CollUtil.isNotEmpty(finalProcessMap) && finalProcessMap.containsKey(viewDto.getArticleNo() + viewDto.getProcessLibCode())) {
                    finalProcessMap.get(viewDto.getArticleNo() + viewDto.getProcessLibCode()).stream().filter(s -> s.getWages()!= null).findFirst().ifPresent(tmpPriceVo -> tmpAddVo.setPrice(tmpPriceVo.getWages()));
                }
                tmpAddVo.setAmount(tmpAddVo.getPrice().multiply(new BigDecimal(tmpAddVo.getDayNum())));
                batchAddList.add(tmpAddVo);
            });
        }

        DailyAssetVolumeBatchAddDto batchAddDto = new DailyAssetVolumeBatchAddDto();
        batchAddDto.setBatchAddList(batchAddList);
        batchAddDto.setDateSpaceList(CollUtil.toList(startDate, endDate));
        dailyAssetVolumeClient.batchAdd(batchAddDto);
    }



}
