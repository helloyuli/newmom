package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
public interface ModelWorkshopAllocationService {


    /**
     * 0.3.4-查询加工方案-用户
     * @return 返回列表
     */
    Object getAllocationUser();

    /**
     * 据modelId-查询-加工方案-流向任务分配模板
     * @return 返回列表
     */
    Object allocationTemplate();

    /**
     * 保存审核信息
     * @param modifyDto
     * @return
     */
    Boolean saveAudited(ModelWorkshopAllocationModifyDto modifyDto);

    /**
     * 0.3.4--->撤销审核
     * @param modifyDto
     * @return
     */
    Boolean saveRevoke(ModelWorkshopAllocationModifyDto modifyDto);


    /**
     * 0.3.4 ---> 0.3.4-->查看加工方案-->任务id查询裁片动向信息
     * @param id
     * @return
     */
    Object queryWorkSchemeAllocationByAllocationId(String id);


    /**
     * 0.3.4-根据加工方案主表id查询分配任务列表
     * @param workSchemeId
     * @return
     */
    List<ModelWorkshopAllocationViewDto> allocationListByWorkSchemeId(String workSchemeId);

    /**
     * 0.3.4--->更改责任人
     * @param modifyDto
     * @return
     */
    Boolean updateAllocation(ModelWorkshopAllocationModifyDto modifyDto);

    /**
     * 加工方案维护-删除不审核工段
     * @param modifyDto
     * @return
     */
    Boolean notUpholdCourse(ModelWorkshopAllocationModifyDto modifyDto);

    /**
     * 根据分配id查询已勾选的裁片数据
     * @param id
     * @return
     */
    List<ObjectNode> queryAllocationCourse(String id);

    /**
     * 保存裁片流转
     * @param param
     * @return
     */
    String saveAllocationCourse(String param);

    /**
     * 根据分配id查询未勾选的裁片数据
     * @param id
     * @return
     */
    List<ObjectNode> queryAllocationPartList(String id);

    /**
     * 加工方案-工段分配表修改
     * @param modifyDto
     * @return
     */
    Boolean update(ModelWorkshopAllocationModifyDto modifyDto);
}
