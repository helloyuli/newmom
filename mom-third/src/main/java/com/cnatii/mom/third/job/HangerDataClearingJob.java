package com.cnatii.mom.third.job;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.hanger.client.HangerDataClearingClient;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 吊挂垃圾数据清理
 *
 * @author hcy
 * @date 2025/05/09
 */
@Component
@Slf4j
public class HangerDataClearingJob {

    @Resource
    HangerDataClearingClient hangerDataClearingClient;

    /**
     * 删除吊挂衣架流水记录信息
     * (整年内，最大1天的数据量为40w。删除5万数据量消耗的时间是2s内)
     * <p>
     * 1.每日凌晨2点执行,保留45天的数据(1个半月)
     * 2.频次5分钟/5万条,1小时/12次数据维度
     * 3.参数：指定删除日期(默认当前日期,例如2025-10-23),指定删除数量(默认5万)
     *
     * @date 2025/10/23
     */
    @XxlJob("deleteHangerCarrierLogJob")
    public void deleteHangerCarrierLogJob() {
        XxlJobHelper.log("deleteHangerCarrierLogJob:任务开始");

        String jobParam = XxlJobHelper.getJobParam();
        Boolean result = hangerDataClearingClient.cleanHangerCarrierLog(jobParam);
        if (!result) {
            XxlJobHelper.log("deleteHangerDoneLogJob fail");
        }

        XxlJobHelper.log("deleteHangerCarrierLogJob:任务结束");
    }

    /**
     * 删除吊挂衣架员工做工日志信息
     * (整年内，最大1天的数据量为40w。删除5万数据量消耗的时间是2s内)
     * <p>
     * 1.每日凌晨3点执行,保留90天的数据(3个月)
     * 2.频次5分钟/5万条,1小时/12次数据维度
     * 3.参数：租户ID,指定删除日期(默认当前时间),指定删除数量
     *
     * @date 2025/10/23
     */
    @XxlJob("deleteHangerDoneLogJob")
    public void deleteHangerDoneLogJob() {
        XxlJobHelper.log("deleteHangerDoneLogJob");

        //删除参数
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isBlank(jobParam)) {
            XxlJobHelper.log("deleteHangerDoneLogJob:没有配置参数");
            return;
        }
        Boolean result = hangerDataClearingClient.cleanHangerDoneLog(jobParam);
        if (!result) {
            XxlJobHelper.log("deleteHangerDoneLogJob fail");
        }
    }

    /**
     * 删除已经使用或无效的单件流数据
     * (整年内，最大1天的数据量为40w。删除5万数据量消耗的时间是2s内)
     * <p>
     * 1.每日凌晨4点执行,保留180天的数据(6个月)
     * 2.频次5分钟/5万条,1小时/12次数据维度
     * 3.参数：租户ID,指定删除日期(默认当前时间),指定删除数量
     *
     * @date 2025/10/23
     */
    @XxlJob("deleteHangerSingleFlowJob")
    public void deleteHangerSingleFlowJob() {
        XxlJobHelper.log("deleteHangerSingleFlow");

        //删除参数
        String jobParam = XxlJobHelper.getJobParam();
        if (StrUtil.isBlank(jobParam)) {
            XxlJobHelper.log("deleteHangerSingleFlow:没有配置参数");

            return;
        }
        Boolean result = hangerDataClearingClient.cleanHangerSingleFlow(jobParam);

        if (!result) {
            XxlJobHelper.log("deleteHangerDoneLogJob fail");
        }
    }
}