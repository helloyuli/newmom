package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseAreaViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 库区维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseAreaService {

    Boolean add(WarehouseAreaAddDto addDto);

    PageInfo<WarehouseAreaViewDto> queryWarehouseAreaPage(WarehouseAreaQueryDto queryWarehouseAreaDto);

    Boolean delete(String id);

    Boolean batchDelete(List<String> idList);

    void exportXls(HttpServletResponse response, WarehouseAreaQueryDto queryWarehouseAreaDto);
}
