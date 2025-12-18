package com.cnatii.mom.wms.biz;

import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 成品仓出货计划表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface FinishedShipmentPlanBiz extends IService<FinishedShipmentPlan> {

    /**
     * 新增成品仓出货计划表信息
     *
     * @param addFinishedShipmentPlanDto 新增成品仓出货计划表信息
     * @return 新增成品仓出货计划表信息
     */
    Boolean add(FinishedShipmentPlanAddDto addFinishedShipmentPlanDto);


    /**
     * 批量新增成品仓出货计划表信息
     *
     * @param addFinishedShipmentPlanDtoList 批量新增成品仓出货计划表信息
     * @return 批量新增成品仓出货计划表信息
     */
    Boolean batchAdd(List<FinishedShipmentPlanAddDto> addFinishedShipmentPlanDtoList);


    /**
     * 更新成品仓出货计划表信息
     *
     * @param modifyFinishedShipmentPlanDto 更新成品仓出货计划表信息
     * @return 更新成品仓出货计划表信息
     */
    Boolean update(FinishedShipmentPlanModifyDto modifyFinishedShipmentPlanDto);


    /**
     * 删除成品仓出货计划表信息
     *
     * @param id 成品仓出货计划表Id
     * @return 删除成品仓出货计划表信息
     */
    Boolean delete(String id);


    /**
     * 根据成品仓出货计划表ID查询成品仓出货计划表信息
     *
     * @param id 成品仓出货计划表ID
     * @return 根据成品仓出货计划表ID查询成品仓出货计划表信息
     */
    FinishedShipmentPlan queryById(String id);


    /**
     * 根据条件查询成品仓出货计划表 信息
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表 信息
     */
    FinishedShipmentPlan queryByModel(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto);


    /**
     * 查询成品仓出货计划表列表（不分页）
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表列表
     */
    List<FinishedShipmentPlan> queryList(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto);


    /**
     * 分页查询成品仓出货计划表列表
     *
     * @param queryFinishedShipmentPlanDto 查询成品仓出货计划表dto
     * @return 成品仓出货计划表列表
     */
    PageInfo<FinishedShipmentPlanViewDto> queryFinishedShipmentPlanPage(FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto);

}
