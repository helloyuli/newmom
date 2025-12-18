package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.query.ThirdXXLJobRunParam;
import com.xxl.job.core.biz.ExecutorBiz;
import com.xxl.job.core.biz.client.ExecutorBizClient;
import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.biz.model.TriggerParam;
import com.xxl.job.core.enums.ExecutorBlockStrategyEnum;
import com.xxl.job.core.glue.GlueTypeEnum;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * xxljob调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/xxljob")
public class XXLJobRemote {
    @Value("${xxl.job.accessToken}")
    private String accessToken;

    /**
     * 执行任务
     *
     * @param param
     * @return
     */
    @PostMapping("/runJob")
    public Boolean runJob(@RequestBody ThirdXXLJobRunParam param) throws UnknownHostException {
        //获取当前服务器IP
        String ip = InetAddress.getLocalHost().getHostAddress();
        ExecutorBiz executorBiz = new ExecutorBizClient("http://" + ip + ":9999/", accessToken);

        // trigger data
        final TriggerParam triggerParam = new TriggerParam();
        triggerParam.setJobId(param.getJobId());// 任务ID
        triggerParam.setExecutorParams(param.getExecutorParams());// 任务参数
        triggerParam.setExecutorHandler(param.getExecutorHandler()); // 任务标识
        triggerParam.setExecutorBlockStrategy(ExecutorBlockStrategyEnum.COVER_EARLY.name()); // 任务阻塞策略
        triggerParam.setGlueType(GlueTypeEnum.BEAN.name()); // 任务模式
        triggerParam.setGlueSource(null);// GLUE脚本代码
        triggerParam.setGlueUpdatetime(System.currentTimeMillis()); // GLUE脚本更新时间
        triggerParam.setLogId(1); // 本次调度日志ID
        triggerParam.setLogDateTime(System.currentTimeMillis());// 本次调度日志时间

        // Act
        final ReturnT<String> retrieval = executorBiz.run(triggerParam);
        return retrieval.getCode() == 200;
    }

}
