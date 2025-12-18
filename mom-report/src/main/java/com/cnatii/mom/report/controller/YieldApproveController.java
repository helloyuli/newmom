package com.cnatii.mom.report.controller;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.entity.vo.CellConfigVo;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveSumViewDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.report.biz.YieldApproveBiz;
import com.cnatii.mom.report.entity.YieldApprove;
import com.cnatii.mom.report.mapper.PageMapper;
import com.cnatii.mom.report.mapper.YieldApproveMapper;
import com.cnatii.mom.report.service.YieldApproveService;
import com.cnatii.mom.report.vo.input.*;
import com.cnatii.mom.report.vo.output.*;
import com.cnatii.mom.report.vo.query.YieldApproveQueryUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveQueryVo;
import com.cnatii.mom.report.vo.query.YieldApproveSummaryReportQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 吊挂产量
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/yield-approve")
@Tag(name = "产量上报数据")
public class YieldApproveController {

    private final YieldApproveBiz biz;

    private final YieldApproveService service;

    @Autowired(required = false)
    public YieldApproveController(YieldApproveBiz biz, YieldApproveService service) {
        this.biz = biz;
        this.service = service;
    }

    /**
     * 查询未报工的数据
     */
    @PostMapping("/getUndoneList")
    @Operation(summary = "查询未报工的数据")
    public RestResult<List<YieldApproveGetUndoneVo>> getUndoneList(@RequestBody YieldApproveQueryUndoneVo vo) {
        PageInfo<YieldApproveGetUndoneVo> pageInfo = service.getUndoneList(vo);
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    /**
     * 导出未报工的数据
     *
     * @param vo 查询产量上报数据
     */
    @PostMapping("/exportUndoneList")
    @Operation(summary = "导出报工数据")
    public void export(@RequestBody YieldApproveQueryUndoneVo vo, HttpServletResponse response) {
        service.exportUndoneList(vo, response);
    }


    /**
     * 查询未报工的线外数据
     */
    @PostMapping("/getOutLineUndoneList")
    @Operation(summary = "查询未报工的线外数据")
    public RestResult<List<YieldApproveGetOutLineUndoneVo>> getOutLineUndoneList(@RequestBody YieldApproveQueryUndoneVo vo) {
        List<YieldApproveOutLineUndoneDto> outLineUndoneList = service.getOutLineUndoneList(vo);
        Map<String, List<YieldApproveOutLineUndoneDto>> undoList = outLineUndoneList.stream()
                .filter(s -> YieldApproveStatus.INIT.getCode().equals(s.getApproveStatus()))
                .collect(Collectors.groupingBy(YieldApproveOutLineUndoneDto::getLineName));
        List<YieldApproveGetOutLineUndoneVo> undoneList = new ArrayList<>();
        //按照小组名称排序
        List<String> list = undoList.keySet().stream().sorted().toList();
        for (String lineName : list) {
            List<YieldApproveOutLineUndoneDto> lineUndoneList = undoList.get(lineName);

            Map<String, List<YieldApproveOutLineUndoneDto>> articleNoList = lineUndoneList.stream().collect(Collectors.groupingBy(YieldApproveOutLineUndoneDto::getArticleNo));
            for (String articleNo : articleNoList.keySet()) {
                List<YieldApproveOutLineUndoneDto> undonearticleNoList = articleNoList.get(articleNo);
                StringBuilder sb = new StringBuilder();
                for (YieldApproveOutLineUndoneDto yieldApproveGetUndoneDto : undonearticleNoList) {
                    sb.append(yieldApproveGetUndoneDto.getPrintNextId()).append(";");
                }
                undoneList.add(YieldApproveGetOutLineUndoneVo.builder()
                        .articleNo(articleNo)
                        .lineName(lineName)
                        .lineCode(undonearticleNoList.get(0).getLineCode())
                        .printNextIdList(sb.toString()).build());
            }

        }
        return RestResult.success(undoneList);
    }

    /**
     * 查询产量上报待审核小组
     */
    @PostMapping("/queryLineListAudit")
    @Operation(summary = "查询产量上报待审核小组")
    public RestResult<Object> queryLineListAudit() {
        Object obj = service.queryLineListAudit();
        return RestResult.success(obj);
    }

    /**
     * 新增产量上报数据
     */
    @PostMapping("/add")
    @Operation(summary = "新增产量上报数据")
    public RestResult<Boolean> addYieldApprove(@RequestBody @Valid YieldApproveAddVo addVo) {
        return RestResult.success(service.addYieldApprove(addVo));
    }

    /**
     * 复制产量上报信息
     */
    @PostMapping("/copyYieldApprove")
    @Operation(summary = "复制产量上报信息")
    public RestResult<Boolean> copyYieldApprove(@RequestBody @Valid YieldApproveCopyVo postVo) {
        return RestResult.success(service.copyYieldApprove(postVo));
    }


    /**
     * 查询待审核产量上报数据
     */
    @PostMapping("/queryListAudit")
    @Operation(summary = "查询待审核产量上报数据")
    public RestResult<List<YieldApproveGetVo>> queryListAudit(@RequestBody @Valid YieldApproveQueryVo queryYieldApproveVo) {
        YieldApproveQueryDto queryYieldApproveDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryYieldApproveVo);
        PageInfo<YieldApproveViewDto> pageInfo = service.queryListAudit(queryYieldApproveDto);
        if (Optional.ofNullable(pageInfo).isEmpty() || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(YieldApproveMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList()), page);
    }

