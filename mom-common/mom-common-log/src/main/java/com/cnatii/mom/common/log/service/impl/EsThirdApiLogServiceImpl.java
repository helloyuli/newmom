package com.cnatii.mom.common.log.service.impl;

import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.log.constant.LogConstant;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.log.util.MesLogger;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * @className: EsThirdApiLogServiceImpl
 * @description: 第三方API 日志
 * @author: zhuangwj
 * @date: 2021/11/11
 **/
@Service
public class EsThirdApiLogServiceImpl implements EsThirdApiLogService {

    @Resource
    public EsIndexConfig esIndexConfig;

    @Qualifier("mesLogger")
    @Resource
    private MesLogger mesLogger;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_T_HH_MM_SS);

    @Override
    public void infoLog(ThirdApiLogEntity entity) {
        entity.setLevel(LogConstant.LEVEL_INFO);
        entity.setLogTime(LocalDateTime.now().format(formatter));
        entity.afterHandle();
        mesLogger.infoLog(esIndexConfig.getThirdApiLogIndex(), entity);
    }

    @Override
    public void errorLog(ThirdApiLogEntity entity) {
        entity.setLevel(LogConstant.LEVEL_ERROR);
        entity.setLogTime(LocalDateTime.now().format(formatter));
        entity.afterHandle();
        mesLogger.infoLog(esIndexConfig.getThirdApiLogIndex(), entity);
    }

}
