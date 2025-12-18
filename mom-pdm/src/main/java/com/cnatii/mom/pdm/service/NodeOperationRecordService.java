package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.pdm.vo.query.NodeOperationRecordQueryVo;

import java.util.List;

/**
 * <p>
 * 打样任务-色组节点操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
public interface NodeOperationRecordService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/02/11 11:01:36
     */
    Boolean add(NodeOperationRecordAddDto addDto);

    /**
     * 查询等待确认按钮
     *
     * @param queryVo 查询vo
     * @return {@link List<JSONObject> }
     * @author lifuhao
     * @date 2025/02/11 11:01:36
     */
    List<JSONObject> queryWaitColorList(NodeOperationRecordQueryVo queryVo);
}
