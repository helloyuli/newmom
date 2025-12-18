package com.cnatii.mom.common.log.util;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.TimerTask;

/**
 * @className: EsLogger
 * @description: 类描述
 * @author: zhuangwj
 * @date: 2021/12/6
 **/
@Slf4j
public class EsLogger implements MesLogger {

    private EsClientUtil clientUtil;

    private AsyncManager asyncManager;

    public EsLogger(EsClientUtil esClientUtil, AsyncManager asyncManager) {
        this.clientUtil = esClientUtil;
        this.asyncManager = asyncManager;
    }

    @Override
    public void infoLog(String key, Object sourceObj) {
        asyncManager.execute(new TimerTask() {
            @Override
            public void run() {
                try {
                    clientUtil.addDocument(key, sourceObj, null);
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                    Thread.currentThread().interrupt();
                }
            }
        });
    }

    @Override
    public void infoBatchLog(String key, List<?> list) {
        asyncManager.execute(new TimerTask() {
            @Override
            public void run() {
                try {
                    clientUtil.bulkAddDocument(key, list);
                } catch (Exception e) {
                    log.error(e.getMessage(), e);
                    Thread.currentThread().interrupt();
                }
            }
        });
    }

}
