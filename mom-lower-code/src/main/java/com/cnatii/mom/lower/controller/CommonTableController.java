package com.cnatii.mom.lower.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonTableDto;
import com.cnatii.mom.lower.service.CommonTableService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 公共表格渲染控制器
 *
 * @author WangY
 * @date 2023/08/31
 */
@Slf4j
@RestController
@RequestMapping("/commonDraw")
@Tag(name = "公共表格渲染控制器")
public class CommonTableController {

    private final CommonTableService commonTableService;

    @Autowired
    public CommonTableController(CommonTableService commonTableService) {
        this.commonTableService = commonTableService;
    }

    /**
     * 公共初始化表头
     *
     * @param tableId 表id
     * @return {@link RestResult}<{@link ViewCommonTableDto}>
     */
    @PostMapping("/table/config")
    public RestResult<ViewCommonTableDto> initTable(@RequestParam("tableId") String tableId) {
        log.info("CommonTableController#initTable,请求参数信息为tableId:{}", tableId);
        QueryCommonTableDto tableDto = new QueryCommonTableDto();
        tableDto.setTableId(tableId);

        return RestResult.success(commonTableService.initTable(tableDto));
    }

    /**
     * 公共初始化表数据
     *
     * @param tableId 表id
     * @return {@link RestResult}<{@link Object}>
     */
    @PostMapping("/table/list")
    public RestResult<Object> listTable(@RequestParam("tableId") String tableId) {
        log.info("CommonTableController#listTable,请求参数信息为tableId:{}", tableId);
        QueryCommonTableDto tableDto = new QueryCommonTableDto();
        tableDto.setTableId(tableId);
        ViewCommonListDto viewCommonListDto = commonTableService.listTable(tableDto);
        return RestResult.success(viewCommonListDto.getBody(), (Page) viewCommonListDto.getPage());
    }

}
