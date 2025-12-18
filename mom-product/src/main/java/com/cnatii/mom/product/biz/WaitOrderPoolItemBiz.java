package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.WaitOrderPoolItemAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 待排产订单池订单明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
public interface WaitOrderPoolItemBiz extends IService<WaitOrderPoolItem> {

    /**
     * 新增待排产订单池订单明细表信息
     *
     * @param addWaitOrderPoolItemDto 新增待排产订单池订单明细表信息
     * @return 新增待排产订单池订单明细表信息
     */
    Boolean add(WaitOrderPoolItemAddDto addWaitOrderPoolItemDto);


    /**
     * 批量新增待排产订单池订单明细表信息
     *
     * @param addWaitOrderPoolItemDtoList 批量新增待排产订单池订单明细表信息
     * @return 批量新增待排产订单池订单明细表信息
     */
    Boolean batchAdd(List<WaitOrderPoolItemAddDto> addWaitOrderPoolItemDtoList);


    /**
     * 更新待排产订单池订单明细表信息
     *
     * @param modifyWaitOrderPoolItemDto 更新待排产订单池订单明细表信息
     * @return 更新待排产订单池订单明细表信息
     */
    Boolean update(WaitOrderPoolItemModifyDto modifyWaitOrderPoolItemDto);


    /**
     * 删除待排产订单池订单明细表信息
     *
     * @param id 待排产订单池订单明细表Id
     * @return 删除待排产订单池订单明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据待排产订单池订单明细表ID查询待排产订单池订单明细表信息
     *
     * @param id 待排产订单池订单明细表ID
     * @return 根据待排产订单池订单明细表ID查询待排产订单池订单明细表信息
     */
    WaitOrderPoolItem queryById(String id);


    /**
     * 根据条件查询待排产订单池订单明细表 信息
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表 信息
     */
    WaitOrderPoolItem queryByModel(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto);


    /**
     * 查询待排产订单池订单明细表列表（不分页）
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表列表
     */
    List<WaitOrderPoolItem> queryList(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto);


    /**
     * 分页查询待排产订单池订单明细表列表
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表列表
     */
    PageInfo<WaitOrderPoolItemViewDto> queryWaitOrderPoolItemPage(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto);

    Integer sumOrderNumByModel(WaitOrderPoolItemQueryDto queryDto);
}
