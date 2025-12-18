package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.wms.biz.PackingAreaBiz;
import com.cnatii.mom.common.wms.dto.add.PackingAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.PackingAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.PackingAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.PackingAreaViewDto;
import com.cnatii.mom.wms.entity.PackingArea;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.PackingAreaMapper;
import com.cnatii.mom.wms.service.PackingAreaService;
import com.cnatii.mom.wms.vo.input.PackingAreaPostVo;
import com.cnatii.mom.wms.vo.input.PackingAreaPutVo;
import com.cnatii.mom.wms.vo.output.PackingAreaGetVo;
import com.cnatii.mom.wms.vo.output.PackingAreaReportBHGetVo;
import com.cnatii.mom.wms.vo.query.PackingAreaQueryVo;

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
 * 成品仓装箱区表 前端控制器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/packing-area")
@Tag(name = "成品仓装箱区表")
public class PackingAreaController {

    private final PackingAreaBiz biz;

    @Resource
    private PackingAreaService service;

    @Autowired(required = false)
    public PackingAreaController(PackingAreaBiz biz) {
        this.biz = biz;
    }


    /**
     * 生成成品仓装箱区表
     *
     * @param postPackingAreaVo 生成成品仓装箱区表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增成品仓装箱区表")
    public RestResult<String> add(@RequestBody @Valid PackingAreaPostVo postPackingAreaVo) {

        // 1、新增处理
        PackingAreaAddDto addDto = PackingAreaMapper.INSTANCE.postVo2Dto(postPackingAreaVo);

        Boolean addFlg = biz.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新成品仓装箱区表
     *
     * @param putPackingAreaVo 更新成品仓装箱区表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新成品仓装箱区表")
    public RestResult<String> update(@RequestBody @Valid PackingAreaPutVo putPackingAreaVo) {

        // 1、更新处理
        PackingAreaModifyDto modifyDto = PackingAreaMapper.INSTANCE.putVo2Dto(putPackingAreaVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除成品仓装箱区表
     *
     * @param id 成品仓装箱区表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除成品仓装箱区表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询成品仓装箱区表列表
     *
     * @param queryPackingAreaVo 查询成品仓装箱区表vo
     * @return 成品仓装箱区表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询成品仓装箱区表列表")
    public RestResult<List<PackingAreaGetVo>> queryPage(@RequestBody @Valid PackingAreaQueryVo queryPackingAreaVo) {

        //1、信息转换处理
        PackingAreaQueryDto queryPackingAreaDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryPackingAreaVo);

        //2、查询处理
        PageInfo<PackingAreaViewDto> pageInfo = service.queryPackingAreaPage(queryPackingAreaDto);

        List<PackingAreaGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = PackingAreaMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询成品仓装箱区表列表（不分页）
     *
     * @param queryPackingAreaVo 查询成品仓装箱区表vo
     * @return 成品仓装箱区表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询成品仓装箱区表列表")
    public RestResult<List<PackingAreaGetVo>> queryList(@RequestBody @Valid PackingAreaQueryVo queryPackingAreaVo) {

        //1、信息转换处理
        PackingAreaQueryDto queryPackingAreaDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryPackingAreaVo);

        //2、查询处理
        List<PackingArea> viewDtoList = biz.queryList(queryPackingAreaDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PackingAreaGetVo> getVoList = PackingAreaMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询成品仓装箱区表列表（不分页）
     *
     * @param queryPackingAreaVo 查询成品仓装箱区表vo
     * @return 成品仓装箱区表列表
     */
    @PostMapping("/queryCaseCodeList")
    @Operation(summary = "根据条件查询成品仓装箱区表列表")
    public RestResult<List<PackingAreaGetVo>> queryCaseCodeList(@RequestBody @Valid PackingAreaQueryVo queryPackingAreaVo) {

        //1、信息转换处理
        PackingAreaQueryDto queryPackingAreaDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryPackingAreaVo);

