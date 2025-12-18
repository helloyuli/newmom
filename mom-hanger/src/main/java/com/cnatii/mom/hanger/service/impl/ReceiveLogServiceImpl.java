package com.cnatii.mom.hanger.service.impl;

import com.cnatii.mom.hanger.dao.ReceiveLogDao;
import com.cnatii.mom.hanger.entity.ReceiveLog;
import com.cnatii.mom.hanger.service.ReceiveLogService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 领裁日志 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Service
public class ReceiveLogServiceImpl implements ReceiveLogService {
    @Resource
    private ReceiveLogDao receiveLogDao;

    /**
     * 添加领裁日志
     *
     * @param log 领裁日志
     * @return 是否添加成功
     */
    @Override
    public Boolean addReceiveLog(ReceiveLog log) {
        int count = receiveLogDao.insert(log);

        return count > 0;
    }
}
