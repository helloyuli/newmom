package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PreProductionSampleAddDto;
import com.cnatii.mom.common.product.dto.modify.PreProductionSampleModifyDto;
import com.cnatii.mom.common.product.dto.query.PreProductionSampleQueryDto;
import com.cnatii.mom.common.product.dto.view.PreProductionSampleViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 产前样技术 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreProductionSampleService {

    /**
     * 分页查询产前样技术列表
     * @param queryPreProductionSampleDto 查询产前样技术dto
     * @return
     */
    PageInfo<PreProductionSampleViewDto> queryPreProductionSamplePage(PreProductionSampleQueryDto queryPreProductionSampleDto);

    /**
     * 批量分配
     * @param modifyDto
     * @return
     */
    Boolean batchAllocation(PreProductionSampleModifyDto modifyDto);

    /**
     * 批量完成
     * @param preProductionSampleModifyDto
     * @return
     */
    Boolean batchCompletion(PreProductionSampleModifyDto preProductionSampleModifyDto);
}
