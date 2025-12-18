package com.cnatii.mom.third.job;

import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataSyncEScmMaterialDto;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.third.biz.TransferSummaryBiz;
import com.cnatii.mom.third.entity.ThirdTransferSummary;
import com.cnatii.mom.third.service.EScmBIService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


/**
 * @ClassName EscmJob
 * @Description escm任务
 * @Author zhuangwj
 * @Date 2023-10-24 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class EscmJob {
    @Resource
    private DataMaterialClient dataMaterialClient;
    @Resource
    private EScmBIService eScmBIService;
    @Resource
    private TransferSummaryBiz transferSummaryBiz;

    /**
     * 同步面料
     */
    @XxlJob("EscmMaterialJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void EscmMaterialJobHandler() {
        String param = XxlJobHelper.getJobParam();
        DataSyncEScmMaterialDto dto = JSON.parseObject(param, DataSyncEScmMaterialDto.class);
        if (StringUtils.isBlank(dto.getBrand())) {
            XxlJobHelper.handleFail("参数:品牌不可为空");
            return;
        }
        if (StringUtils.isBlank(dto.getSeason())) {
            XxlJobHelper.handleFail("参数:季度不可为空");
            return;
        }
        if (StringUtils.isBlank(dto.getStage())) {
            XxlJobHelper.handleFail("参数:阶段不可为空");
            return;
        }
        dataMaterialClient.syncEscm(dto);
    }

    /**
     * 同步BI数据
     */
    @XxlJob("EscmBIJobHandler")
    @Transactional(rollbackFor = Exception.class)
    public void EscmBIJobHandler() {
        XxlJobHelper.log("开始同步ESCM-BI数据");
        List<ThirdTransferSummary> dataList = eScmBIService.getTransferSummaryList();
        if (dataList == null || dataList.size() == 0) {
            XxlJobHelper.handleFail("ESCM-BI数据为空");
            return;
        }
        VOUtil.fillCreateListSpecial(dataList);
        transferSummaryBiz.saveBatch(dataList);
    }


}
