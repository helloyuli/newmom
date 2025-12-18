package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.OrderEfficiency;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 订单时效信息 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface OrderEfficiencyBiz extends IService<OrderEfficiency> {

    /**
     * 新增订单时效信息信息
     *
     * @param addOrderEfficiencyDto 新增订单时效信息信息
     * @return 新增订单时效信息信息
     */
    Boolean add(OrderEfficiencyAddDto addOrderEfficiencyDto);


    /**
     * 批量新增订单时效信息信息
     *
     * @param addOrderEfficiencyDtoList 批量新增订单时效信息信息
     * @return 批量新增订单时效信息信息
     */
    Boolean batchAdd(List<OrderEfficiencyAddDto> addOrderEfficiencyDtoList);


    /**
     * 更新订单时效信息信息
     *
     * @param modifyOrderEfficiencyDto 更新订单时效信息信息
     * @return 更新订单时效信息信息
     */
    Boolean update(OrderEfficiencyModifyDto modifyOrderEfficiencyDto);


    /**
     * 删除订单时效信息信息
     *
     * @param id 订单时效信息Id
     * @return 删除订单时效信息信息
     */
    Boolean delete(String id);


    /**
     * 根据订单时效信息ID查询订单时效信息信息
     *
     * @param id 订单时效信息ID
     * @return 根据订单时效信息ID查询订单时效信息信息
     */
    OrderEfficiency queryById(String id);


    /**
     * 根据条件查询订单时效信息 信息
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息 信息
     */
    OrderEfficiency queryByModel(OrderEfficiencyQueryDto queryOrderEfficiencyDto);


    /**
     * 查询订单时效信息列表（不分页）
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息列表
     */
    List<OrderEfficiency> queryList(OrderEfficiencyQueryDto queryOrderEfficiencyDto);


    /**
     * 分页查询订单时效信息列表
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息列表
     */
    PageInfo<OrderEfficiencyViewDto> queryOrderEfficiencyPage(OrderEfficiencyQueryDto queryOrderEfficiencyDto);


    /**
     * 批量删除
     *
     * @param collect 收集
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 10:05:19
     */
    Boolean batchDelete(List<String> collect);
}
