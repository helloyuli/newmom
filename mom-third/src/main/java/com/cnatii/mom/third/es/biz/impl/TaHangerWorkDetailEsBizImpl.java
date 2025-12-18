package com.cnatii.mom.third.es.biz.impl;

import com.cnatii.mom.common.log.config.EsIndexConfig;
import com.cnatii.mom.third.es.biz.TaHangerWorkDetailEsBiz;
import com.cnatii.mom.third.es.dao.TaHangerWorkDetailDaoEs;
import com.cnatii.mom.third.es.entity.TaHangerWorkDetailEs;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * @author liyang
 */
@Service
public class TaHangerWorkDetailEsBizImpl implements TaHangerWorkDetailEsBiz {

    @Resource
    private TaHangerWorkDetailDaoEs dao;
    @Resource
    private EsIndexConfig config;

    @Override
    public Integer insertBatch(List<TaHangerWorkDetailEs> dataList) {
        return dao.insertBatch(dataList, config.getTaHangerWorkDetailIndex());
    }

    @Override
    public Integer insertBatch(List<TaHangerWorkDetailEs> dataList, String indexName) {
        return dao.insertBatch(dataList, indexName);
    }
}
