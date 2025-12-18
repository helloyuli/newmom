package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.enums.hanger.RankStatus;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.common.product.client.ProductBiweeklyPlanItemClient;
import com.cnatii.mom.common.product.client.ReportRecordCropClient;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.third.thirdparty.dingtalk.AtDingTalkClient;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 配套报工审核定时任务同步
 * @author hcy
 * @date 2025/05/09
 */
@Component
public class ReportRecordCropJob {

    @Resource
    private ReportRecordCropClient reportRecordCropClient;
    @Resource
    private AtDingTalkClient atDingTalkClient;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    /**
     * 同步更新工序编排状态为审核通过
     */
    @XxlJob("recordCropAutomaticReview")
    public void recordCropAutomaticReview() {

        XxlJobHelper.log("同步更新工序编排状态为审核通过:开始");
        //获取定时任务时间
        List<LocalDate> localDateList = getCountDate();

        String content = reportRecordCropClient.examineProcessByDateList(localDateList);

        if (StrUtil.isNotBlank(content)) {
            XxlJobHelper.log("实际件数不等于顺序号件数查询不到不需要通知");
            List<BasicInfoConfigDto> basicInfoConfigList = dataBasicInfoConfigClient.queryListByParentCode(TenantEnum.CHANGTING.getCode(), BasicInfoConfigCodeEnum.RECORDCROPAUTOMATICREVIEWWORKNO.getCode());
            if (CollUtil.isEmpty(basicInfoConfigList)) {
                XxlJobHelper.log("没有配置产量负责人，无需通知");
                return;
            }
            List<String> userWorkNoList = basicInfoConfigList.stream().map(BasicInfoConfigDto::getCode).distinct().toList();
            if (CollUtil.isEmpty(userWorkNoList)){
                try {
                    atDingTalkClient.sendTextMsg(content, userWorkNoList);
                } catch (Exception e) {
                    XxlJobHelper.log("发送钉钉消息失败：" + e.getMessage());
                }
            }
        }
    }

    /**
     * 获取定时任务时间(查询时间区间)
     * @return
     */
    private static List<LocalDate> getCountDate() {
        //获取参数
        List<LocalDate> localDateList = new ArrayList<>();
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isNotBlank(jobParam)){
            JSONObject parseObject = JSON.parseObject(jobParam);
            if (!parseObject.containsKey("startCountDate") || !parseObject.containsKey("endCountDate")){
                XxlJobHelper.log("没有配置开始和结束时间");
            }
            localDateList.add(LocalDate.parse(parseObject.getString("startCountDate"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            localDateList.add(LocalDate.parse(parseObject.getString("endCountDate"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        }else {
            localDateList.add(LocalDate.now().minusDays(4));
            localDateList.add(LocalDate.now());
        }
        return localDateList;
    }

}
