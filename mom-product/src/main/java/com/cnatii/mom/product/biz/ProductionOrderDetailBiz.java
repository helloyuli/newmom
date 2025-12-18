package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProductionOrderDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产订单详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
public interface ProductionOrderDetailBiz extends IService<ProductionOrderDetail> {

        /**
         * 新增生产订单详情表信息
         *
         * @param addProductionOrderDetailDto 新增生产订单详情表信息
         * @return 新增生产订单详情表信息
         */
        Boolean add(ProductionOrderDetailAddDto addProductionOrderDetailDto);


        /**
         * 批量新增生产订单详情表信息
         *
         * @param addProductionOrderDetailDtoList 批量新增生产订单详情表信息
         * @return 批量新增生产订单详情表信息
         */
        Boolean batchAdd(List<ProductionOrderDetailAddDto> addProductionOrderDetailDtoList);


        /**
         * 更新生产订单详情表信息
         *
         * @param modifyProductionOrderDetailDto 更新生产订单详情表信息
         * @return 更新生产订单详情表信息
         */
        Boolean update(ProductionOrderDetailModifyDto modifyProductionOrderDetailDto);


        /**
         * 删除生产订单详情表信息
         *
         * @param id 生产订单详情表Id
         * @return 删除生产订单详情表信息
         */
        Boolean delete(String id);


        /**
         * 根据生产订单详情表ID查询生产订单详情表信息
         *
         * @param id 生产订单详情表ID
         * @return 根据生产订单详情表ID查询生产订单详情表信息
         */
    ProductionOrderDetail queryById(String id);


        /**
         * 根据条件查询生产订单详情表 信息
         *
         * @param queryProductionOrderDetailDto 查询生产订单详情表dto
         * @return 生产订单详情表 信息
         */
    ProductionOrderDetail queryByModel(ProductionOrderDetailQueryDto queryProductionOrderDetailDto);


        /**
         * 查询生产订单详情表列表（不分页）
         *
         * @param queryProductionOrderDetailDto 查询生产订单详情表dto
         * @return 生产订单详情表列表
         */
        List<ProductionOrderDetail> queryList(ProductionOrderDetailQueryDto queryProductionOrderDetailDto);


        /**
         * 分页查询生产订单详情表列表
         *
         * @param queryProductionOrderDetailDto 查询生产订单详情表dto
         * @return 生产订单详情表列表
         */
        PageInfo<ProductionOrderDetailViewDto> queryProductionOrderDetailPage(ProductionOrderDetailQueryDto queryProductionOrderDetailDto);

        }
