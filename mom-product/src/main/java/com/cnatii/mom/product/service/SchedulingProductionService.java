package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.SchedulingProductionAddDto;
import com.cnatii.mom.common.product.dto.modify.SchedulingProductionModifyDto;
import com.cnatii.mom.common.product.dto.query.SchedulingProductionQueryDto;
import com.cnatii.mom.common.product.dto.view.SchedulingProductionViewDto;
import com.cnatii.mom.product.entity.SchedulingProduction;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 预排产数量 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
public interface SchedulingProductionService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:30:55
     */
    Boolean add(SchedulingProductionAddDto addDto);


    /**
     * 批量修改
     *
     * @param modifyDtos 修改dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 14:46:03
     */
    Boolean batchUpdate(List<SchedulingProductionModifyDto> modifyDtos);

    /**
     * 查询列表
     *
     * @param querySchedulingProductionDto 查询调度生产dto
     * @return {@link List }<{@link SchedulingProductionViewDto }>
     * @author lifuhao
     * @date 2024/05/31 14:40:37
     */
    List<SchedulingProductionViewDto> queryList(SchedulingProductionQueryDto querySchedulingProductionDto);
}
