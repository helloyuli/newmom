package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.SchedulingPlanItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SchedulingPlanItemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SchedulingPlanItemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SchedulingPlanItemViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 排产计划明细表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-05-16
 */
public interface SchedulingPlanItemService {

    /**
     * 删除排产计划明细表
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    Boolean delete(String id);

    /**
     * 修改排产计划明细表
     * @param modifyDto
     * @return
     */
    Boolean update(SchedulingPlanItemModifyDto modifyDto);
}
