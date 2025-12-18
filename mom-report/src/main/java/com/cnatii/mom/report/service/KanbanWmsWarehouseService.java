package com.cnatii.mom.report.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/**
 * <p>
 * 仓库看板
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
public interface KanbanWmsWarehouseService {


    /**
     * 查询仓库看板数据
     * @return
     */
    JSONObject queryWarehouseStatistics();

    /**
     * 查询待入库列表
     * @return
     */
    JSONArray queryWaitInputList();

    /**
     * 查询待出库列表
     * @return
     */
    JSONArray queryWaitOutList();

}
