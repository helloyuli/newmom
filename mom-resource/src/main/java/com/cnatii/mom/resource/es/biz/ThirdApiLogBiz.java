package com.cnatii.mom.resource.es.biz;


import com.cnatii.mom.resource.es.entity.ThirdApiLog;

import java.util.List;


/**
 * @author liyang
 */
public interface ThirdApiLogBiz {

    /**
     * 批量保存
     *
     * @param thirdApiLogList
     * @return
     */
    Integer insertBatch(List<ThirdApiLog> thirdApiLogList);

    /**
     * 保存
     *
     * @param thirdApiLog
     * @return
     */
    Integer insert(ThirdApiLog thirdApiLog);

    /**
     * 根据id查询
     *
     * @param id
     * @return
     */
    ThirdApiLog selectById(String id);

    /**
     * 批量查询
     *
     * @param
     * @return
     */
    List<ThirdApiLog> selectList(Integer page, Integer size, String carrierCode, String requestUrl);

    /**
     * 查询总数
     *
     * @param size
     * @return
     */
    List<ThirdApiLog> selectListSize(Integer size);

    /**
     * 批量更新
     *
     * @param thirdApiLogList
     * @return
     */
    Integer updateBatchById(List<ThirdApiLog> thirdApiLogList);
}
