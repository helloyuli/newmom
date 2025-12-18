package com.cnatii.mom.third.job;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.third.ThirdJobTimeCode;
import com.cnatii.mom.common.hanger.client.TaHangerDataClient;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.third.dao.ThirdJobTimeDao;
import com.cnatii.mom.third.entity.ThirdJobTime;
import com.cnatii.mom.third.service.TaHangerBusinessService;
import com.cnatii.mom.third.service.TaHangerService;
import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;
import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * @ClassName TaHangerJob
 * @Description 同安吊挂定时任务
 * @Author zhuangwj
 * @Date 2025-12-11 16:05
 * @Version 1.0
 */
@Component
@Slf4j
public class TaHangerJob {
    @Resource
    private TaHangerService taHangerService;

    @Resource
    private ThirdJobTimeDao thirdJobTimeDao;

    @Resource
    private TaHangerDataClient taHangerDataClient;

    @Resource
    private TaHangerBusinessService taHangerWorkDetailEsService;

    /**
     * 每次同步的数据条数
     */
    private static final Integer SYNC_LIMIT = 2000;

    /**
     * 最大同步次数
     */
    private static final Integer MAX_SYNC_COUNT = 5;

    /**
     * 时间差阈值（分钟），当最后一条数据时间与当前时间差小于此值时停止同步
     */
    private static final Integer TIME_DIFF_MINUTES = 5;

    /**
     * 同步同安吊挂产量数据
     */
    @XxlJob("TaHangerWorkDetailSyncJobHandler")
    public void TaHangerWorkDetailSyncJobHandler() {
        // 1.查询任务时间记录
        String tenantId = TenantEnum.TONGAN.getCode();
        ThirdJobTime thirdJobTime = thirdJobTimeDao.selectOne(new LambdaQueryWrapper<ThirdJobTime>()
                .eq(ThirdJobTime::getTenantId, tenantId)
                .eq(ThirdJobTime::getCode, ThirdJobTimeCode.TAHANGERWORKDETAILSYNC.getCode()));
        if (thirdJobTime == null) {
            XxlJobHelper.handleFail("任务时间记录不存在，请先配置任务时间记录");
            return;
        }
        // 2.获取最后执行时间和最后执行ID
        LocalDateTime lastTime = thirdJobTime.getLastTime();
        String lastIdStr = thirdJobTime.getLastId();
        int preLastId = 0;
        if (StrUtil.isNotBlank(lastIdStr)) {
            try {
                preLastId = Integer.parseInt(lastIdStr);
            } catch (NumberFormatException e) {
                log.error("同步同安吊挂产量数据:最后执行ID格式错误，lastId:{}", lastIdStr);
                XxlJobHelper.handleFail("最后执行ID格式错误,请检查:" + lastIdStr);
                return;
            }
        }

        // 3.确定查询日期范围
        LocalDate startDate;
        LocalDate endDate = LocalDate.now();
        if (lastTime != null) {
            startDate = lastTime.toLocalDate();
        } else {
            // 如果没有最后执行时间，则从今天开始查询
            startDate = endDate;
        }
        XxlJobHelper.log("开始同步同安吊挂产量数据，开始日期：{}，结束日期：{}，上次最后ID：{}", startDate, endDate, preLastId);
        try {
            int currentLastId = preLastId;
            int totalProcessed = 0;
            int syncCount = 0;
            LocalDateTime currentLastTime = lastTime;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
            LocalDateTime now = LocalDateTime.now();

            // 循环同步，最多10次
            while (syncCount < MAX_SYNC_COUNT) {
                syncCount++;
                XxlJobHelper.log("第{}次同步，起始ID：{}", syncCount, currentLastId);

                // 4.调用服务获取产量明细数据
                List<WorkDetailVo> dataList = taHangerService.getWorkDetail(startDate, endDate, currentLastId, SYNC_LIMIT);
                if (CollUtil.isEmpty(dataList)) {
                    XxlJobHelper.log("第{}次同步：未获取到数据，停止同步", syncCount);
                    break;
                }

                int size = dataList.size();
                XxlJobHelper.log("第{}次同步：获取到产量明细数据：{}条", syncCount, size);

                // 5.先保存到ES（在third模块内完成，避免大数据传递）
                Boolean esSaveResult = taHangerWorkDetailEsService.batchSaveToEs(dataList, tenantId);
                if (!esSaveResult) {
                    log.error("第{}次同步：保存产量明细数据到ES失败", syncCount);
                    XxlJobHelper.handleFail("保存产量明细数据到ES失败");
                    return;
                }
                XxlJobHelper.log("第{}次同步：保存产量明细数据到ES成功：{}条", syncCount, size);

                totalProcessed += size;

                // 获取最后一条数据的ID和时间
                WorkDetailVo lastWorkDetail = dataList.get(size - 1);
                currentLastId = Integer.parseInt(lastWorkDetail.getNid().toString());
                currentLastTime = LocalDateTime.parse(lastWorkDetail.getDDate(), formatter);

                // 释放dataList内存
                dataList.clear();

                // 判断是否继续同步：数据不足1000条或时间差小于5分钟
                if (size < SYNC_LIMIT) {
                    XxlJobHelper.log("第{}次同步：数据条数不足{}条，停止同步", syncCount, SYNC_LIMIT);
                    break;
                }

                // 计算最后一条数据时间与当前时间的差值（分钟）
                long timeDiffMinutes = ChronoUnit.MINUTES.between(currentLastTime, now);
                if (timeDiffMinutes < TIME_DIFF_MINUTES) {
                    XxlJobHelper.log("第{}次同步：最后一条数据时间与当前时间差{}分钟，小于{}分钟，停止同步", syncCount, timeDiffMinutes, TIME_DIFF_MINUTES);
                    break;
                }
            }

            // 更新最后执行ID和时间
            thirdJobTime.setLastId(String.valueOf(currentLastId));
            thirdJobTime.setLastTime(currentLastTime);
            VOUtil.fillUpdateSpecial(thirdJobTime);
            thirdJobTimeDao.updateById(thirdJobTime);

            XxlJobHelper.handleSuccess("任务成功：同步" + syncCount + "次，共处理条数：" + totalProcessed + "条，新的最后执行ID：" + thirdJobTime.getLastId());
        } catch (Exception ex) {
            log.error("同步同安吊挂产量数据异常,preLastId:{}", preLastId, ex);
            XxlJobHelper.handleFail("任务异常：" + ex.getMessage());
        }
    }

