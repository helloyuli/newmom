package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.MasterPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.MasterPlanModifyDto;

/**
 * 主计划服务接口
 *
 * @author WangY
 * @date 2024/12/10
 */
public interface MasterPlanNewService {

    /**
     * 跟新主计划
     *
     * @param modifyDto 修改数据
     */
    void updateMasterPlanNew(MasterPlanAddDto modifyDto);

    /**
     * 更新主计划排序
     *
     * @param modifyDto 修改数据
     */
    void updateMasterPlanSort(MasterPlanModifyDto modifyDto);


    /**
     * 更新锁状态
     *
     * @param modifyDto 修改数据
     */
    void updateLockStatus(MasterPlanModifyDto modifyDto);
}
