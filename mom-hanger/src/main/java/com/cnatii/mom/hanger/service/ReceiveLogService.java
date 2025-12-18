package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.entity.ReceiveLog;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
public interface ReceiveLogService {

    /**
     * 添加领裁日志
     *
     * @param log 领裁日志
     * @return 是否添加成功
     */
    Boolean addReceiveLog(ReceiveLog log);
}
