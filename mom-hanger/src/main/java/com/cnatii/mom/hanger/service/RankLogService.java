package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.RankLogBatchAddDto;
import com.cnatii.mom.common.hanger.dto.query.RankLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankLogViewDto;

import java.util.List;

/**
 * <p>
 * 人机排位日志表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankLogService {

    /**
     * 人机排位日志列表接口
     *
     * @param queryRankLogDto 查询秩日志dto
     * @return {@link List}<{@link RankLogViewDto}>
     */
    List<RankLogViewDto> queryList(RankLogQueryDto queryRankLogDto);


    /**
     * 保存日志
     *
     * @param rankId       等级id
     * @param changeField  变更字段
     * @param changeBefore 更改之前
     * @param changeAfter  之后更改
     */
    void saveLog(String rankId, String changeField, String changeBefore, String changeAfter);


    /**
     * 批量保存日志
     *
     * @param addList 添加列表
     */
    void batchSaveLog(List<RankLogBatchAddDto> addList);
}
