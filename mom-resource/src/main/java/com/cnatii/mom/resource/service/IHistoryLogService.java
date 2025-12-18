package com.cnatii.mom.resource.service;

import java.io.IOException;

public interface IHistoryLogService {
    /**
     * 获取操作日志统计
     */
    void getHistoryLogStatistics() throws IOException;
}
