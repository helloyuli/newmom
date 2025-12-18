package com.cnatii.mom.common.log.service.impl;

import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.common.log.constant.LogConstant;
import com.cnatii.mom.common.log.dto.BusinessLogEntity;
import com.cnatii.mom.common.log.service.EsBusinessLogService;
import com.cnatii.mom.common.log.util.IpUtil;
import com.cnatii.mom.common.log.util.MesLogger;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * @className: EsBusinessLogServiceImpl
 * @description: 类描述
 * @author: laiweifeng
 * @date: 2021/11/24
 **/
@Service
public class EsBusinessLogServiceImpl implements EsBusinessLogService {

    @Value("${spring.application.name}")
    private String appName;

    @Resource
    public EsIndexConfig esIndexConfig;

    @Qualifier("mesLogger")
    @Resource
    private MesLogger mesLogger;

    @Override
    public void infoLog(Class<?> clazz, String method, String message) {
        infoLog(clazz, method, message, "");
    }

    @Override
    public void infoLog(Class<?> clazz, String method, String message, String remark) {
        log(clazz, method, message, remark, LogConstant.LEVEL_INFO);
    }

    @Override
    public void errorLog(Class<?> clazz, String method, String message) {
        errorLog(clazz, method, message, "");
    }

    @Override
    public void errorLog(Class<?> clazz, String method, String message, String remark) {
        log(clazz, method, message, remark, LogConstant.LEVEL_ERROR);
    }

    @Override
    public void log(String className, String method, String level, String message, String remark) {
        BusinessLogEntity log = new BusinessLogEntity(appName);
        log.setAppName(appName)
                .setResponseIp(IpUtil.getHostAndIp())
                .setLevel(level)
                .setClassName(className)
                .setMethod(method)
                .setMessage(message)
                .setRemark(remark);
        mesLogger.infoLog(esIndexConfig.getBusinessLogIndex(), log);
    }

    private void log(Class<?> clazz, String method, String message, String remark, String level) {
        log(clazz.getName(), method, level, message, remark);
    }

}
