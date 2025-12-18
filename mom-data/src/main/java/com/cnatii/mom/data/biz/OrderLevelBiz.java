package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.data.entity.OrderLevel;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 订单系数 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface OrderLevelBiz extends IService<OrderLevel> {

    /**
     * 新增订单系数信息
     *
     * @param addOrderLevelDto 新增订单系数信息
     * @return 新增订单系数信息
     */
    Boolean add(DataOrderLevelAddDto addOrderLevelDto);


    /**
     * 批量新增订单系数信息
     *
     * @param addOrderLevelDtoList 批量新增订单系数信息
     * @return 批量新增订单系数信息
     */
    Boolean batchAdd(List<DataOrderLevelAddDto> addOrderLevelDtoList);


    /**
     * 更新订单系数信息
     *
     * @param modifyOrderLevelDto 更新订单系数信息
     * @return 更新订单系数信息
     */
    Boolean update(DataOrderLevelModifyDto modifyOrderLevelDto);


    /**
     * 删除订单系数信息
     *
     * @param id 订单系数Id
     * @return 删除订单系数信息
     */
    Boolean delete(String id);


    /**
     * 根据订单系数ID查询订单系数信息
     *
     * @param id 订单系数ID
     * @return 根据订单系数ID查询订单系数信息
     */
    OrderLevel queryById(String id);


    /**
     * 根据条件查询订单系数 信息
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数 信息
     */
    OrderLevel queryByModel(DataOrderLevelQueryDto queryOrderLevelDto);


    /**
     * 查询订单系数列表（不分页）
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数列表
     */
    List<OrderLevel> queryList(DataOrderLevelQueryDto queryOrderLevelDto);


    /**
     * 分页查询订单系数列表
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数列表
     */
    PageInfo<DataOrderLevelViewDto> queryOrderLevelPage(DataOrderLevelQueryDto queryOrderLevelDto);

}
