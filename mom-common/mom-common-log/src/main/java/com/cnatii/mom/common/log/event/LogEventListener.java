package com.cnatii.mom.common.log.event;

import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.log.util.MesLogger;
import com.cnatii.mom.common.resource.client.ThirdApiLogClient;
import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 异步调用日志服务
 *
 * @author ruoyi
 */
@Component
@Slf4j
public class LogEventListener {

    @Qualifier("mesLogger")
    @Autowired
    private MesLogger mesLogger;
    @Resource
    public EsIndexConfig esIndexConfig;

    @Resource
    private ThirdApiLogClient thirdApiLogClient;

    /**
     * 保存系统日志记录
     */
    @Async
    @EventListener
    public void saveLog(OperLogEvent operLogEvent) {
        log.info(JsonUtils.toJsonString(operLogEvent));
        operLogEvent.setOperTime(LocalDateTime.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_T_HH_MM_SS);
        operLogEvent.setOperatorTime(operLogEvent.getOperTime().format(formatter));
        mesLogger.infoLog(esIndexConfig.getHistoryLogIndex(), operLogEvent);
    }


    @EventListener
    public void asyncSaveThirdLog(ThirdApiLogAddDto addDto) {
        thirdApiLogClient.asyncSaveThirdLog(addDto);
    }

    @Async
    @EventListener
    public void saveLogininfor(LogininforEvent logininforEvent) {
        logininforEvent.setLoginTime(LocalDateTime.now());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_T_HH_MM_SS);
        logininforEvent.setOperatorTime(logininforEvent.getLoginTime().format(formatter));
        mesLogger.infoLog(esIndexConfig.getLoginLogIndex(), logininforEvent);
    }
}
