package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 库位维护表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WarehouseLocalService {

    Boolean add(WarehouseLocalAddDto addDto);

    PageInfo<WarehouseLocalViewDto> queryWarehouseLocalPage(WarehouseLocalQueryDto queryWarehouseLocalDto);

    void exportXls(HttpServletResponse response, WarehouseLocalQueryDto queryWarehouseLocalDto);

    /**
     * 根据库位id反查仓库、库区数据
     * @param warehouseLocalQueryDto
     * @return
     */
    HashMap<String, HashMap<String, String>> queryWarehouseMap(WarehouseLocalQueryDto warehouseLocalQueryDto);

    /**
     * 仓库、库区查询 库位id
     * @param warehouseLocalQueryDto
     * @return
     */
    List<String> queryLocalIdList(WarehouseLocalQueryDto warehouseLocalQueryDto);

    /**
     * 查询库位树形数据
     * @return
     */
    Object queryTree();

    Boolean update(WarehouseLocalModifyDto modifyDto);
}