        //2、查询处理
        List<PackingAreaViewDto> viewDtoList = service.queryCaseCodeList(queryPackingAreaDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PackingAreaGetVo> getVoList = PackingAreaMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询成品出库对应仓装箱区表列表（不分页）
     *
     * @param queryPackingAreaVo 查询成品仓装箱区表vo
     * @return 成品仓装箱区表列表
     */
    @PostMapping("/queryFinishDeliveryList")
    @Operation(summary = "根据条件查询成品出库对应仓装箱区表列表")
    public RestResult<List<PackingAreaGetVo>> queryFinishDeliveryList(@RequestBody @Valid PackingAreaQueryVo queryPackingAreaVo) {

        //1、信息转换处理
        PackingAreaQueryDto queryPackingAreaDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryPackingAreaVo);

        //2、查询处理
        List<PackingAreaViewDto> viewDtoList = service.queryFinishDeliveryList(queryPackingAreaDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<PackingAreaGetVo> getVoList = PackingAreaMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询成品仓装箱区表详情
     *
     * @param id 成品仓装箱区表ID
     * @return 成品仓装箱区表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据成品仓装箱区表ID查询成品仓装箱区表详情")
    public RestResult<PackingAreaGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        PackingArea viewPackingAreaDto = biz.queryById(id);
        if (viewPackingAreaDto == null) {
            return RestResult.success(null);
        }

        PackingAreaGetVo getPackingAreaVo = PackingAreaMapper.INSTANCE.entity2Vo(viewPackingAreaDto);
        return RestResult.success(getPackingAreaVo);
    }


    /**
     *  通过excel表格导入成品仓装箱区表
     *
     * @param file 文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importArea")
    @Operation(summary = "通过excel表格导入成品仓装箱区表")
    public RestResult<String> importArea(@RequestParam("file") MultipartFile file) {
        Boolean importExcel = service.importArea(file);

        return importExcel ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     *  导出成品仓装箱区表
     *
     * @param queryPackingAreaVo 查询成品仓装箱区表vo
     * @param response 响应
     */
    @PostMapping("/exportArea")
    @Operation(summary = "导出成品仓装箱区表")
    public void exportArea(@RequestBody @Valid PackingAreaQueryVo queryPackingAreaVo, HttpServletResponse response) {
        // 信息转换
        PackingAreaQueryDto queryPackingAreaDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryPackingAreaVo);

        service.exportArea(queryPackingAreaDto, response);
    }


    /**
     *  PDA-装箱出库
     *
     * @param putVo 修改vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/packingShipment")
    @Operation(summary = "PDA-装箱出货")
    @RepeatSubmit
    public RestResult<String> packingOutbound(@RequestBody @Valid PackingAreaPutVo putVo) {
        // 1.信息转换
        PackingAreaModifyDto modifyDto = PackingAreaMapper.INSTANCE.putVo2Dto(putVo);

        Boolean outboundFlg = service.packingShipment(modifyDto);

        return outboundFlg ? RestResult.success("出货成功") : RestResult.fail("出货失败");
    }


    /**
     *  PDA-成品仓入库
     *
     * @param putVo 修改vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/finishedWarehouse")
    @Operation(summary = "PDA-成品仓入库")
    @RepeatSubmit
    public RestResult<String> finishedDelivery(@RequestBody @Valid PackingAreaPutVo putVo) {
        // 1.信息转换
        PackingAreaModifyDto modifyDto = PackingAreaMapper.INSTANCE.putVo2Dto(putVo);

        Boolean receiptFlg = service.finishedWarehouse(modifyDto);

        return receiptFlg ? RestResult.success("入库成功") : RestResult.fail("入库失败");
    }


    /**
     *  PDA-成品仓调拨
     *
     * @param putVo 修改vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/finishedTransfer")
    @Operation(summary = "PDA-成品仓调拨")
    @RepeatSubmit
    public RestResult<String> finishedTransfer(@RequestBody @Valid PackingAreaPutVo putVo) {
        // 1.信息转换
        PackingAreaModifyDto modifyDto = PackingAreaMapper.INSTANCE.putVo2Dto(putVo);

        return  RestResult.success(service.finishedTransfer(modifyDto));
    }


    /**
     *  PAD报工查询-查询成品仓装箱区表列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link PackingAreaReportBHGetVo }>>
     */
    @PostMapping("/queryPackingAreaReportList")
    @Operation(summary = "PAD报工查询-查询成品仓装箱区表列表")
    public RestResult<List<PackingAreaReportBHGetVo>> queryPackingAreaList(@RequestBody @Valid PackingAreaQueryVo queryVo) {
        // 1.信息转换
        PackingAreaQueryDto queryDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryVo);

        List<PackingAreaReportBHGetVo> viewDtoList = service.queryPackingAreaReportList(queryDto);

        return RestResult.success(viewDtoList);
    }



    /**
     *  查询成品仓装箱区表列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link PackingAreaReportBHGetVo }>>
     */
    @PostMapping("/queryFinishReportPage")
    @Operation(summary = "查询成品仓装箱区表列表")
    public RestResult<List<PackingAreaGetVo>> queryFinishReportPage(@RequestBody @Valid PackingAreaQueryVo queryVo) {
        // 1.信息转换
        PackingAreaQueryDto queryDto = PackingAreaMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<PackingAreaViewDto> viewDtoList = service.queryFinishReportPage(queryDto);

        List<PackingAreaGetVo> getVoList = new ArrayList<>();

        if (viewDtoList != null) {
            getVoList = PackingAreaMapper.INSTANCE.viewDtoList2Vo(viewDtoList.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(viewDtoList);

        return RestResult.success(getVoList, page);
    }

}
