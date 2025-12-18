package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.SalesOrderHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.SalesOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.SalesOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.SalesOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.SalesOrderHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 销售订单变更记录 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
public interface SalesOrderHisBiz extends IService<SalesOrderHis> {

        /**
         * 新增销售订单变更记录信息
         *
         * @param addSalesOrderHisDto 新增销售订单变更记录信息
         * @return 新增销售订单变更记录信息
         */
        Boolean add(SalesOrderHisAddDto addSalesOrderHisDto);


        /**
         * 批量新增销售订单变更记录信息
         *
         * @param addSalesOrderHisDtoList 批量新增销售订单变更记录信息
         * @return 批量新增销售订单变更记录信息
         */
        Boolean batchAdd(List<SalesOrderHisAddDto> addSalesOrderHisDtoList);


        /**
         * 更新销售订单变更记录信息
         *
         * @param modifySalesOrderHisDto 更新销售订单变更记录信息
         * @return 更新销售订单变更记录信息
         */
        Boolean update(SalesOrderHisModifyDto modifySalesOrderHisDto);


        /**
         * 删除销售订单变更记录信息
         *
         * @param id 销售订单变更记录Id
         * @return 删除销售订单变更记录信息
         */
        Boolean delete(String id);


        /**
         * 根据销售订单变更记录ID查询销售订单变更记录信息
         *
         * @param id 销售订单变更记录ID
         * @return 根据销售订单变更记录ID查询销售订单变更记录信息
         */
    SalesOrderHis queryById(String id);


        /**
         * 根据条件查询销售订单变更记录 信息
         *
         * @param querySalesOrderHisDto 查询销售订单变更记录dto
         * @return 销售订单变更记录 信息
         */
    SalesOrderHis queryByModel(SalesOrderHisQueryDto querySalesOrderHisDto);


        /**
         * 查询销售订单变更记录列表（不分页）
         *
         * @param querySalesOrderHisDto 查询销售订单变更记录dto
         * @return 销售订单变更记录列表
         */
        List<SalesOrderHis> queryList(SalesOrderHisQueryDto querySalesOrderHisDto);


        /**
         * 分页查询销售订单变更记录列表
         *
         * @param querySalesOrderHisDto 查询销售订单变更记录dto
         * @return 销售订单变更记录列表
         */
        PageInfo<SalesOrderHisViewDto> querySalesOrderHisPage(SalesOrderHisQueryDto querySalesOrderHisDto);

        }
