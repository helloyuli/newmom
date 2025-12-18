package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankProcessFlowAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessFlowModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.entity.RankProcessFlow;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位工序流 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
public interface RankProcessFlowBiz extends IService<RankProcessFlow> {

    /**
     * 新增人机排位工序流信息
     *
     * @param addRankProcessFlowDto 新增人机排位工序流信息
     * @return 新增人机排位工序流信息
     */
    Boolean add(RankProcessFlowAddDto addRankProcessFlowDto);


    /**
     * 批量新增人机排位工序流信息
     *
     * @param addRankProcessFlowDtoList 批量新增人机排位工序流信息
     * @return 批量新增人机排位工序流信息
     */
    Boolean batchAdd(List<RankProcessFlowAddDto> addRankProcessFlowDtoList);


    /**
     * 更新人机排位工序流信息
     *
     * @param modifyRankProcessFlowDto 更新人机排位工序流信息
     * @return 更新人机排位工序流信息
     */
    Boolean update(RankProcessFlowModifyDto modifyRankProcessFlowDto);


    /**
     * 删除人机排位工序流信息
     *
     * @param id 人机排位工序流Id
     * @return 删除人机排位工序流信息
     */
    Boolean delete(String id);


    /**
     * 根据人机排位工序流ID查询人机排位工序流信息
     *
     * @param id 人机排位工序流ID
     * @return 根据人机排位工序流ID查询人机排位工序流信息
     */
    RankProcessFlow queryById(String id);


    /**
     * 根据条件查询人机排位工序流 信息
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流 信息
     */
    RankProcessFlow queryByModel(RankProcessFlowQueryDto queryRankProcessFlowDto);


    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流列表
     */
    List<RankProcessFlow> queryList(RankProcessFlowQueryDto queryRankProcessFlowDto);


    /**
     * 分页查询人机排位工序流列表
     *
     * @param queryRankProcessFlowDto 查询人机排位工序流dto
     * @return 人机排位工序流列表
     */
    PageInfo<RankProcessFlowViewDto> queryRankProcessFlowPage(RankProcessFlowQueryDto queryRankProcessFlowDto);

    /**
     * 查询重要工序
     *
     * @param queryDto 查询dto
     * @return {@link RankProcessFlowViewDto }
     */
    RankProcessFlowViewDto queryImportantProcessModel(RankProcessFlowQueryDto queryDto);

}
