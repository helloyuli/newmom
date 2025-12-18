package com.cnatii.mom.common.log.util;

import java.util.List;

/**
 * @className: Log
 * @description: 类描述
 * @author: zhuangwj
 * @date: 2021/12/6
 **/

public interface MesLogger {

    /**
     * 添加日志
     *
     * @param key
     * @param sourceObj
     */
    void infoLog(String key, Object sourceObj);

    /**
     * 批量添加日志
     *
     * @param key
     * @param list
     */
    void infoBatchLog(String key, List<?> list);

}
