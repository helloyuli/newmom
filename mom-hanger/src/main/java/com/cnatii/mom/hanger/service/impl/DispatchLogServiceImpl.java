package com.cnatii.mom.hanger.service.impl;


import com.cnatii.mom.common.hanger.dto.add.DispatchLogAddDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.hanger.biz.DispatchLogBiz;
import com.cnatii.mom.hanger.service.DispatchLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * <p>
 * 派工日志表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Service
public class DispatchLogServiceImpl implements DispatchLogService {

    @Resource
    private DispatchLogBiz biz;

    /**
     * 保存日志
     *
     * @param dispatchId  调度ID
     * @param operateInfo 操作信息
     */
    @Override
    public void saveLog(String dispatchId, String operateInfo) {
        DispatchLogAddDto tmpAdd = new DispatchLogAddDto();
        tmpAdd.setDispatchId(dispatchId);
        tmpAdd.setOperateInfo(operateInfo);
        tmpAdd.setOperator(LoginHelper.getUserId());
        tmpAdd.setOperatorName(LoginHelper.getUsername());
        tmpAdd.setOperateTime(LocalDateTime.now());
        biz.add(tmpAdd);
    }
}
