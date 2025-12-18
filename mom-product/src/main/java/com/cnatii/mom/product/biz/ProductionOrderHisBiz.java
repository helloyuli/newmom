package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProductionOrderHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProductionOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 生产订单变更记录 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
public interface ProductionOrderHisBiz extends IService<ProductionOrderHis> {

        /**
         * 新增生产订单变更记录信息
         *
         * @param addProductionOrderHisDto 新增生产订单变更记录信息
         * @return 新增生产订单变更记录信息
         */
        Boolean add(ProductionOrderHisAddDto addProductionOrderHisDto);


        /**
         * 批量新增生产订单变更记录信息
         *
         * @param addProductionOrderHisDtoList 批量新增生产订单变更记录信息
         * @return 批量新增生产订单变更记录信息
         */
        Boolean batchAdd(List<ProductionOrderHisAddDto> addProductionOrderHisDtoList);


        /**
         * 更新生产订单变更记录信息
         *
         * @param modifyProductionOrderHisDto 更新生产订单变更记录信息
         * @return 更新生产订单变更记录信息
         */
        Boolean update(ProductionOrderHisModifyDto modifyProductionOrderHisDto);


        /**
         * 删除生产订单变更记录信息
         *
         * @param id 生产订单变更记录Id
         * @return 删除生产订单变更记录信息
         */
        Boolean delete(String id);


        /**
         * 根据生产订单变更记录ID查询生产订单变更记录信息
         *
         * @param id 生产订单变更记录ID
         * @return 根据生产订单变更记录ID查询生产订单变更记录信息
         */
    ProductionOrderHis queryById(String id);


        /**
         * 根据条件查询生产订单变更记录 信息
         *
         * @param queryProductionOrderHisDto 查询生产订单变更记录dto
         * @return 生产订单变更记录 信息
         */
    ProductionOrderHis queryByModel(ProductionOrderHisQueryDto queryProductionOrderHisDto);


        /**
         * 查询生产订单变更记录列表（不分页）
         *
         * @param queryProductionOrderHisDto 查询生产订单变更记录dto
         * @return 生产订单变更记录列表
         */
        List<ProductionOrderHis> queryList(ProductionOrderHisQueryDto queryProductionOrderHisDto);


        /**
         * 分页查询生产订单变更记录列表
         *
         * @param queryProductionOrderHisDto 查询生产订单变更记录dto
         * @return 生产订单变更记录列表
         */
        PageInfo<ProductionOrderHisViewDto> queryProductionOrderHisPage(ProductionOrderHisQueryDto queryProductionOrderHisDto);

        }
