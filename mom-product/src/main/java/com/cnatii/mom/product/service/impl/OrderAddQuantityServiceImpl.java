package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.enums.product.OrderBatchEnum;
import com.cnatii.mom.common.product.dto.add.OrderAddQuantityAddDto;
import com.cnatii.mom.common.product.dto.query.OrderAddQuantityQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.biz.OrderAddQuantityBiz;
import com.cnatii.mom.product.biz.OrderColorPriceBiz;
import com.cnatii.mom.product.entity.OrderAddQuantity;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.cnatii.mom.product.entity.ProductionOrder;
import com.cnatii.mom.product.service.OrderAddQuantityService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 销售订单加数表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Service
public class OrderAddQuantityServiceImpl implements OrderAddQuantityService {

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private OrderAddQuantityBiz orderAddQuantityBiz;

    @Resource
    private OrderColorPriceBiz orderColorPriceBiz;

    @Override
    public List<OrderAddQuantity> addOrderAddQuantity(List<OrderViewDto> orderList, ProductionOrder productionOrder) {
        if (CollUtil.isEmpty(orderList)) {
            return null;
        }
        // 检查是否已经生成了加数，如果已存在则直接返回
        // 优先根据开发款号查询
        String developmentStyleNo = orderList.stream()
                .map(OrderViewDto::getDevelopmentStyleNo)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null);
        List<OrderAddQuantity> existingAddQuantities = findExistingOrderAddQuantities(developmentStyleNo, productionOrder);
        if (CollUtil.isNotEmpty(existingAddQuantities)) {
            return existingAddQuantities;
        }
        //如果当前没有正式单，则不生成加数
        List<OrderViewDto> checkList = orderList.stream().filter(i -> OrderBatchEnum.OFFICIAL_ORDER.getName().equals(i.getOrderBatchName())).toList();
        if (CollUtil.isEmpty(checkList)) {
            return null;
        }

        //订单做键值对
        Map<String, OrderViewDto> orderMap = orderList.stream().filter(i -> "正式订单".equals(i.getOrderBatchName())).collect(Collectors.toMap(OrderViewDto::getId, Function.identity()));

        //获取订单对应的款
        List<String> modelIdList = orderList.stream().map(OrderViewDto::getStyleId).distinct().toList();
        Map<String, ModelViewDto> modelViewMap = commonLogic.getModelViewMap(modelIdList);
        if (CollUtil.isEmpty(modelViewMap)) {
            return null;
        }

        //获取当前订单的货号表
        List<OrderColorPrice> orderColorPrices = orderColorPriceBiz.queryList(OrderColorPriceQueryDto.builder()
                .orderIdList(new ArrayList<>(orderMap.keySet()))
                .build());
        if (CollUtil.isEmpty(orderColorPrices)) {
            return null;
        }

        // 根据生产订单的套装标识过滤颜色价格数据
        // 修复：支持包含多个套装的货号记录
        // 如果productionOrder的suit是T1，则保留articleNoSuitJoint为"T1-1"或"T1-1,T2-1"等包含T1的记录
        String suitFilter = productionOrder.getSuit();
        if (StrUtil.isNotBlank(suitFilter)) {
            orderColorPrices = orderColorPrices.stream()
                    .filter(ocp -> {
                        String articleNoSuitJoint = ocp.getArticleNoSuitJoint();
                        if (articleNoSuitJoint == null) {
                            return false;
                        }
                        // 拆分套装组合（如"T1-1,T2-1" -> ["T1-1", "T2-1"]）
                        String[] suitParts = articleNoSuitJoint.split(",");
                        // 修复：支持包含多个套装的货号记录
                        // 检查该货号记录中是否包含当前生产订单对应的套装
                        for (String suitPart : suitParts) {
                            if (suitPart.trim().startsWith(suitFilter + "-")) {
                                return true;
                            }
                        }
                        return false;
                    })
                    .collect(Collectors.toList());
        }

        Map<String, List<OrderColorPrice>> grouped = orderColorPrices.stream()
                .filter(ocp -> ocp.getArticleNoSuitJoint() != null)
                .collect(Collectors.groupingBy(OrderColorPrice::getArticleNoSuitJoint, Collectors.toList()));
        if (CollUtil.isEmpty(grouped)) {
            return null;
        }
        List<OrderAddQuantityAddDto> batchAddList = getOrderAddQuantityAddDtos(productionOrder, grouped, modelViewMap, developmentStyleNo);

        if (CollUtil.isEmpty(batchAddList)) {
            return null;
        }

