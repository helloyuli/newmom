package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 订单系数 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface OrderLevelService {


    /**
     * 新增订单系数
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertOrderLevel(DataOrderLevelAddDto addDto);


    /**
     * 修改订单系数
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateOrderLevel(DataOrderLevelModifyDto modifyDto);

    /**
     *  同安-新增订单系数
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    Boolean taInsertOrderLevel(DataOrderLevelAddDto addDto);

    /**
     *  同安-更新订单系数
     *
     * @param modifyDto  修改dto
     * @return {@link Boolean }
     */
    Boolean taUpdateOrderLevel(DataOrderLevelModifyDto modifyDto);

    /**
     *  同安-查询订单系数
     *
     * @param queryOrderLevelDto 查询dto
     * @return {@link PageInfo }<{@link DataOrderLevelViewDto }>
     */
    PageInfo<DataOrderLevelViewDto> queryOrderLevelPage(DataOrderLevelQueryDto queryOrderLevelDto);
}
