package com.cnatii.mom.common.log.service;

/**
 * @className: EsBusinessLogService
 * @description: 业务日志
 * @author: laiweifeng
 * @date: 2021/11/24
 **/
public interface EsBusinessLogService {

    /**
     * 常规日志
     *
     * @param clazz
     * @param method
     */
    void infoLog(Class<?> clazz, String method, String message);

    /**
     * 常规日志
     *
     * @param clazz   类
     * @param method  方法
     * @param message 消息
     * @param remark  备注
     */
    void infoLog(Class<?> clazz, String method, String message, String remark);

    /**
     * 异常日志
     *
     * @param clazz
     * @param method
     * @param message
     */
    void errorLog(Class<?> clazz, String method, String message);

    /**
     * 异常日志
     *
     * @param clazz   类
     * @param method  方法
     * @param message 消息
     * @param remark  备注
     */
    void errorLog(Class<?> clazz, String method, String message, String remark);

    /**
     * @param className
     * @param method
     * @param level
     * @param message
     * @param remark
     */
    void log(String className, String method, String level, String message, String remark);

}
