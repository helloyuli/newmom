package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ProductionOrder;
import com.cnatii.mom.product.vo.query.MakingOrderQueryVo;

import java.util.List;

/**
 * <p>
 * 生产制单表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
public interface MakingOrderService {

    /**
     * 生成 生产制单
     *
     * @param productionOrderList
     * @param modelAnalysisList
     */
    void genMakingOrder(List<ProductionOrder> productionOrderList, List<ModelAnalysis> modelAnalysisList);

    /**
     * 查询生产制单详情
     *
     * @param queryDto 查询参数
     * @return 表格格式的制单详情数据
     */
    Object queryMakingOrderDetail(MakingOrderQueryDto queryDto);

    /**
     *  新增对应工序版本
     *
     * @param modifyDto 修改参数
     */
    void addAnalysisVersion(MakingOrderModifyDto modifyDto);

    /**
     *  查询对应工序版本
     *
     * @param queryMakingOrderDto 查询参数
     * @return {@link List }<{@link JSONObject }>
     */
    List<JSONObject> queryAnalysisVersion(MakingOrderQueryDto queryMakingOrderDto);

    /**
     *  查询生产制单详情
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object queryProductionOrderDetail(MakingOrderQueryDto queryDto);

    /**
     *  生产制单保存接口
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    Boolean addMakingOrder(String param);
}
