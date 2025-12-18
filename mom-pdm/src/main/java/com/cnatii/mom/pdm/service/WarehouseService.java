package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 仓库维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseService {

    Boolean add(WarehouseAddDto addDto);

    Boolean delete(String id);

    Boolean batchDelete(List<String> idList);

    void exportXls(HttpServletResponse response, WarehouseQueryDto queryWarehouseDto);

    Boolean update(WarehouseModifyDto modifyDto);
}
