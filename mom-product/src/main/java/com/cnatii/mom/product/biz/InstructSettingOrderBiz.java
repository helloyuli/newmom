package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.InstructSettingOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.InstructSettingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingOrderViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工作指令单裁款式国家订单 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-11-02
 */
public interface InstructSettingOrderBiz extends IService<InstructSettingOrder> {

        /**
         * 新增工作指令单裁款式国家订单信息
         *
         * @param addInstructSettingOrderDto 新增工作指令单裁款式国家订单信息
         * @return 新增工作指令单裁款式国家订单信息
         */
        Boolean add(InstructSettingOrderAddDto addInstructSettingOrderDto);


        /**
         * 批量新增工作指令单裁款式国家订单信息
         *
         * @param addInstructSettingOrderDtoList 批量新增工作指令单裁款式国家订单信息
         * @return 批量新增工作指令单裁款式国家订单信息
         */
        Boolean batchAdd(List<InstructSettingOrderAddDto> addInstructSettingOrderDtoList);


        /**
         * 更新工作指令单裁款式国家订单信息
         *
         * @param modifyInstructSettingOrderDto 更新工作指令单裁款式国家订单信息
         * @return 更新工作指令单裁款式国家订单信息
         */
        Boolean update(InstructSettingOrderModifyDto modifyInstructSettingOrderDto);


        /**
         * 删除工作指令单裁款式国家订单信息
         *
         * @param id 工作指令单裁款式国家订单Id
         * @return 删除工作指令单裁款式国家订单信息
         */
        Boolean delete(String id);


        /**
         * 根据工作指令单裁款式国家订单ID查询工作指令单裁款式国家订单信息
         *
         * @param id 工作指令单裁款式国家订单ID
         * @return 根据工作指令单裁款式国家订单ID查询工作指令单裁款式国家订单信息
         */
    InstructSettingOrder queryById(String id);


        /**
         * 根据条件查询工作指令单裁款式国家订单 信息
         *
         * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
         * @return 工作指令单裁款式国家订单 信息
         */
    InstructSettingOrder queryByModel(InstructSettingOrderQueryDto queryInstructSettingOrderDto);


        /**
         * 查询工作指令单裁款式国家订单列表（不分页）
         *
         * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
         * @return 工作指令单裁款式国家订单列表
         */
        List<InstructSettingOrder> queryList(InstructSettingOrderQueryDto queryInstructSettingOrderDto);


        /**
         * 分页查询工作指令单裁款式国家订单列表
         *
         * @param queryInstructSettingOrderDto 查询工作指令单裁款式国家订单dto
         * @return 工作指令单裁款式国家订单列表
         */
        PageInfo<InstructSettingOrderViewDto> queryInstructSettingOrderPage(InstructSettingOrderQueryDto queryInstructSettingOrderDto);

        }
