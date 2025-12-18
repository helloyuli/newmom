package com.cnatii.mom.hanger.service;

/**
 * <p>
 * 派工日志表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchLogService {

    /**
     * 保存日志
     *
     * @param dispatchId  调度ID
     * @param operateInfo 操作信息
     */
    void saveLog(String dispatchId, String operateInfo);
}
