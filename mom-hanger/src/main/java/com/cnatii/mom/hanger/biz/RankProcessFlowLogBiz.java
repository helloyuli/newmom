package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankProcessFlowLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式工序流日志表 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
public interface RankProcessFlowLogBiz extends IService<RankProcessFlowLog> {

        /**
         * 新增款式工序流日志表信息
         *
         * @param addRankProcessFlowLogDto 新增款式工序流日志表信息
         * @return 新增款式工序流日志表信息
         */
        Boolean add(RankProcessFlowLogAddDto addRankProcessFlowLogDto);


        /**
         * 批量新增款式工序流日志表信息
         *
         * @param addRankProcessFlowLogDtoList 批量新增款式工序流日志表信息
         * @return 批量新增款式工序流日志表信息
         */
        Boolean batchAdd(List<RankProcessFlowLogAddDto> addRankProcessFlowLogDtoList);


        /**
         * 更新款式工序流日志表信息
         *
         * @param modifyRankProcessFlowLogDto 更新款式工序流日志表信息
         * @return 更新款式工序流日志表信息
         */
        Boolean update(RankProcessFlowLogModifyDto modifyRankProcessFlowLogDto);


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
    RankProcessFlowLog queryById(String id);


        /**
         * 根据条件查询款式工序流日志表 信息
         *
         * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表 信息
         */
    RankProcessFlowLog queryByModel(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto);


        /**
         * 查询款式工序流日志表列表（不分页）
         *
         * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表列表
         */
        List<RankProcessFlowLog> queryList(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto);


        /**
         * 分页查询款式工序流日志表列表
         *
         * @param queryRankProcessFlowLogDto 查询款式工序流日志表dto
         * @return 款式工序流日志表列表
         */
        PageInfo<RankProcessFlowLogViewDto> queryRankProcessFlowLogPage(RankProcessFlowLogQueryDto queryRankProcessFlowLogDto);

        }
