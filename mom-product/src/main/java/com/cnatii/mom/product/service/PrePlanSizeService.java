package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PrePlanSizeAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanSizeModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import com.cnatii.mom.product.entity.PrePlanSize;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前计划-尺码 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanSizeService {

    /**
     * 查询预计划尺寸页面
     *
     * @param queryPrePlanSizeDto 查询预计划大小dto
     * @return {@link PageInfo }<{@link PrePlanSizeViewDto }>
     * @author lifuhao
     * @date 2024/10/15 17:27:19
     */
    PageInfo<PrePlanSizeViewDto> queryPrePlanSizePage(PrePlanSizeQueryDto queryPrePlanSizeDto);

    /**
     * 查询列表
     *
     * @param queryPrePlanSizeDto 查询预计划大小dto
     * @return {@link List }<{@link PrePlanSize }>
     * @author lifuhao
     * @date 2024/10/15 18:28:25
     */
    List<PrePlanSize> queryList(PrePlanSizeQueryDto queryPrePlanSizeDto);

    /**
     * APP-分页查询产前尺码报工列表 (同安)
     * @param queryPrePlanSizeDto 分页查询产前尺码报工列表 vo
     * @return
     */
    PageInfo<PrePlanSizeViewDto> queryPrePlanSizeReportPage(PrePlanSizeQueryDto queryPrePlanSizeDto);
}
