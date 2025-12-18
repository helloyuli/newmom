package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位日志表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankLogBiz extends IService<RankLog> {

        /**
         * 新增人机排位日志表信息
         *
         * @param addRankLogDto 新增人机排位日志表信息
         * @return 新增人机排位日志表信息
         */
        Boolean add(RankLogAddDto addRankLogDto);


        /**
         * 批量新增人机排位日志表信息
         *
         * @param addRankLogDtoList 批量新增人机排位日志表信息
         * @return 批量新增人机排位日志表信息
         */
        Boolean batchAdd(List<RankLogAddDto> addRankLogDtoList);


        /**
         * 更新人机排位日志表信息
         *
         * @param modifyRankLogDto 更新人机排位日志表信息
         * @return 更新人机排位日志表信息
         */
        Boolean update(RankLogModifyDto modifyRankLogDto);


        /**
         * 删除人机排位日志表信息
         *
         * @param id 人机排位日志表Id
         * @return 删除人机排位日志表信息
         */
        Boolean delete(String id);


        /**
         * 根据人机排位日志表ID查询人机排位日志表信息
         *
         * @param id 人机排位日志表ID
         * @return 根据人机排位日志表ID查询人机排位日志表信息
         */
    RankLog queryById(String id);


        /**
         * 根据条件查询人机排位日志表 信息
         *
         * @param queryRankLogDto 查询人机排位日志表dto
         * @return 人机排位日志表 信息
         */
    RankLog queryByModel(RankLogQueryDto queryRankLogDto);


        /**
         * 查询人机排位日志表列表（不分页）
         *
         * @param queryRankLogDto 查询人机排位日志表dto
         * @return 人机排位日志表列表
         */
        List<RankLog> queryList(RankLogQueryDto queryRankLogDto);


        /**
         * 分页查询人机排位日志表列表
         *
         * @param queryRankLogDto 查询人机排位日志表dto
         * @return 人机排位日志表列表
         */
        PageInfo<RankLogViewDto> queryRankLogPage(RankLogQueryDto queryRankLogDto);

        }
