package com.cnatii.mom.system.feign.impl;

import com.cnatii.mom.common.core.utils.MapstructUtils;
import com.cnatii.mom.common.system.dto.query.SystemRemoteLogininforDto;
import com.cnatii.mom.common.system.dto.query.SystemRemoteOperLogDto;
import com.cnatii.mom.system.feign.RemoteLogService;
import com.cnatii.mom.system.service.LogininforService;
import com.cnatii.mom.system.service.OperLogService;
import com.cnatii.mom.system.vo.sysvbo.bo.SysLogininforBo;
import com.cnatii.mom.system.vo.sysvbo.bo.SysOperLogBo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 操作日志记录
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Service
public class RemoteLogServiceImpl implements RemoteLogService {

    private final OperLogService operLogService;
    private final LogininforService logininforService;

    @Override
    public void saveLog(SystemRemoteOperLogDto systemRemoteOperLogDto) {
        SysOperLogBo sysOperLogBo = MapstructUtils.convert(systemRemoteOperLogDto, SysOperLogBo.class);
        operLogService.insertOperlog(sysOperLogBo);
    }

    @Override
    public void saveLogininfor(SystemRemoteLogininforDto systemRemoteLogininforDto) {
        SysLogininforBo sysLogininforBo = MapstructUtils.convert(systemRemoteLogininforDto, SysLogininforBo.class);
        logininforService.insertLogininfor(sysLogininforBo);
    }
}