        return orderAddQuantityBiz.batchAdd(batchAddList);
    }


    /**
     * 获取订单加数
     *
     * @param developmentStyleNo 开发款号
     * @param productionOrder    生产订单
     * @return {@link List }<{@link OrderAddQuantity }>
     */
    private List<OrderAddQuantity> findExistingOrderAddQuantities(String developmentStyleNo, ProductionOrder productionOrder) {
        OrderAddQuantityQueryDto queryDto = OrderAddQuantityQueryDto.builder()
                .developmentStyleNo(developmentStyleNo).productionOrderId(productionOrder.getId()).build();

        // 回退到根据生产订单ID查询
        return orderAddQuantityBiz.queryOrderAddList(queryDto);
    }

    private static List<OrderAddQuantityAddDto> getOrderAddQuantityAddDtos(ProductionOrder productionOrder, Map<String, List<OrderColorPrice>> grouped, Map<String, ModelViewDto> modelViewMap, String developmentStyleNo) {
        List<OrderAddQuantityAddDto> batchAddList = new ArrayList<>();
        grouped.forEach((articleNoSuitJoint, colorPrices) -> {
            OrderColorPrice orderColorPrice = colorPrices.get(0);
            ModelViewDto modelViewDto = modelViewMap.get(orderColorPrice.getStyleId());
            if (modelViewDto == null) {
                return;
            }

            OrderAddQuantityAddDto tmpAdd = new OrderAddQuantityAddDto();
            tmpAdd.setProductionOrderId(productionOrder.getId());
            tmpAdd.setProductionOrderNumber(productionOrder.getProductionNumber());
            tmpAdd.setStyleId(productionOrder.getModelId());
            tmpAdd.setModelCode(productionOrder.getModelCode());
            tmpAdd.setArticleNo(orderColorPrice.getArticleNo());
            tmpAdd.setColour(orderColorPrice.getColour());
            tmpAdd.setDevelopmentStyleNo(developmentStyleNo);
            tmpAdd.setArticleNoSuitJoint(orderColorPrice.getArticleNoSuitJoint());
            tmpAdd.setNumber(0L);
            initMeasuresAndNumber(modelViewDto, tmpAdd);

            if (StrUtil.isNotBlank(tmpAdd.getMeasures()) && tmpAdd.getNumber() > 0L) {
                batchAddList.add(tmpAdd);
            }
        });
        return batchAddList;
    }

    private static void initMeasuresAndNumber(ModelViewDto modelViewDto, OrderAddQuantityAddDto tmpAdd) {
        String sex = modelViewDto.getSexDictionaryDetailName();
        if (!("男".equals(sex) || "女".equals(sex))) {
            sex = "男";
        }
        String brand = modelViewDto.getBrandName();
        String styleClassify = modelViewDto.getStyleClassifyName();
        String sourceTypeName = Source.getNameByCode(modelViewDto.getSourceType());

        boolean isFila = "斐乐".equals(brand);

        if (styleClassify.contains("羽绒服") || styleClassify.contains("冲锋衣")) {
            if (("安踏".equals(brand) || "冠军".equals(brand)) && "赞助MES".equals(sourceTypeName)) {
                tmpAdd.setMeasures("男".equals(sex) ? "XL" : "M");
                tmpAdd.setNumber(6L);
            } else {
                tmpAdd.setMeasures("男".equals(sex) ? "L" : "M");
                tmpAdd.setNumber(6L);
            }
        } else {
            // 品名不包含羽绒服或冲锋衣
            if (isFila) {
                // 品牌=斐乐，不论数据源来自哪里，统一：性别为男，则尺码"L"+3件；性别为女，则尺码"M"+3件
                tmpAdd.setMeasures("男".equals(sex) ? "L" : "M");
                tmpAdd.setNumber(3L);
            } else if ("安踏".equals(brand) || "冠军".equals(brand)) {
                // 品牌=安踏 (包括冠军)
                if ("赞助MES".equals(sourceTypeName)) {
                    // 当订单来源=赞助MES，性别为男，则尺码"L"+1件；性别为女，则尺码"M"+1件
                    tmpAdd.setMeasures("男".equals(sex) ? "L" : "M");
                    tmpAdd.setNumber(1L);
                } else {
                    // 当订单来源!=赞助MES，性别为男，则尺码"XL"+1件；性别为女，则尺码"M"+1件
                    tmpAdd.setMeasures("男".equals(sex) ? "XL" : "M");
                    tmpAdd.setNumber(1L);
                }
            } else {
                // 其他品牌保持原有逻辑
                if ("赞助MES".equals(sourceTypeName)) {
                    tmpAdd.setMeasures("男".equals(sex) ? "L" : "M");
                    tmpAdd.setNumber(1L);
                } else {
                    tmpAdd.setMeasures("男".equals(sex) ? "L" : "M");
                    tmpAdd.setNumber(5L);
                }
            }
        }
    }
}
