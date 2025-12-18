package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.client.DataProcessLibClient;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.enums.third.ThirdJobTimeCode;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.client.ReportYieldApproveClient;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRouteInfoDto;
import com.cnatii.mom.third.dao.ThirdJobTimeDao;
import com.cnatii.mom.third.entity.ThirdJobTime;
import com.cnatii.mom.third.service.WageService;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName wageJob
 * @Description 工资系统定时任务
 * @Author zhuangwj
 * @Date 2023-10-24 16:05
 * @Version 1.0
 */

@Component
@Slf4j
public class WageJob {

    @Resource
    private WageService wageService;
    @Resource
    private DataProcessLibClient dataProcessLibClient;
    @Resource
    private ReportYieldApproveClient reportYieldApproveClient;
    @Resource
    private ThirdJobTimeDao thirdJobTimeDao;

    /**
     * 长汀上传工序
     */
    @XxlJob("ChangTingWageRouteJobHandler")
    public void ChangTingWageRouteJobHandler() {
        ThirdJobTime thirdJobTime = thirdJobTimeDao.selectOne(new LambdaQueryWrapper<ThirdJobTime>()
                .eq(ThirdJobTime::getCode, ThirdJobTimeCode.SYNCWAGEROUTE.getCode()));
        LocalDateTime lastTime = LocalDateTime.now();
        try {
            List<DataProcessLibViewDto> dataList = dataProcessLibClient.queryList(DataProcessLibQueryDto.builder()
                    .startUpdateTime(thirdJobTime.getLastTime())
                    .endUpdateTime(lastTime)
                    .build());
            XxlJobHelper.log("任务开始：startUpdateTime：" + thirdJobTime.getLastTime());
            if (CollUtil.isEmpty(dataList)) {
                XxlJobHelper.handleSuccess("任务成功：处理条数：0条");
                return;
            }
            XxlJobHelper.log("任务开始：处理条数：" + dataList.size());

            List<ThirdWageRouteInfoDto> list = new ArrayList<>();
            for (DataProcessLibViewDto data : dataList) {
                list.add(ThirdWageRouteInfoDto.builder()
                        .CmFlag("1")
                        .guid(data.getId())
                        .seqCode(data.getProcessCode().trim())
                        .seqName(data.getProcessName())
                        .seqTypeCode("1")
                        .seqTypeName("车缝")
                        .build());
            }
            wageService.pushWageRouteInfo(dataList.get(0).getTenantId(), list);
            thirdJobTime.setLastTime(lastTime);
            VOUtil.fillUpdateSpecial(thirdJobTime);
            thirdJobTimeDao.updateById(thirdJobTime);
            XxlJobHelper.handleSuccess("任务成功：处理条数：" + dataList.size());
        } catch (Exception ex) {
            XxlJobHelper.handleFail("任务异常" + ex.getMessage());
        }
    }

    /**
     * 长汀上传车缝报工产量
     */
    @XxlJob("ChangTingWageDailyOutputByHangerJobHandler")
    public void ChangTingWageDailyOutputByHangerJobHandler() {
        try {
            String tenantId = TenantEnum.CHANGTING.getCode();
            List<YieldApproveViewDto> dataList = reportYieldApproveClient.queryList(tenantId, YieldApproveQueryDto.builder()
                    .approveStatus(YieldApproveStatus.APPROVE.getCode())
                    .tenantId(tenantId)
                    .build());
            XxlJobHelper.handleSuccess("处理条数：" + dataList.size());

            //按照类型分组
            wageService.pushWageDailyOutput(dataList);


        } catch (Exception ex) {
            log.error("报工上传工资系统任务异常", ex);
            XxlJobHelper.handleFail("任务异常:" + ex.getMessage());
        }
    }
}
