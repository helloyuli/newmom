package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderColorPriceAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderColorPriceModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderColorPriceQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderColorPriceViewDto;
import com.cnatii.mom.product.entity.OrderColorPrice;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单颜色金额表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface OrderColorPriceBiz extends IService<OrderColorPrice> {

    /**
     * 新增销售订单颜色金额表信息
     *
     * @param addOrderColorPriceDto 新增销售订单颜色金额表信息
     * @return 新增销售订单颜色金额表信息
     */
    Boolean add(OrderColorPriceAddDto addOrderColorPriceDto);


    /**
     * 批量新增销售订单颜色金额表信息
     *
     * @param addOrderColorPriceDtoList 批量新增销售订单颜色金额表信息
     * @return 批量新增销售订单颜色金额表信息
     */
    List<OrderColorPrice> batchAdd(List<OrderColorPriceAddDto> addOrderColorPriceDtoList);


    /**
     * 更新销售订单颜色金额表信息
     *
     * @param modifyOrderColorPriceDto 更新销售订单颜色金额表信息
     * @return 更新销售订单颜色金额表信息
     */
    Boolean update(OrderColorPriceModifyDto modifyOrderColorPriceDto);


    /**
     * 删除销售订单颜色金额表信息
     *
     * @param id 销售订单颜色金额表Id
     * @return 删除销售订单颜色金额表信息
     */
    Boolean delete(String id);


    /**
     * 根据销售订单颜色金额表ID查询销售订单颜色金额表信息
     *
     * @param id 销售订单颜色金额表ID
     * @return 根据销售订单颜色金额表ID查询销售订单颜色金额表信息
     */
    OrderColorPrice queryById(String id);


    /**
     * 根据条件查询销售订单颜色金额表 信息
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表 信息
     */
    OrderColorPrice queryByModel(OrderColorPriceQueryDto queryOrderColorPriceDto);


    /**
     * 查询销售订单颜色金额表列表（不分页）
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表列表
     */
    List<OrderColorPrice> queryList(OrderColorPriceQueryDto queryOrderColorPriceDto);


    /**
     * 分页查询销售订单颜色金额表列表
     *
     * @param queryOrderColorPriceDto 查询销售订单颜色金额表dto
     * @return 销售订单颜色金额表列表
     */
    PageInfo<OrderColorPriceViewDto> queryOrderColorPricePage(OrderColorPriceQueryDto queryOrderColorPriceDto);

}
