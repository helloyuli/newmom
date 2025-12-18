package com.cnatii.mom.common.system.client;

import com.cnatii.mom.common.system.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.system.dto.query.SystemRemoteLogininforDto;
import com.cnatii.mom.common.system.dto.query.SystemRemoteOperLogDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 日志服务
 *
 * @author Lion Li
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.system.name}", path = "/remote/log", contextId = "RemoteLogClient")
public interface SystemRemoteLogClient {

    /**
     * 保存系统日志
     *
     * @param sysOperLog 日志实体
     */
    @PostMapping("/opr/save")
    void saveLog(@RequestBody SystemRemoteOperLogDto sysOperLog);

    /**
     * 保存访问记录
     *
     * @param sysLogininfor 访问实体
     */
    @PostMapping("/login/save")
    void saveLogininfor(@RequestBody SystemRemoteLogininforDto sysLogininfor);
}
