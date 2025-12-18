package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.SchedulingWeightAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingWeightModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingWeightQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingWeightViewDto;
import com.cnatii.mom.product.entity.SchedulingWeight;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 预排产权重 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface SchedulingWeightService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:36:37
     */
    Boolean add(SchedulingWeightAddDto addDto);


    /**
     * 批处理更新
     *
     * @param modifyDtos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 15:43:47
     */
    Boolean batchUpdate(List<SchedulingWeightModifyDto> modifyDtos);

    /**
     * 获取优先级规则
     *
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/05/31 11:06:30
     */
    Object getPriorityRule();


    /**
     * 查询列表
     *
     * @param querySchedulingWeightDto 查询调度权重dto
     * @return {@link List }<{@link SchedulingWeight }>
     * @author lifuhao
     * @date 2024/06/03 10:44:59
     */
    List<SchedulingWeight> queryList(SchedulingWeightQueryDto querySchedulingWeightDto);
}
