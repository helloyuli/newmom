package com.cnatii.mom.data.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.data.entity.Supplier;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 供应商信息维护 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
public interface DataSupplierService {

    /**
     * 分页查询供应商信息
     * @param queryDataSupplierDto
     * @return
     */
    PageInfo<DataSupplierViewDto> queryDataSupplierPage(DataSupplierQueryDto queryDataSupplierDto);

    /**
     * 新增供应商信息
     * @param file
     * @return
     */
    RestResult<String> importExcel(MultipartFile file);

    /**
     * 导出供应商信息
     * @param queryVo2Dto
     * @param response
     */
    void export(DataSupplierQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     * 新增供应商信息
     * @param addDto
     * @return
     */
    Boolean add(DataSupplierAddDto addDto);

    /**
     * 修改供应商信息
     * @param modifyDto
     * @return
     */
    Boolean update(DataSupplierModifyDto modifyDto);
}
