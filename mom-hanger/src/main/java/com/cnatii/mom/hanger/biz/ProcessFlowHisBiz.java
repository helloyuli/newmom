package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.ProcessFlowHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序流-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface ProcessFlowHisBiz extends IService<ProcessFlowHis> {

        /**
         * 新增款式工序流-历史表信息
         *
         * @param addProcessFlowHisDto 新增款式工序流-历史表信息
         * @return 新增款式工序流-历史表信息
         */
        Boolean add(ProcessFlowHisAddDto addProcessFlowHisDto);


        /**
         * 批量新增款式工序流-历史表信息
         *
         * @param addProcessFlowHisDtoList 批量新增款式工序流-历史表信息
         * @return 批量新增款式工序流-历史表信息
         */
        Boolean batchAdd(List<ProcessFlowHisAddDto> addProcessFlowHisDtoList);


        /**
         * 更新款式工序流-历史表信息
         *
         * @param modifyProcessFlowHisDto 更新款式工序流-历史表信息
         * @return 更新款式工序流-历史表信息
         */
        Boolean update(ProcessFlowHisModifyDto modifyProcessFlowHisDto);


        /**
         * 删除款式工序流-历史表信息
         *
         * @param id 款式工序流-历史表Id
         * @return 删除款式工序流-历史表信息
         */
        Boolean delete(String id);


        /**
         * 根据款式工序流-历史表ID查询款式工序流-历史表信息
         *
         * @param id 款式工序流-历史表ID
         * @return 根据款式工序流-历史表ID查询款式工序流-历史表信息
         */
    ProcessFlowHis queryById(String id);


        /**
         * 根据条件查询款式工序流-历史表 信息
         *
         * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
         * @return 款式工序流-历史表 信息
         */
    ProcessFlowHis queryByModel(ProcessFlowHisQueryDto queryProcessFlowHisDto);


        /**
         * 查询款式工序流-历史表列表（不分页）
         *
         * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
         * @return 款式工序流-历史表列表
         */
        List<ProcessFlowHis> queryList(ProcessFlowHisQueryDto queryProcessFlowHisDto);


        /**
         * 分页查询款式工序流-历史表列表
         *
         * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
         * @return 款式工序流-历史表列表
         */
        PageInfo<ProcessFlowHisViewDto> queryProcessFlowHisPage(ProcessFlowHisQueryDto queryProcessFlowHisDto);

        }
