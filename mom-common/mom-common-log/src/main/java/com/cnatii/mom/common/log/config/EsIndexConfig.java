package com.cnatii.mom.common.log.config;

import cn.hutool.core.date.DateUtil;
import com.cnatii.mom.common.log.constant.LogConstant;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Date;

/**
 * @className: EsIndexConfig
 * @description: 类描述
 * @author: zhuangwj
 * @date: 2021/11/11
 **/

@Component
@ConfigurationProperties(prefix = "spring.elasticsearch.rest")
@Data
@Slf4j
public class EsIndexConfig {

    private String indexName;

    private String username;

    private String password;

    private String uris;

    @PostConstruct
    private void init() {
        log.info("to do EsIndexConfig.init()");
    }

    public String getHistoryLogIndex() {
        return indexName + LogConstant.HISTORY_LOG + getDateSuffix();
    }

    public String getHistoryLogIndex(LocalDate date) {
        return indexName + LogConstant.HISTORY_LOG + "_" + DateUtil.format(date.atStartOfDay(), "yyyy_MM");
    }

    public String getGatewayLogIndex() {
        return indexName + LogConstant.GATEWAY_LOG_INDEX + getDateSuffix();
    }

    public String getThirdApiLogIndex() {
        return indexName + LogConstant.THIRD_API_LOG_INDEX + getDateSuffix();
    }

    public String getHangerLogIndex() {
        return indexName + LogConstant.HANGER_API_LOG_INDEX + getDateSuffix();
    }

    public String getQueryHangerLogIndex() {
        return indexName + LogConstant.HANGER_API_LOG_INDEX + "_*";
    }

    public String getBusinessLogIndex() {
        return indexName + LogConstant.BUSINESS_LOG_INDEX + getDateSuffix();
    }

    public String getLoginLogIndex() {
        return indexName + LogConstant.LOGGIN_LOG_INDEX + getDateSuffix();
    }

    /**
     * 获取同安吊挂产量明细索引（按月分片）
     *
     * @param date 日期
     * @return 索引名称
     */
    public String getTaHangerWorkDetailIndex(LocalDate date) {
        return indexName + "_ta_hanger_work_detail_" + DateUtil.format(date.atStartOfDay(), "yyyy_MM");
    }

    /**
     * 获取同安吊挂产量明细索引（当前月）
     *
     * @return 索引名称
     */
    public String getTaHangerWorkDetailIndex() {
        return getTaHangerWorkDetailIndex(LocalDate.now());
    }

    /**
     * 获取同安吊挂产量明细索引（通配符，用于查询所有月份）
     *
     * @return 索引名称
     */
    public String getTaHangerWorkDetailIndexPattern() {
        return indexName + "_ta_hanger_work_detail_*";
    }

    /**
     * 获取时间后缀
     */
    private String getDateSuffix() {
        return "_" + DateUtil.format(new Date(), "yyyy_MM");
    }

}
