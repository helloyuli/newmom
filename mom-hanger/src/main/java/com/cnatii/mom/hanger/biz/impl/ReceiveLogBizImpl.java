package com.cnatii.mom.hanger.biz.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.hanger.biz.ReceiveLogBiz;
import com.cnatii.mom.hanger.dao.ReceiveLogDao;
import com.cnatii.mom.hanger.entity.ReceiveLog;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-29
 */
@Service
@RequiredArgsConstructor
public class ReceiveLogBizImpl extends ServiceImpl<ReceiveLogDao, ReceiveLog> implements ReceiveLogBiz {

    private final ReceiveLogDao receiveLogDao;

    @Override
    public Integer queryArticleNoListSum(String lineId, List<String> articleNoList) {
        return receiveLogDao.queryArticleNoListSum(lineId, articleNoList);
    }
}
