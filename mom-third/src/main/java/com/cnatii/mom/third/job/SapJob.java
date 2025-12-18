package com.cnatii.mom.third.job;

import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataSapSyncDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.third.dto.sap.ThirdSapGetMaterialParam;
import com.cnatii.mom.third.service.SapService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * @ClassName SapJob
 * @Description sap定时任务
 * @Author zhuangwj
 * @Date 2023-10-24 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class SapJob {

    @Resource
    private SapService sapService;
    @Resource
    private DataCustomerClient customerClient;
    @Resource
    private DataBrandClient brandClient;
    @Resource
    private DataCountryClient countryClient;
    @Resource
    private DataMaterialClassifyClient materialClassifyClient;
    @Resource
    private DataSizeClient sizeClient;
    @Resource
    private DataUnitClient unitClient;

    /**
     * sap 获取品牌
     */
    @XxlJob("SapBrandJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void BrandJobHandler() {
        try {
            brandClient.syncSap(TenantEnum.CHANGTING.getCode());
            brandClient.syncSap(TenantEnum.TONGAN.getCode());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }


    /**
     * sap 获取系列
     */
    @XxlJob("SapSeriesJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void SeriesJobHandler() {
        try {
            sapService.syncSeries();
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }

    /**
     * sap 获取国家
     */
    @XxlJob("SapCountryJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void CountryJobHandler() {
        try {
            countryClient.syncSap(TenantEnum.CHANGTING.getCode());
            countryClient.syncSap(TenantEnum.TONGAN.getCode());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }

    }

    /**
     * sap 获取物料分类
     */
    @XxlJob("SapMaterialClassifyJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void MaterialClassifyJobHandler() {
        try {
            materialClassifyClient.syncSap(TenantEnum.CHANGTING.getCode());
            materialClassifyClient.syncSap(TenantEnum.TONGAN.getCode());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }

    /**
     * sap 获取尺码
     */
    @XxlJob("SapSizeJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void SizeJobHandler() {

        try {
            sizeClient.syncSap(TenantEnum.CHANGTING.getCode());
            sizeClient.syncSap(TenantEnum.TONGAN.getCode());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }

    /**
     * sap 获取单位
     */
    @XxlJob("SapUnitJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void UnitJobHandler() {

        try {
            unitClient.syncSap(TenantEnum.CHANGTING.getCode());
            unitClient.syncSap(TenantEnum.TONGAN.getCode());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }


    /**
     * sap 获取物料信息
     */
    @XxlJob("SapMaterialJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void MaterialJobHandler() {
        try {
            DataSapSyncDto param = getDataSapSyncDto();
            DateTimeFormatter dfDate = DateTimeFormatter.ofPattern("yyyyMMdd");
            if (StringUtils.isNotBlank(param.getTenantId())) {
                sapService.syncMaterial(param.getTenantId(), ThirdSapGetMaterialParam.builder()
                        .begDate(param.getStartTime().format(dfDate))
                        .endDate(param.getEndTime().format(dfDate))
                        .build());
            } else {
                sapService.syncMaterial(TenantEnum.TONGAN.getCode(), ThirdSapGetMaterialParam.builder()
                        .begDate(param.getStartTime().format(dfDate))
                        .endDate(param.getEndTime().format(dfDate))
                        .build());

            }
        } catch (Exception e) {
            XxlJobHelper.handleFail("任务异常" + e.getMessage());
        }
    }

    /**
     * sap 获取客商信息
     */
    @XxlJob("SapCustomerJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void CustomerJobHandler() {
        try {
            DataSapSyncDto build = getDataSapSyncDto();
            if (StringUtils.isNotBlank(build.getTenantId())) {
                customerClient.syncSap(build.getTenantId(), build);
            } else {
                XxlJobHelper.log("开始同步长汀客商信息");
                build.setTenantId(TenantEnum.CHANGTING.getCode());
                customerClient.syncSap(TenantEnum.CHANGTING.getCode(), build);
                XxlJobHelper.log("同步长汀客商信息结束");

                XxlJobHelper.log("开始同步同安客商信息");
                DataSapSyncDto build2 = getDataSapSyncDto();
                build2.setTenantId(TenantEnum.TONGAN.getCode());
                customerClient.syncSap(TenantEnum.TONGAN.getCode(), build2);
                XxlJobHelper.log("同步同安客商信息结束");
            }
        } catch (Exception e) {
            XxlJobHelper.handleFail("任务异常" + e.getMessage());
        }

    }

    /**
     * 初始化默认时间
     *
     * @return sap同步参数
     */
    private DataSapSyncDto getDataSapSyncDto() {
        DataSapSyncDto build = DataSapSyncDto.builder()
                .startTime(LocalDateTime.of(LocalDate.now().minusDays(1), LocalTime.MIN))
                .endTime(LocalDateTime.now()).build();
        String param = XxlJobHelper.getJobParam();
        if (!StringUtils.isBlank(param)) {
            build = JSON.parseObject(param, DataSapSyncDto.class);
        }
        XxlJobHelper.log("StartTime:" + build.getStartTime() + "；EndTime:" + build.getEndTime());
        return build;
    }


}