    /**
     * 汇总同安吊挂产量数据
     */
    @XxlJob("TaHangerWorkDetailJobSummarizeHandler")
    public void TaHangerWorkDetailJobSummarizeHandler() {
        // 1.查询任务时间记录
        String tenantId = TenantEnum.TONGAN.getCode();
        ThirdJobTime thirdJobTime = thirdJobTimeDao.selectOne(new LambdaQueryWrapper<ThirdJobTime>()
                .eq(ThirdJobTime::getTenantId, tenantId)
                .eq(ThirdJobTime::getCode, ThirdJobTimeCode.TAHANGERWORKDETAILSUMMARIZE.getCode()));
        if (thirdJobTime == null) {
            XxlJobHelper.handleFail("任务时间记录不存在，请先配置任务时间记录，code：TaHangerWorkDetailSummarize");
            return;
        }

        // 通过FeignClient通知hanger模块从ES查询并汇总
        Integer maxId = taHangerDataClient.batchSummarizeWorkDetail(tenantId, Integer.parseInt(thirdJobTime.getLastId()));
        thirdJobTime.setLastId(String.valueOf(maxId));
        VOUtil.fillUpdateSpecial(thirdJobTime);
        thirdJobTimeDao.updateById(thirdJobTime);
        XxlJobHelper.handleSuccess("任务成功：更新范围为：" + thirdJobTime.getLastId() + "--" + maxId);

    }
}
