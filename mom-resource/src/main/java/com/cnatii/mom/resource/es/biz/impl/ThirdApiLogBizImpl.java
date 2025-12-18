package com.cnatii.mom.resource.es.biz.impl;

import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.resource.es.biz.ThirdApiLogBiz;
import com.cnatii.mom.resource.es.dao.ThirdApiLogEsMapper;
import com.cnatii.mom.resource.es.entity.ThirdApiLog;
import jakarta.annotation.Resource;
import org.dromara.easyes.core.conditions.select.LambdaEsQueryWrapper;
import org.dromara.easyes.core.core.EsWrappers;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * @author liyang
 */
@Service
public class ThirdApiLogBizImpl implements ThirdApiLogBiz {

    @Resource
    private ThirdApiLogEsMapper thirdApiLogEsMapper;
    @Resource
    private EsIndexConfig config;

    @Override
    public Integer insertBatch(List<ThirdApiLog> thirdApiLogList) {
        return thirdApiLogEsMapper.insertBatch(thirdApiLogList, config.getHangerLogIndex());
    }

    @Override
    public Integer insert(ThirdApiLog thirdApiLog) {
        return thirdApiLogEsMapper.insert(thirdApiLog, config.getHangerLogIndex());
    }

    @Override
    public ThirdApiLog selectById(String id) {
        return thirdApiLogEsMapper.selectById(id);
    }

    @Override
    public List<ThirdApiLog> selectList(Integer page, Integer size, String carrierCode, String requestUrl) {
        LambdaEsQueryWrapper<ThirdApiLog> wrapper = new LambdaEsQueryWrapper<>();
        wrapper.indexName(config.getQueryHangerLogIndex());
        if (CommonStringUtils.isNotEmpty(carrierCode)) {
            wrapper.matchPhrase(ThirdApiLog::getQueryParams, carrierCode);
        }
        if (CommonStringUtils.isNotEmpty(requestUrl)) {
            wrapper.eq(ThirdApiLog::getRequestUrl, requestUrl);
        }
        wrapper.orderByDesc(ThirdApiLog::getCreateTime).limit(page, size);
        return thirdApiLogEsMapper.selectList(wrapper);
    }

    @Override
    public List<ThirdApiLog> selectListSize(Integer size) {
        return EsWrappers.lambdaChainQuery(thirdApiLogEsMapper).indexName(config.getQueryHangerLogIndex()).orderByDesc(ThirdApiLog::getCreateTime).limit(size).list();
    }

    @Override
    public Integer updateBatchById(List<ThirdApiLog> thirdApiLogList) {
        return thirdApiLogEsMapper.updateBatchByIds(thirdApiLogList);
    }

}
