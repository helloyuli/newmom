package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.RankAddDto;
import com.cnatii.mom.common.hanger.dto.add.RankSyncAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankImageProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessLineBalanceViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankUserBalanceViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.vo.RankTestRedisVo;
import com.cnatii.mom.hanger.vo.RankTestVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
public interface RankService {


    /**
     * 通过主键查询人机排位详情
     *
     * @param id id
     * @return {@link RankViewDto}
     */
    RankViewDto queryById(String id);

    /**
     * 人机排位分页查询方法
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link RankViewDto}>
     */
    PageInfo<RankViewDto> queryPage(RankQueryDto queryDto);


    /**
     * 根据条件查询可以拷贝的人机排位列表
     *
     * @param queryRankDto 查询秩dto
     * @return {@link List }<{@link RankViewDto }>
     */
    PageInfo<RankViewDto> queryCopyList(RankQueryDto queryRankDto);

    /**
     * 人机排位全量保存方法
     *
     * @param rankAddDto 秩加dto
     * @return {@link Boolean}
     */
//    Boolean allSave(RankAddDto rankAddDto);

    /**
     * 人机排位完成
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean done(RankModifyDto modifyDto);

    /**
     * 人机排位新增同步接口
     */
    List<Rank> addSync(RankSyncAddDto addDto);

    /**
     * 初始化数据
     */
    void initData(RankTestVo testVo);

    /**
     * 撤销人机排位记录
     *
     * @param rankId 等级id
     * @return {@link Boolean }
     */
    Boolean undoRank(String rankId);

    /**
     * 排位图-工序
     *
     * @param rankQueryDto 秩查询dto
     * @return {@link List}<{@link RankImageProcessViewDto}>
     */
    List<RankImageProcessViewDto> rankImageProcess(RankQueryDto rankQueryDto);


    /**
     * 员工线平衡
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankImageProcessViewDto}>
     */
    List<RankUserBalanceViewDto> rankUserBalance(RankQueryDto queryDto);


    /**
     * 工序线平衡列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link RankProcessLineBalanceViewDto}>
     */
    List<RankProcessLineBalanceViewDto> rankProcessLineBalance(RankQueryDto queryDto);


    /**
     * 根据条件查询人机信息
     *
     * @param rankQueryDto
     * @return
     */
    List<RankViewDto> queryList(RankQueryDto rankQueryDto);

    /**
     * 补录人机redis信息切线时使用
     */
    void testRedisRank(RankTestRedisVo rankTestRedisVo);


    /**
     * 拷贝人机排位
     *
     * @param rankAddDto 秩加dto
     * @return {@link Boolean }
     */
    Boolean copyRank(RankAddDto rankAddDto);


    /**
     * 人机排位拷贝校验功能
     *
     * @param rankAddDto 秩加dto
     */
    String checkCopyProcess(RankAddDto rankAddDto);


    /**
     * 修改班组
     *
     * @param rankModifyDto 排名修改数据
     */
    void updateDept(RankModifyDto rankModifyDto);
}
