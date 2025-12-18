package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 成品仓出货计划表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
public interface FinishedShipmentPlanService {

    /**
     *  通过excel表格导入出货计划表
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    Boolean importPlan(MultipartFile file);

    /**
     *  导出出货计划表
     *
     * @param queryDto 查询DTO
     * @param response 响应
     */
    void exportPlan(FinishedShipmentPlanQueryDto queryDto, HttpServletResponse response);

    /**
     *  根据条件分页查询出货计划表列表
     *
     * @param queryDto 查询DTO
     * @return {@link PageInfo }<{@link FinishedShipmentPlanViewDto }>
     */
    PageInfo<FinishedShipmentPlanViewDto> queryFinishedShipmentPlanPage(FinishedShipmentPlanQueryDto queryDto);

    /**
     *  PDA-成品仓出库
     *
     * @param modifyDto 修改DTO
     * @return {@link Boolean }
     */
    Boolean finishedDelivery(FinishedShipmentPlanModifyDto modifyDto);
}
