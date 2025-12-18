package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁片验片退供应商 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
public interface DispatchReturnSupplierService {

    /**
     * 查询需要退供应商的菲票数据
     * @param queryDispatchReturnSupplierDto
     * @return
     */
    List<InstructFormPrintViewDto> queryPrintList(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto);


    PageInfo<DispatchReturnSupplierViewDto> queryDispatchReturnSupplierPage(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto);

    /**
     * 批量新增退供应商
     * @param batchAddList
     * @return
     */
    Boolean batchAddList(List<DispatchReturnSupplierAddDto> batchAddList);
}
