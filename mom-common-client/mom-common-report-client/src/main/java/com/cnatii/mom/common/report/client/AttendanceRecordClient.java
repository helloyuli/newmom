package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.AttendanceRecordClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 人力考勤表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_attendance_record", contextId = "AttendanceRecordClient", fallback = AttendanceRecordClientFallback.class)
public interface AttendanceRecordClient {

}
