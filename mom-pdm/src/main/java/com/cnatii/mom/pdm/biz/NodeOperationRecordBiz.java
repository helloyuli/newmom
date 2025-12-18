package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.NodeOperationRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.NodeOperationRecordViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 打样任务-色组节点操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
public interface NodeOperationRecordBiz extends IService<NodeOperationRecord> {

    /**
     * 新增打样任务-色组节点操作记录信息
     *
     * @param addNodeOperationRecordDto 新增打样任务-色组节点操作记录信息
     * @return 新增打样任务-色组节点操作记录信息
     */
    Boolean add(NodeOperationRecordAddDto addNodeOperationRecordDto);


    /**
     * 批量新增打样任务-色组节点操作记录信息
     *
     * @param addNodeOperationRecordDtoList 批量新增打样任务-色组节点操作记录信息
     * @return 批量新增打样任务-色组节点操作记录信息
     */
    Boolean batchAdd(List<NodeOperationRecordAddDto> addNodeOperationRecordDtoList);


    /**
     * 更新打样任务-色组节点操作记录信息
     *
     * @param modifyNodeOperationRecordDto 更新打样任务-色组节点操作记录信息
     * @return 更新打样任务-色组节点操作记录信息
     */
    Boolean update(NodeOperationRecordModifyDto modifyNodeOperationRecordDto);


    /**
     * 删除打样任务-色组节点操作记录信息
     *
     * @param id 打样任务-色组节点操作记录Id
     * @return 删除打样任务-色组节点操作记录信息
     */
    Boolean delete(String id);


    /**
     * 根据打样任务-色组节点操作记录ID查询打样任务-色组节点操作记录信息
     *
     * @param id 打样任务-色组节点操作记录ID
     * @return 根据打样任务-色组节点操作记录ID查询打样任务-色组节点操作记录信息
     */
    NodeOperationRecord queryById(String id);


    /**
     * 根据条件查询打样任务-色组节点操作记录 信息
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录 信息
     */
    NodeOperationRecord queryByModel(NodeOperationRecordQueryDto queryNodeOperationRecordDto);


    /**
     * 查询打样任务-色组节点操作记录列表（不分页）
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录列表
     */
    List<NodeOperationRecord> queryList(NodeOperationRecordQueryDto queryNodeOperationRecordDto);


    /**
     * 分页查询打样任务-色组节点操作记录列表
     *
     * @param queryNodeOperationRecordDto 查询打样任务-色组节点操作记录dto
     * @return 打样任务-色组节点操作记录列表
     */
    PageInfo<NodeOperationRecordViewDto> queryNodeOperationRecordPage(NodeOperationRecordQueryDto queryNodeOperationRecordDto);

}
