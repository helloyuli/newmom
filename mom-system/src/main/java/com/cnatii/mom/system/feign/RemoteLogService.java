package com.cnatii.mom.system.feign;

import com.cnatii.mom.common.system.dto.query.SystemRemoteLogininforDto;
import com.cnatii.mom.common.system.dto.query.SystemRemoteOperLogDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 日志服务
 *
 * @author Lion Li
 */
@RestController
@RequestMapping("/remote/log")
public interface RemoteLogService {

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
