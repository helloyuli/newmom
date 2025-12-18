package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.pdm.biz.WarehouseAreaBiz;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.pdm.entity.WarehouseArea;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WarehouseAreaMapper;
import com.cnatii.mom.pdm.service.WarehouseAreaService;
import com.cnatii.mom.pdm.vo.input.WarehouseAreaPostVo;
import com.cnatii.mom.pdm.vo.input.WarehouseAreaPutVo;
import com.cnatii.mom.pdm.vo.output.WarehouseAreaGetVo;
import com.cnatii.mom.pdm.vo.query.WarehouseAreaQueryVo;

import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import cn.hutool.core.collection.CollUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 库区维护表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse-area")
@Tag(name = "库区维护表")
public class WarehouseAreaController {

    private final WarehouseAreaBiz biz;
    private final WarehouseAreaService service;

    @Autowired(required = false)
    public WarehouseAreaController(WarehouseAreaBiz biz, WarehouseAreaService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成库区维护表
     *
     * @param postWarehouseAreaVo 生成库区维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增库区维护表")
    public RestResult<String> add(@RequestBody @Valid WarehouseAreaPostVo postWarehouseAreaVo) {

        // 1、新增处理
        WarehouseAreaAddDto addDto = WarehouseAreaMapper.INSTANCE.postVo2Dto(postWarehouseAreaVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新库区维护表
     *
     * @param putWarehouseAreaVo 更新库区维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新库区维护表")
    public RestResult<String> update(@RequestBody @Valid WarehouseAreaPutVo putWarehouseAreaVo) {

        // 1、更新处理
        WarehouseAreaModifyDto modifyDto = WarehouseAreaMapper.INSTANCE.putVo2Dto(putWarehouseAreaVo);

        Boolean updateFlg = biz.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除库区维护表
     *
     * @param id 库区维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除库区维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/queryList")
    @Operation(summary = "不分页查询列表")
    public RestResult<List<WarehouseAreaGetVo>> queryList(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        //1、信息转换处理
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //2、查询处理
        queryWarehouseAreaDto.setStatus(Boolean.TRUE);
        List<WarehouseArea> warehouseAreas = biz.queryList(queryWarehouseAreaDto);
        if (CollUtil.isEmpty(warehouseAreas)){
            return null;
        }

        return RestResult.success(WarehouseAreaMapper.INSTANCE.entityList2VoList(warehouseAreas));
    }
    /**
     * 分页查询库区维护表列表
     *
     * @param queryWarehouseAreaVo 查询库区维护表vo
     * @return 库区维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询库区维护表列表")
    public RestResult<List<WarehouseAreaGetVo>> queryPage(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        //1、信息转换处理
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //2、查询处理
        PageInfo<WarehouseAreaViewDto> pageInfo = service.queryWarehouseAreaPage(queryWarehouseAreaDto);

        List<WarehouseAreaGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseAreaMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach( f-> f.setQrCode(ScanCodeType.KQ.getCode()+f.getAreaCode()));
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    @PostMapping("/batchDelete")
    @Operation(summary = "删除仓库维护表")
    public RestResult<String> batchDelete(@RequestBody @Valid WarehouseAreaPutVo putWarehouseAreaVo) {

        if(CollUtil.isEmpty(putWarehouseAreaVo.getIdList())){
            throw new ServiceException("未选择删除数据");
        }

        Boolean deleteFlg = service.batchDelete(putWarehouseAreaVo.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }



    /**
     * 查询库区维护表详情
     *
     * @param id 库区维护表ID
     * @return 库区维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据库区维护表ID查询库区维护表详情")
    public RestResult<WarehouseAreaGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarehouseArea viewWarehouseAreaDto = biz.queryById(id);
        if (viewWarehouseAreaDto == null) {
            return RestResult.success(null);
        }

        WarehouseAreaGetVo getWarehouseAreaVo = WarehouseAreaMapper.INSTANCE.entity2Vo(viewWarehouseAreaDto);
        getWarehouseAreaVo.setAreaTypeName(getWarehouseAreaVo.getAreaType().equals(BooleanEnum.NO.getCode()) ? "备料区" : "拣货区");
        return RestResult.success(getWarehouseAreaVo);
    }


    @PostMapping("/exportXls")
    @Operation(summary = "库区维护导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //3、查询处理
        service.exportXls(response,queryWarehouseAreaDto);
    }
}
