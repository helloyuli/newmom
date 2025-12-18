package com.cnatii.mom.third.es.biz;


import com.cnatii.mom.third.es.entity.TaHangerWorkDetailEs;

import java.util.List;


/**
 * @author liyang
 */
public interface TaHangerWorkDetailEsBiz {

    /**
     * 批量保存
     *
     */
    Integer insertBatch(List<TaHangerWorkDetailEs> dataList);
    /**
     * 批量保存
     *
     */
    Integer insertBatch(List<TaHangerWorkDetailEs> dataList, String indexName);

}
