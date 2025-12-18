package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.product.biz.LineUsageSummaryBiz;
import com.cnatii.mom.product.entity.LineUsageSummary;
import com.cnatii.mom.product.service.LineUsageSummaryService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 线用量核算 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Service
public class LineUsageSummaryServiceImpl implements LineUsageSummaryService {


    @Resource
    private LineUsageSummaryBiz biz;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean modifyIncreasingAmount(List<String> idList, BigDecimal increasingAmount) {
        List<LineUsageSummary> list = biz.listByIds(idList);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("未找到该数据");
        }

        if (list.size() != idList.size()) {
            throw new ServiceException("未找到该数据");
        }
        if (increasingAmount == null) {
            throw new ServiceException("请输入正确的增量");
        }


        List<LineUsageSummary> updateList = list.stream().map(lineUsageSummary -> LineUsageSummary.builder()
                .id(lineUsageSummary.getId())
                .increasingAmount(increasingAmount).build()).toList();

        return biz.updateBatchById(updateList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean audit(List<String> idList, Integer auditStatus) {
        List<LineUsageSummary> list = biz.listByIds(idList);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("未找到该数据");
        }

        if (list.size() != idList.size()) {
            throw new ServiceException("未找到该数据");
        }

        if (auditStatus == null) {
            throw new ServiceException("请输入正确的审核状态");
        }

        List<LineUsageSummary> updateList = list.stream().map(lineUsageSummary -> LineUsageSummary.builder()
                .id(lineUsageSummary.getId())
                .auditStatus(auditStatus)
                .auditTime(auditStatus == 1 ? null : LocalDateTime.now())
                .build()
        ).toList();

        return biz.updateBatchById(updateList);
    }
}
