package com.cnatii.mom.common.log.service;

import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;

/**
 * @className: EsThirdApiLogService
 * @description: 类描述
 * @author: zhuangwj
 * @date: 2021/11/11
 **/
public interface EsThirdApiLogService {

    /**
     * 成功日志
     *
     * @param entity
     */
    void infoLog(ThirdApiLogEntity entity);

    /**
     * 失败日志
     *
     * @param entity
     */
    void errorLog(ThirdApiLogEntity entity);

}
