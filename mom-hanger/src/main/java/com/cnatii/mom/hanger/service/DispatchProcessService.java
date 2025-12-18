package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.DispatchProcessAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 派工工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchProcessService {

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     */
    void update(DispatchProcessModifyDto modifyDto);


    /**
     * 批量更新
     *
     * @param addDto 添加dto
     */
    void batchUpdate(DispatchProcessAddDto addDto);

    /**
     * 导出Excel
     *
     * @param response 响应
     * @param queryDto 查询dto
     */
    void exportExcel(HttpServletResponse response, DispatchProcessQueryDto queryDto);
}
