package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.DispatchLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DispatchLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 派工日志表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchLogBiz extends IService<DispatchLog> {

        /**
         * 新增派工日志表信息
         *
         * @param addDispatchLogDto 新增派工日志表信息
         * @return 新增派工日志表信息
         */
        Boolean add(DispatchLogAddDto addDispatchLogDto);


        /**
         * 批量新增派工日志表信息
         *
         * @param addDispatchLogDtoList 批量新增派工日志表信息
         * @return 批量新增派工日志表信息
         */
        Boolean batchAdd(List<DispatchLogAddDto> addDispatchLogDtoList);


        /**
         * 更新派工日志表信息
         *
         * @param modifyDispatchLogDto 更新派工日志表信息
         * @return 更新派工日志表信息
         */
        Boolean update(DispatchLogModifyDto modifyDispatchLogDto);


        /**
         * 删除派工日志表信息
         *
         * @param id 派工日志表Id
         * @return 删除派工日志表信息
         */
        Boolean delete(String id);


        /**
         * 根据派工日志表ID查询派工日志表信息
         *
         * @param id 派工日志表ID
         * @return 根据派工日志表ID查询派工日志表信息
         */
    DispatchLog queryById(String id);


        /**
         * 根据条件查询派工日志表 信息
         *
         * @param queryDispatchLogDto 查询派工日志表dto
         * @return 派工日志表 信息
         */
    DispatchLog queryByModel(DispatchLogQueryDto queryDispatchLogDto);


        /**
         * 查询派工日志表列表（不分页）
         *
         * @param queryDispatchLogDto 查询派工日志表dto
         * @return 派工日志表列表
         */
        List<DispatchLog> queryList(DispatchLogQueryDto queryDispatchLogDto);


        /**
         * 分页查询派工日志表列表
         *
         * @param queryDispatchLogDto 查询派工日志表dto
         * @return 派工日志表列表
         */
        PageInfo<DispatchLogViewDto> queryDispatchLogPage(DispatchLogQueryDto queryDispatchLogDto);

        }