    /**
     * 修改产量上报
     *
     * @param putYieldApproveVo 更新产量上报数据vo
     * @return 更新结果
     */
    @PutMapping("/updatePresentNum")
    @Operation(summary = "修改产量上报")
    public RestResult<String> updatePresentNum(@RequestBody @Valid YieldApprovePutVo putYieldApproveVo) {
        Boolean updateFlg = service.updatePresentNum(putYieldApproveVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 线内产量上报
     *
     * @param batchPutVo 批量更新产量上报数据vo
     * @return 更新结果
     */
    @PostMapping("/submit")
    @Operation(summary = "提交产量")
    public RestResult<String> submit(@RequestBody @Valid YieldApproveModifyStateVo batchPutVo) {
        service.modifyInLineState(batchPutVo);
        return RestResult.success("提交成功");
    }

    /**
     * 车缝线外提交产量
     *
     * @param batchPutVo 批量更新产量上报数据vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/outLineSubmit")
    @Operation(summary = "线外提交产量")
    public RestResult<String> outLineSubmit(@RequestBody @Valid YieldApproveModifyStateVo batchPutVo) {
        service.modifyOutLineState(batchPutVo);
        return RestResult.success("提交成功");
    }

    /**
     * 审核产量
     *
     * @param batchPutVo 批量更新产量上报数据vo
     * @return 更新结果
     */
    @PostMapping("/review")
    @Operation(summary = "审核产量")
    public RestResult<String> review(@RequestBody @Valid YieldApproveModifyStateVo batchPutVo) {
        service.reviewData(batchPutVo);
        return RestResult.success("提交成功");
    }

    /**
     * 分页查询产量上报数据列表
     *
     * @param queryYieldApproveVo 查询产量上报数据vo
     * @return 产量上报数据列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询产量上报数据列表")
    public RestResult<List<YieldApproveGetVo>> queryPage(@RequestBody @Valid YieldApproveQueryVo queryYieldApproveVo) {
        // 如果查询条件创建时间和产线不传直接返回空数据
        if (CommonStringUtils.isBlank(queryYieldApproveVo.getLineId()) || (queryYieldApproveVo.getPresentDate() == null
                && CollUtil.isEmpty(queryYieldApproveVo.getPresentDates()))) {
            throw new CheckedException("时间和产线是必选");
        }
        // 1、信息转换处理
        YieldApproveQueryDto queryYieldApproveDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryYieldApproveVo);
        // 2、查询处理
        PageInfo<YieldApproveViewDto> pageInfo = service.queryYieldApprovePage(queryYieldApproveDto);
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            throw new CheckedException("该查询条件查找不到数据");
        }
        List<YieldApproveGetVo> getVoList;
        // 3.处理前端返回状态名称
        getVoList = YieldApproveMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        for (YieldApproveGetVo data : getVoList) {
            int presentNum = getVoList.stream().filter(s -> s.getProcessLibCode().equals(data.getProcessLibCode()) && s.getArticleNo().equals(data.getArticleNo())).mapToInt(YieldApproveGetVo::getPresentNum).sum();
            int exceedQuantity = presentNum + data.getProcessLibTotalNum() - data.getLineTotalNum();
            CellConfigVo build = CellConfigVo.builder().build();
            if (data.getProcessLibTotalNum() != null && data.getApproveStatus() < 2 && exceedQuantity > 0) {
                Map<String, String> map = new HashMap<>(1);
                map.put("color", "red");
                build.setStyle(map);
                data.setExceedMessage("最多可报:" + (data.getLineTotalNum() - data.getProcessLibTotalNum()));
            } else if (!data.getPresentNum().equals(data.getDayNum())) {
                Map<String, String> map = new HashMap<>(1);
                map.put("color", "orange");
                build.setStyle(map);
            }
            data.setPresentNum_cellConfig(build);
        }
        // 4.返回数据信息
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 导出产量上报报表
     *
     * @param param 查询产量上报数据
     */
    @PostMapping("/exportReport")
    @Operation(summary = "导出报工数据")
    public void export(@RequestBody @Valid YieldApproveQueryVo param, HttpServletResponse response) {
        service.exportYieldApprove(YieldApproveMapper.INSTANCE.queryVo2Dto(param), response);
    }


    /**
     * 导出产量上报报表
     *
     * @param param 查询产量上报数据
     */
    @PostMapping("/exportOutLineReport")
    @Operation(summary = "导出报工数据")
    public void exportOutLineReport(@RequestBody @Valid YieldApproveQueryVo param, HttpServletResponse response) {
        service.exportOutLineReport(YieldApproveMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     * 查询产量上报数据报表
     *
     * @param queryYieldApproveVo 查询产量上报数据vo
     * @return 产量上报数据列表
     */
    @PostMapping("/queryReport")
    @Operation(summary = "根据条件分页查询产量上报数据列表")
    public RestResult<List<YieldApproveGetVo>> queryReport(@RequestBody @Valid YieldApproveQueryVo queryYieldApproveVo) {
        // 1、信息转换处理
        YieldApproveQueryDto queryYieldApproveDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryYieldApproveVo);
        // 2、查询处理
        PageInfo<YieldApproveViewDto> pageInfo = service.queryReportPage(queryYieldApproveDto);

        List<YieldApproveGetVo> getVoList = new ArrayList<>();
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
        }
        // 3.处理前端返回状态名称
        getVoList = YieldApproveMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        // 4.返回数据信息
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询吊挂产量上报汇总
     *
     * @param queryParam 查询产量上报数据vo
     * @return 产量上报数据列表
     */
    @PostMapping("/querySummaryReport")
    @Operation(summary = "查询吊挂产量上报工资系统汇总")
    public RestResult<List<YieldApproveSummaryReportVo>> querySummaryReport(@RequestBody @Valid YieldApproveSummaryReportQueryVo queryParam) {
        // 1、信息转换处理
        return RestResult.success(service.querySummaryReport(queryParam));
    }


    /**
     * 分页查询吊挂产量上报汇总
     *
     * @param queryParam 查询产量上报数据vo
     * @return 产量上报数据列表
     */
    @PostMapping("/querySummaryReportPage")
    @Operation(summary = "查询吊挂产量上报工资系统汇总")
    public RestResult<List<YieldApproveSummaryReportVo>> querySummaryReportPage(@RequestBody @Valid YieldApproveSummaryReportQueryVo queryParam) {
        // 1、查询处理
        PageInfo<YieldApproveSummaryReportVo> pageInfo = service.querySummaryReportPage(queryParam);

        // 2.返回数据信息
        List<YieldApproveSummaryReportVo> getVoList = new ArrayList<>();
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(getVoList, PageMapper.INSTANCE.mapping(pageInfo));
        }

        getVoList = pageInfo.getList();

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(getVoList, page);
    }


    /**
     * 导出报工汇总数据
     *
     * @param queryParam 查询产量上报数据vo
     */
    @PostMapping("/exportSummaryReport")
    @Operation(summary = "导出报工汇总数据")
    public void exportSummaryReport(@RequestBody @Valid YieldApproveSummaryReportQueryVo queryParam, HttpServletResponse response) {
        service.exportSummaryReport(queryParam, response);
    }

    /**
     * 查询产量上报数据详情
     *
     * @param id 产量上报数据ID
     * @return 产量上报数据信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据产量上报数据ID查询产量上报数据详情")
    public RestResult<YieldApproveGetVo> queryById(@PathVariable String id) {
        //1、查询处理
        YieldApprove viewYieldApproveDto = biz.queryById(id);
        if (viewYieldApproveDto == null) {
            return RestResult.success(null);
        }

        YieldApproveGetVo getYieldApproveVo = YieldApproveMapper.INSTANCE.entity2Vo(viewYieldApproveDto);
        return RestResult.success(getYieldApproveVo);
    }

    /**
     * 车缝线外产量上报分页查询
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link YieldApproveGetVo }>>
     */
    @PostMapping("/queryOutLinePage")
    @Operation(summary = "车缝线外产量上报分页查询")
    public RestResult<List<YieldApproveSumGetVo>> queryOutLinePage(@RequestBody @Valid YieldApproveQueryVo queryVo) {

        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        PageInfo<YieldApproveSumViewDto> pageInfo = service.queryOutLinePage(queryDto);

        List<YieldApproveSumGetVo> getVoList;
        if (pageInfo == null || CollUtil.isEmpty(pageInfo.getList())) {
            return RestResult.success(null);
        }
        // 3.处理前端返回状态名称
        getVoList = YieldApproveMapper.INSTANCE.sumViewDtoList2Vo(pageInfo.getList());
        // 4.返回数据信息
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 车缝线外产量上报导出
     *
     * @param queryVo  查询vo
     * @param response 响应
     */
    @PostMapping("/exportOutLineApprove")
    @Operation(summary = "车缝线外产量上报导出")
    public void exportOutLineApprove(@RequestBody @Valid YieldApproveQueryVo queryVo, HttpServletResponse response) {
        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportOutLineApprove(queryDto, response);
    }


    /**
     * 修改产量列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link YieldApproveGetVo }>>
     */
    @PostMapping("/queryList")
    @Operation(summary = "修改产量列表")
    public RestResult<List<YieldApproveGetVo>> queryOutLineList(@RequestBody @Valid YieldApproveQueryVo queryVo) {

        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        queryDto.setSortColumn("+printNextId");
        List<YieldApproveViewDto> yieldApproves = service.queryList(queryDto);
        if (CollUtil.isEmpty(yieldApproves)) {
            return RestResult.success(null);
        }
        return RestResult.success(YieldApproveMapper.INSTANCE.viewDtoList2Vo(yieldApproves));
    }

    /**
     * 获取顺序号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link Integer }>>
     */
    @PostMapping("/queryPrintNextIdList")
    @Operation(summary = "获取顺序号列表（报工状态为0的数据才会出现）")
    public RestResult<JSONArray> queryPrintNextIdList(@RequestBody @Valid YieldApproveQueryVo queryVo) {
        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryPrintNextIdList(queryDto));
    }

    /**
     * 获取货号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link JSONArray }>
     */
    @PostMapping("/queryArticleNoList")
    @Operation(summary = "获取货号列表")
    public RestResult<JSONArray> queryArticleNoList(@RequestBody @Valid YieldApproveQueryVo queryVo) {
        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryArticleNoList(queryDto));
    }

    /**
     * 获取顺序号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link Integer }>>
     */
    @PostMapping("/queryFinishPrintNextIdList")
    @Operation(summary = "获取顺序号列表(已完成)")
    public RestResult<JSONArray> queryFinishPrintNextIdList(@RequestBody @Valid YieldApproveQueryVo queryVo) {
        YieldApproveQueryDto queryDto = YieldApproveMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryFinishPrintNextIdList(queryDto));
    }


    /**
     * 增加产量
     *
     * @param addVo 添加vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/batchSaveYield")
    @Operation(summary = "批量修改产量")
    public RestResult<String> batchSaveYield(@RequestBody @Valid YieldApproveBatchAddVo addVo) {
        service.batchSave(addVo);
        return RestResult.success("保存成功");
    }

}
