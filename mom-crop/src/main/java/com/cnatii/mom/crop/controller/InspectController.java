package com.cnatii.mom.crop.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.crop.mapper.PageMapper;
import com.cnatii.mom.crop.service.InspectService;
import com.cnatii.mom.crop.vo.output.InspectReportVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.InspectQueryReportVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 裁剪检验 前端控制器
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/inspect")
@Tag(name = "裁剪检验")
public class InspectController {
    @Resource
    private InspectService inspectService;

    /**
     * 验片报表明细
     *
     * @param queryInspectVo 查询裁剪检验vo
     * @return 裁剪检验列表
     */
    @PostMapping("/queryReport")
    @Operation(summary = "验片报表明细")
    public RestResult<List<InspectReportVo>> queryReport(@RequestBody @Valid InspectQueryReportVo queryInspectVo) {
        PageInfo<InspectReportVo> pageInfo = inspectService.queryReportPage(queryInspectVo);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);


        ObjectNode obj = JsonUtils.createJson();
        if (pageInfo.getList() != null) {
            //件数
            obj.put("numberTotal", pageInfo.getList().stream().mapToInt(s -> s.getNumber() == null ? 0 : s.getNumber()).sum());
            //外发
            obj.put("changeNumTotal", pageInfo.getList().stream().mapToInt(s -> s.getChangeNum()).sum());
            page.setCustomize(obj);
        }

        List<TotalVO> totalList = new ArrayList<>(2);
        if (CollUtil.isNotEmpty(pageInfo.getList())) {
            totalList.add(TotalVO.builder()
                    .title("验片总计")
                    .number(String.valueOf(pageInfo.getList().stream().mapToInt(s -> s.getNumber() == null ? 0 : s.getNumber()).sum()))
                    .build());
            totalList.add(TotalVO.builder()
                    .title("换片总计")
                    .number(String.valueOf(pageInfo.getList().stream().mapToInt(s -> s.getChangeNum()).sum()))
                    .build());
        }
        return RestResult.success(pageInfo.getList(), page, totalList);
    }

    /**
     * 验片报表明细
     *
     * @param queryInspectVo 查询裁剪检验vo
     * @return 裁剪检验列表
     */
    @PostMapping("/exportReport")
    @Operation(summary = "验片报表明细导出")
    public void exportReport(@RequestBody @Valid InspectQueryReportVo queryInspectVo, HttpServletResponse response) {
        inspectService.exportReport(queryInspectVo, response);
    }

    @PostMapping("/queryDetailTableTitleByReport")
    @Operation(summary = "验片报表明细->表头")
    public RestResult<DynamicTableTitleVo> queryDetailTableTitleByReport(@RequestBody @Valid InspectQueryReportVo queryInspectVo) {

        return RestResult.success(inspectService.queryDetailTableTitleByReport(queryInspectVo));
    }

    @PostMapping("/queryDetailByReport")
    @Operation(summary = "验片报表明细-> 列表数据")
    public RestResult<Object> queryDetailByReport(@RequestBody @Valid InspectQueryReportVo queryInspectVo) {

        return RestResult.success(inspectService.queryDetailByReport(queryInspectVo));
    }

}
