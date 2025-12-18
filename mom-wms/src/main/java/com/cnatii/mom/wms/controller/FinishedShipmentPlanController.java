package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.wms.biz.FinishedShipmentPlanBiz;
import com.cnatii.mom.common.wms.dto.add.FinishedShipmentPlanAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedShipmentPlanModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedShipmentPlanQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedShipmentPlanViewDto;
import com.cnatii.mom.wms.entity.FinishedShipmentPlan;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.FinishedShipmentPlanMapper;
import com.cnatii.mom.wms.service.FinishedShipmentPlanService;
import com.cnatii.mom.wms.vo.input.FinishedShipmentPlanPostVo;
import com.cnatii.mom.wms.vo.input.FinishedShipmentPlanPutVo;
import com.cnatii.mom.wms.vo.output.FinishedShipmentPlanGetVo;
import com.cnatii.mom.wms.vo.query.FinishedShipmentPlanQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 成品仓出货计划表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/finished-shipment-plan")
@Tag(name = "成品仓出货计划表")
public class FinishedShipmentPlanController {

    private final FinishedShipmentPlanBiz biz;

    @Resource
    private FinishedShipmentPlanService service;

    @Autowired(required = false)
    public FinishedShipmentPlanController(FinishedShipmentPlanBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成成品仓出货计划表
     *
     * @param postFinishedShipmentPlanVo 生成成品仓出货计划表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增成品仓出货计划表")
    public RestResult<String> add(@RequestBody @Valid FinishedShipmentPlanPostVo postFinishedShipmentPlanVo) {

        // 1、新增处理
        FinishedShipmentPlanAddDto addDto = FinishedShipmentPlanMapper.INSTANCE.postVo2Dto(postFinishedShipmentPlanVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新成品仓出货计划表
     *
     * @param putFinishedShipmentPlanVo 更新成品仓出货计划表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新成品仓出货计划表")
    public RestResult<String> update(@RequestBody @Valid FinishedShipmentPlanPutVo putFinishedShipmentPlanVo) {

        // 1、更新处理
        FinishedShipmentPlanModifyDto modifyDto = FinishedShipmentPlanMapper.INSTANCE.putVo2Dto(putFinishedShipmentPlanVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除成品仓出货计划表
     *
     * @param id 成品仓出货计划表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除成品仓出货计划表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询成品仓出货计划表列表
     *
     * @param queryFinishedShipmentPlanVo 查询成品仓出货计划表vo
     * @return 成品仓出货计划表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询成品仓出货计划表列表")
    public RestResult<List<FinishedShipmentPlanGetVo>> queryPage(@RequestBody @Valid FinishedShipmentPlanQueryVo queryFinishedShipmentPlanVo) {

        //1、信息转换处理
        FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto = FinishedShipmentPlanMapper.INSTANCE.queryVo2Dto(queryFinishedShipmentPlanVo);

        //2、查询处理
        PageInfo<FinishedShipmentPlanViewDto> pageInfo = service.queryFinishedShipmentPlanPage(queryFinishedShipmentPlanDto);

        List<FinishedShipmentPlanGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = FinishedShipmentPlanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询成品仓出货计划表列表（不分页）
     *
     * @param queryFinishedShipmentPlanVo 查询成品仓出货计划表vo
     * @return 成品仓出货计划表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询成品仓出货计划表列表")
    public RestResult<List<FinishedShipmentPlanGetVo>> queryList(@RequestBody @Valid FinishedShipmentPlanQueryVo queryFinishedShipmentPlanVo) {

        //1、信息转换处理
        FinishedShipmentPlanQueryDto queryFinishedShipmentPlanDto = FinishedShipmentPlanMapper.INSTANCE.queryVo2Dto(queryFinishedShipmentPlanVo);

        //2、查询处理
        List<FinishedShipmentPlan> viewDtoList = biz.queryList(queryFinishedShipmentPlanDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<FinishedShipmentPlanGetVo> getVoList = FinishedShipmentPlanMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询成品仓出货计划表详情
     *
     * @param id 成品仓出货计划表ID
     * @return 成品仓出货计划表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据成品仓出货计划表ID查询成品仓出货计划表详情")
    public RestResult<FinishedShipmentPlanGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        FinishedShipmentPlan viewFinishedShipmentPlanDto = biz.queryById(id);
        if (viewFinishedShipmentPlanDto == null) {
            return RestResult.success(null);
        }

        FinishedShipmentPlanGetVo getFinishedShipmentPlanVo = FinishedShipmentPlanMapper.INSTANCE.entity2Vo(viewFinishedShipmentPlanDto);
        return RestResult.success(getFinishedShipmentPlanVo);
    }


    /**
     *  通过excel表格导入出货计划表
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importPlan")
    @Operation(summary = "通过excel表格导入出货计划表")
    public RestResult<String> importPlan(@RequestParam("file") MultipartFile file) {
        Boolean importExcel = service.importPlan(file);

        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     *  导出出货计划表
     *
     * @param queryVo 查询条件
     * @param response 响应
     */
    @PostMapping("/exportPlan")
    @Operation(summary = "导出出货计划表")
    public void exportPlan(@RequestBody @Valid FinishedShipmentPlanQueryVo queryVo, HttpServletResponse response) {
        // 信息转换
        FinishedShipmentPlanQueryDto queryDto = FinishedShipmentPlanMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportPlan(queryDto, response);
    }


    /**
     *  PDA-成品仓出库
     *
     * @param putVo 出货计划表
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/finishedDelivery")
    @Operation(summary = "PDA-成品仓出库")
    @RepeatSubmit
    public RestResult<String> finishedDelivery(@RequestBody @Valid FinishedShipmentPlanPutVo putVo) {
        // 信息转换
        FinishedShipmentPlanModifyDto modifyDto = FinishedShipmentPlanMapper.INSTANCE.putVo2Dto(putVo);

        Boolean outboundFlg = service.finishedDelivery(modifyDto);

        return outboundFlg ? RestResult.success("出货成功") : RestResult.fail("出货失败");
    }

}
