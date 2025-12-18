package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.WaitOrderPool;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.WaitOrderPoolAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 待排产订单池主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
public interface WaitOrderPoolBiz extends IService<WaitOrderPool> {

    /**
     * 新增待排产订单池主表信息
     *
     * @param addWaitOrderPoolDto 新增待排产订单池主表信息
     * @return 新增待排产订单池主表信息
     */
    Boolean add(WaitOrderPoolAddDto addWaitOrderPoolDto);


    /**
     * 批量新增待排产订单池主表信息
     *
     * @param addWaitOrderPoolDtoList 批量新增待排产订单池主表信息
     * @return 批量新增待排产订单池主表信息
     */
    Boolean batchAdd(List<WaitOrderPoolAddDto> addWaitOrderPoolDtoList);


    /**
     * 更新待排产订单池主表信息
     *
     * @param modifyWaitOrderPoolDto 更新待排产订单池主表信息
     * @return 更新待排产订单池主表信息
     */
    Boolean update(WaitOrderPoolModifyDto modifyWaitOrderPoolDto);


    /**
     * 删除待排产订单池主表信息
     *
     * @param id 待排产订单池主表Id
     * @return 删除待排产订单池主表信息
     */
    Boolean delete(String id);


    /**
     * 根据待排产订单池主表ID查询待排产订单池主表信息
     *
     * @param id 待排产订单池主表ID
     * @return 根据待排产订单池主表ID查询待排产订单池主表信息
     */
    WaitOrderPool queryById(String id);


    /**
     * 根据条件查询待排产订单池主表 信息
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表 信息
     */
    WaitOrderPool queryByModel(WaitOrderPoolQueryDto queryWaitOrderPoolDto);


    /**
     * 查询待排产订单池主表列表（不分页）
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表列表
     */
    List<WaitOrderPool> queryList(WaitOrderPoolQueryDto queryWaitOrderPoolDto);


    /**
     * 分页查询待排产订单池主表列表
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表列表
     */
    PageInfo<WaitOrderPoolViewDto> queryWaitOrderPoolPage(WaitOrderPoolQueryDto queryWaitOrderPoolDto);

}
