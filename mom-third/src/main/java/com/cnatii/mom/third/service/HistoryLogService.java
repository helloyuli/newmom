package com.cnatii.mom.third.service;

import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public interface HistoryLogService {
    /**
     * 获取操作日志统计
     */
    List<UserUsedDailyAddDto> getHistoryLogStatistics(LocalDate date) throws IOException;
}
