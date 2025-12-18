package com.cnatii.mom.third.service;

import com.cnatii.mom.third.thirdparty.tahanger.WorkDetailVo;

import java.util.List;

/**
 * <p>
 * 同安吊挂产量明细ES服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-11
 */
public interface TaHangerBusinessService {

    /**
     * 批量保存产量明细数据到ES
     *
     * @param workDetailVoList 产量明细数据列表
     * @param tenantId         租户ID
     * @return 是否成功
     */
    Boolean batchSaveToEs(List<WorkDetailVo> workDetailVoList, String tenantId);
}

