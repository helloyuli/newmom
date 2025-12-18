package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.KanbanMaintainDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainDetailAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainDetailModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainDetailQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 看板数据维护明细 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
public interface KanbanMaintainDetailBiz extends IService<KanbanMaintainDetail> {

    /**
     * 新增看板数据维护明细信息
     *
     * @param addKanbanMaintainDetailDto 新增看板数据维护明细信息
     * @return 新增看板数据维护明细信息
     */
    Boolean add(KanbanMaintainDetailAddDto addKanbanMaintainDetailDto);


    /**
     * 批量新增看板数据维护明细信息
     *
     * @param addKanbanMaintainDetailDtoList 批量新增看板数据维护明细信息
     * @return 批量新增看板数据维护明细信息
     */
    Boolean batchAdd(List<KanbanMaintainDetailAddDto> addKanbanMaintainDetailDtoList);


    /**
     * 更新看板数据维护明细信息
     *
     * @param modifyKanbanMaintainDetailDto 更新看板数据维护明细信息
     * @return 更新看板数据维护明细信息
     */
    Boolean update(KanbanMaintainDetailModifyDto modifyKanbanMaintainDetailDto);


    /**
     * 删除看板数据维护明细信息
     *
     * @param id 看板数据维护明细Id
     * @return 删除看板数据维护明细信息
     */
    Boolean delete(String id);


    /**
     * 根据看板数据维护明细ID查询看板数据维护明细信息
     *
     * @param id 看板数据维护明细ID
     * @return 根据看板数据维护明细ID查询看板数据维护明细信息
     */
    KanbanMaintainDetail queryById(String id);


    /**
     * 根据条件查询看板数据维护明细 信息
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细 信息
     */
    KanbanMaintainDetail queryByModel(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto);


    /**
     * 查询看板数据维护明细列表（不分页）
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细列表
     */
    List<KanbanMaintainDetail> queryList(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto);

    List<KanbanMaintainDetail> queryDateMaxKanbanMaintainDetail(KanbanMaintainDetailQueryDto queryDto);

    /**
     * 分页查询看板数据维护明细列表
     *
     * @param queryKanbanMaintainDetailDto 查询看板数据维护明细dto
     * @return 看板数据维护明细列表
     */
    PageInfo<KanbanMaintainDetailViewDto> queryKanbanMaintainDetailPage(KanbanMaintainDetailQueryDto queryKanbanMaintainDetailDto);


    /**
     * 按天查询目标数
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link KanbanMaintainDetail }>
     */
    List<KanbanMaintainDetail> queryTargetNumByDay(KanbanMaintainDetailQueryDto queryDto);
}
