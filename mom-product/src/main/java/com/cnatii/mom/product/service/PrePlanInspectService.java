package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PrePlanInspectAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanInspectQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanInspectViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 封样品检 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
public interface PrePlanInspectService {

    /**
     * 内部或外部检查
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/17 19:19:36
     */
    Boolean internalOrExternalInspec(PrePlanInspectModifyDto modifyDto);

    /**
     * 查询预计划检查页面
     *
     * @param queryPrePlanInspectDto 查询预计划检查数据
     * @return {@link PageInfo }<{@link PrePlanInspectViewDto }>
     * @author lifuhao
     * @date 2024/10/18 09:10:32
     */
    PageInfo<PrePlanInspectViewDto> queryPrePlanInspectPage(PrePlanInspectQueryDto queryPrePlanInspectDto);

    /**
     * 批量生成产前品检 (同安)
     * @param addDto
     * @return
     */
    Boolean taBatchAdd(PrePlanInspectAddDto addDto);

    /**
     * 分页查询产前品检列表 (同安)
     * @param queryPrePlanInspectDto
     * @return
     */
    PageInfo<PrePlanInspectViewDto> taQueryPage(PrePlanInspectQueryDto queryPrePlanInspectDto);

    /**
     *  检验接口 (同安)
     * @param modifyDto
     * @return
     */
    Boolean taInternalOrExternalInspec(PrePlanInspectModifyDto modifyDto);
}
