package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.vo.query.ProductionOrderQueryVo;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 生产订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
public interface ProductionOrderService {


    /**
     * 分页查询生产订单字段
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ProductionOrderViewDto }>
     */
    PageInfo<ProductionOrderViewDto> queryPage(ProductionOrderQueryDto queryDto);

    /**
     * 通过id查询生产订单对象
     *
     * @param id 本我
     * @return {@link ProductionOrderViewDto }
     */
    ProductionOrderViewDto queryById(String id);

    /**
     * 更新生产订单
     *
     * @param orderList 审核过的生产订单
     */
    void updateProductionOrder(List<Order> orderList);

    /**
     * 手工关单
     *
     * @param productionOrderId 生产订单id
     */
    void finishProductionOrder(String productionOrderId);


    /**
     * 查询生产单对应销售订单详情
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object querySalesOrderDetail(ProductionOrderQueryDto queryDto);


    /**
     * 查询颜色汇总
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object queryColorSum(ProductionOrderQueryDto queryDto);

    /**
     * 查询国家汇总
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object queryCountrySum(ProductionOrderQueryDto queryDto);

    /**
     * 查询加数明细
     *
     * @param queryDto 查询dto
     * @return {@link Object }
     */
    Object queryAddQuantity(ProductionOrderQueryDto queryDto);


    /**
     * 同步bom
     *
     * @param queryDto 查询dto
     */
    void syncBom(ProductionOrderQueryDto queryDto);


    /**
     * 查询所有
     *
     * @param productionOrderId 生产订单id
     * @return {@link List }<{@link Map }<{@link String }, {@link String }>>
     */
    List<Map<String, String>> queryProductionOrderStageList(String productionOrderId);


    /**
     * 查询生产订单各个阶段的bom
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelBomViewDto }>
     */
    List<ModelBomViewDto> queryProductionBom(ProductionOrderQueryDto queryDto);

    /**
     * 同步生产订单到sap
     *
     * @param queryOrderDetailsDto 查询订单详情dto
     * @return {@link Boolean }
     */
    Boolean taSynProOrderToSap(ProductionOrderQueryDto queryOrderDetailsDto);

    /**
     * 获取模型代码下拉框数据
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link JSONObject }>
     */
    List<JSONObject> optionsModelCode(ProductionOrderQueryVo queryVo);

    /**
     * 获取模型代码下拉框数据-分页
     *
     * @param queryVo 模型代码查询vo
     * @return {@link List }<{@link JSONObject }>
     */
    PageInfo<JSONObject> optionsModelCodePage(ProductionOrderQueryVo queryVo);

    /**
     * 根据生产订单号刷新生产订单聚合数量
     *
     * @param productionNumbers 生产订单号列表
     */
    void refreshQuantitiesByNumbers(List<String> productionNumbers);

    /**
     * 生成生产制单
     *
     * @param queryVo 查询vo
     */
    void genMakingOrder(ProductionOrderQueryVo queryVo);
}
