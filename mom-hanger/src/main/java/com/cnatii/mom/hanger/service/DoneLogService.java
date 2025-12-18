package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.entity.DoneLog;
import com.cnatii.mom.hanger.vo.query.DoneLogCarrierQueryVo;

import java.util.List;

/**
 * <p>
 * 吊挂完工流水表信息 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-02
 */
public interface DoneLogService {

    boolean putQuantity(String date);

    /**
     * 查询吊挂已完成/未完成流水表信息列表
     *
     * @param queryVo 查询吊挂完工流水表信息vo
     * @return 吊挂完工流水表信息列表
     */
    List<DoneLog> queryByCarrier(DoneLogCarrierQueryVo queryVo);
}
