package com.cnatii.mom.pdm.controller.pubApp;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * <p>
 * 库位维护表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping(GlobalConstants.PUB_APP_ROUTE + "/warehouse-local")
@Tag(name = "库位维护表")
public class OutWarehouseLocalController {

    private final WarehouseLocalService service;

    @Autowired(required = false)
    public OutWarehouseLocalController(WarehouseLocalService service) {
        this.service = service;
    }


    @GetMapping("/queryTree")
    @Operation(summary = "查询库位树形数据，")
    public RestResult<Object> queryTree() {

        //1、查询处理
        return RestResult.success(service.queryTree());
    }
}
