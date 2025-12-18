package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.DispatchProcess;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 派工工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchProcessBiz extends IService<DispatchProcess> {

        /**
         * 新增派工工序表信息
         *
         * @param addDispatchProcessDto 新增派工工序表信息
         * @return 新增派工工序表信息
         */
        Boolean add(DispatchProcessAddDto addDispatchProcessDto);


        /**
         * 批量新增派工工序表信息
         *
         * @param addDispatchProcessDtoList 批量新增派工工序表信息
         * @return 批量新增派工工序表信息
         */
        Boolean batchAdd(List<DispatchProcessAddDto> addDispatchProcessDtoList);


        /**
         * 更新派工工序表信息
         *
         * @param modifyDispatchProcessDto 更新派工工序表信息
         * @return 更新派工工序表信息
         */
        Boolean update(DispatchProcessModifyDto modifyDispatchProcessDto);


        /**
         * 删除派工工序表信息
         *
         * @param id 派工工序表Id
         * @return 删除派工工序表信息
         */
        Boolean delete(String id);


        /**
         * 根据派工工序表ID查询派工工序表信息
         *
         * @param id 派工工序表ID
         * @return 根据派工工序表ID查询派工工序表信息
         */
    DispatchProcess queryById(String id);


        /**
         * 根据条件查询派工工序表 信息
         *
         * @param queryDispatchProcessDto 查询派工工序表dto
         * @return 派工工序表 信息
         */
    DispatchProcess queryByModel(DispatchProcessQueryDto queryDispatchProcessDto);


        /**
         * 查询派工工序表列表（不分页）
         *
         * @param queryDispatchProcessDto 查询派工工序表dto
         * @return 派工工序表列表
         */
        List<DispatchProcess> queryList(DispatchProcessQueryDto queryDispatchProcessDto);


        /**
         * 分页查询派工工序表列表
         *
         * @param queryDispatchProcessDto 查询派工工序表dto
         * @return 派工工序表列表
         */
        PageInfo<DispatchProcessViewDto> queryDispatchProcessPage(DispatchProcessQueryDto queryDispatchProcessDto);

        }
