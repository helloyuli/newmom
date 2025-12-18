package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ShippingOrderDetails;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderDetailsModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 发货单详情 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
public interface ShippingOrderDetailsBiz extends IService<ShippingOrderDetails> {

        /**
         * 新增发货单详情信息
         *
         * @param addShippingOrderDetailsDto 新增发货单详情信息
         * @return 新增发货单详情信息
         */
        Boolean add(ShippingOrderDetailsAddDto addShippingOrderDetailsDto);


        /**
         * 批量新增发货单详情信息
         *
         * @param addShippingOrderDetailsDtoList 批量新增发货单详情信息
         * @return 批量新增发货单详情信息
         */
        Boolean batchAdd(List<ShippingOrderDetailsAddDto> addShippingOrderDetailsDtoList);


        /**
         * 更新发货单详情信息
         *
         * @param modifyShippingOrderDetailsDto 更新发货单详情信息
         * @return 更新发货单详情信息
         */
        Boolean update(ShippingOrderDetailsModifyDto modifyShippingOrderDetailsDto);


        /**
         * 删除发货单详情信息
         *
         * @param id 发货单详情Id
         * @return 删除发货单详情信息
         */
        Boolean delete(String id);


        /**
         * 根据发货单详情ID查询发货单详情信息
         *
         * @param id 发货单详情ID
         * @return 根据发货单详情ID查询发货单详情信息
         */
    ShippingOrderDetails queryById(String id);


        /**
         * 根据条件查询发货单详情 信息
         *
         * @param queryShippingOrderDetailsDto 查询发货单详情dto
         * @return 发货单详情 信息
         */
    ShippingOrderDetails queryByModel(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto);


        /**
         * 查询发货单详情列表（不分页）
         *
         * @param queryShippingOrderDetailsDto 查询发货单详情dto
         * @return 发货单详情列表
         */
        List<ShippingOrderDetails> queryList(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto);


        /**
         * 分页查询发货单详情列表
         *
         * @param queryShippingOrderDetailsDto 查询发货单详情dto
         * @return 发货单详情列表
         */
        PageInfo<ShippingOrderDetailsViewDto> queryShippingOrderDetailsPage(ShippingOrderDetailsQueryDto queryShippingOrderDetailsDto);

        }
