package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.KanbanMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.modify.KanbanMaintainModifyDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 看板数据维护 服务类
 * </p>
 *
 * @author sxm
 * @since 2023-12-29
 */
public interface KanbanMaintainBiz extends IService<KanbanMaintain> {

    /**
     * 新增看板数据维护信息
     *
     * @param addKanbanMaintainDto 新增看板数据维护信息
     * @return 新增看板数据维护信息
     */
    Boolean add(KanbanMaintainAddDto addKanbanMaintainDto);


    /**
     * 批量新增看板数据维护信息
     *
     * @param addKanbanMaintainDtoList 批量新增看板数据维护信息
     * @return 批量新增看板数据维护信息
     */
    Boolean batchAdd(List<KanbanMaintainAddDto> addKanbanMaintainDtoList);


    /**
     * 更新看板数据维护信息
     *
     * @param modifyKanbanMaintainDto 更新看板数据维护信息
     * @return 更新看板数据维护信息
     */
    Boolean update(KanbanMaintainModifyDto modifyKanbanMaintainDto);


    /**
     * 删除看板数据维护信息
     *
     * @param id 看板数据维护Id
     * @return 删除看板数据维护信息
     */
    Boolean delete(String id);


    /**
     * 根据看板数据维护ID查询看板数据维护信息
     *
     * @param id 看板数据维护ID
     * @return 根据看板数据维护ID查询看板数据维护信息
     */
    KanbanMaintain queryById(String id);


    /**
     * 根据条件查询看板数据维护 信息
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护 信息
     */
    KanbanMaintain queryByModel(KanbanMaintainQueryDto queryKanbanMaintainDto);

    /**
     * 查询看板数据维护列表（不分页）
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护列表
     */
    List<KanbanMaintain> queryList(KanbanMaintainQueryDto queryKanbanMaintainDto);


    /**
     * 分页查询看板数据维护列表
     *
     * @param queryKanbanMaintainDto 查询看板数据维护dto
     * @return 看板数据维护列表
     */
    PageInfo<KanbanMaintainViewDto> queryKanbanMaintainPage(KanbanMaintainQueryDto queryKanbanMaintainDto);

}
