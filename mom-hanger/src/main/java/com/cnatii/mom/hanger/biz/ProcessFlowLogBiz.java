package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.ProcessFlowLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序流日志表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface ProcessFlowLogBiz extends IService<ProcessFlowLog> {

        /**
         * 新增款式工序流日志表信息
         *
         * @param addProcessFlowLogDto 新增款式工序流日志表信息
         * @return 新增款式工序流日志表信息
         */
        Boolean add(ProcessFlowLogAddDto addProcessFlowLogDto);


        /**
         * 批量新增款式工序流日志表信息
         *
         * @param addProcessFlowLogDtoList 批量新增款式工序流日志表信息
         * @return 批量新增款式工序流日志表信息
         */
        Boolean batchAdd(List<ProcessFlowLogAddDto> addProcessFlowLogDtoList);


        /**
         * 更新款式工序流日志表信息
         *
         * @param modifyProcessFlowLogDto 更新款式工序流日志表信息
         * @return 更新款式工序流日志表信息
         */
        Boolean update(ProcessFlowLogModifyDto modifyProcessFlowLogDto);


        /**
         * 删除款式工序流日志表信息
         *
         * @param id 款式工序流日志表Id
         * @return 删除款式工序流日志表信息
         */
        Boolean delete(String id);


        /**
         * 根据款式工序流日志表ID查询款式工序流日志表信息
         *
         * @param id 款式工序流日志表ID
         * @return 根据款式工序流日志表ID查询款式工序流日志表信息
         */
    ProcessFlowLog queryById(String id);


        /**
         * 根据条件查询款式工序流日志表 信息
         *
         * @param queryProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表 信息
         */
    ProcessFlowLog queryByModel(ProcessFlowLogQueryDto queryProcessFlowLogDto);


        /**
         * 查询款式工序流日志表列表（不分页）
         *
         * @param queryProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表列表
         */
        List<ProcessFlowLog> queryList(ProcessFlowLogQueryDto queryProcessFlowLogDto);


        /**
         * 分页查询款式工序流日志表列表
         *
         * @param queryProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表列表
         */
        PageInfo<ProcessFlowLogViewDto> queryProcessFlowLogPage(ProcessFlowLogQueryDto queryProcessFlowLogDto);

        }
