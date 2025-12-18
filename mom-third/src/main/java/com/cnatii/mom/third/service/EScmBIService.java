package com.cnatii.mom.third.service;

import com.cnatii.mom.third.entity.ThirdTransferSummary;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface EScmBIService {
    /**
     * *
     * 获取调转汇总信息
     *
     * @return
     */
    List<ThirdTransferSummary> getTransferSummaryList();

}
