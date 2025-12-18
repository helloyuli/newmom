package com.cnatii.mom.pdm.service.impl;


import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.SchedulingPlanItemBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.SchedulingPlanItem;
import com.cnatii.mom.pdm.service.SchedulingPlanItemService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * <p>
 * 排产计划明细表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
@Service
public class SchedulingPlanItemServiceImpl implements SchedulingPlanItemService {
    @Resource
    private SchedulingPlanItemBiz biz;

    @Resource
    private ModelSamplingTaskBiz modelSamplingTaskBiz;


    /**
     * 删除排产计划明细表
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    @Override
    public Boolean delete(String id) {
        // 查询主表信息
        SchedulingPlanItem schedulingPlanItem = biz.queryById(id);
        if (Optional.ofNullable(schedulingPlanItem).isEmpty()) {
            return false;
        }

        // 查询打样任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(schedulingPlanItem.getSamplingTaskId());
        if (Optional.ofNullable(modelSamplingTask).isEmpty()) {
            return false;
        }

        // 判断当前状态是否已经上线
        if (SamplingTaskStatus.HAVE.getCode().equals(modelSamplingTask.getSamplingStatus()) ||
                SamplingTaskStatus.COMPLETE.getCode().equals(modelSamplingTask.getSamplingStatus())) {
            throw new ServiceException("当前样衣任务已上线，不允许删除排产明细！");
        }

        // 更新打样任务排产装填
        if (modelSamplingTask.getSchedulingStatus()){
            modelSamplingTaskBiz.update(ModelSamplingTaskModifyDto
                    .builder()
                    .id(modelSamplingTask.getId())
                    .schedulingStatus(Boolean.FALSE)
                    .build());
        }

        return biz.delete(id);
    }

    /**
     * 更新排产计划明细表
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(SchedulingPlanItemModifyDto modifyDto) {
        if (modifyDto.getPlanLaunchDate() == null) {
            return false;
        }
        SchedulingPlanItem schedulingPlanItem = biz.queryById(modifyDto.getId());
        modifyDto.setPlanOfflineDate(modifyDto.getPlanLaunchDate().plusDays(schedulingPlanItem.getPlanDays()));
        return biz.update(modifyDto);
    }
}
