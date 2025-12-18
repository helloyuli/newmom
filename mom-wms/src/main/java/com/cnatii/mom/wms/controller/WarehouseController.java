package com.cnatii.mom.wms.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.wms.biz.WarehouseBiz;
import com.cnatii.mom.common.wms.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseViewDto;
import com.cnatii.mom.wms.entity.Warehouse;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.WarehouseAreaMapper;
import com.cnatii.mom.wms.mapper.WarehouseMapper;
import com.cnatii.mom.wms.service.WarehouseService;
import com.cnatii.mom.wms.vo.input.WarehousePostVo;
import com.cnatii.mom.wms.vo.input.WarehousePutVo;
import com.cnatii.mom.wms.vo.output.WarehouseGetVo;
import com.cnatii.mom.wms.vo.query.WarehouseAreaQueryVo;
import com.cnatii.mom.wms.vo.query.WarehouseQueryVo;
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
 * WMS仓库表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse")
@Tag(name = "WMS仓库表")
public class WarehouseController {

    private final WarehouseBiz biz;

    private final WarehouseService service;

    @Autowired(required = false)
    public WarehouseController(WarehouseBiz biz, WarehouseService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS仓库表
     *
     * @param postWarehouseVo 生成WMS仓库表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS仓库表")
    public RestResult<String> add(@RequestBody @Valid WarehousePostVo postWarehouseVo) {

        // 1、新增处理
        WarehouseAddDto addDto = WarehouseMapper.INSTANCE.postVo2Dto(postWarehouseVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS仓库表
     *
     * @param putWarehouseVo 更新WMS仓库表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS仓库表")
    public RestResult<String> update(@RequestBody @Valid WarehousePutVo putWarehouseVo) {

        // 1、更新处理
        WarehouseModifyDto modifyDto = WarehouseMapper.INSTANCE.putVo2Dto(putWarehouseVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS仓库表
     *
     * @param id WMS仓库表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS仓库表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id, LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除WMS仓库表
     *
     * @param queryWarehouseVo WMS仓库表信息
     * @return 删除结果
     */
    @PostMapping("/deleteList")
    @Operation(summary = "批量删除WMS仓库表")
    public RestResult<String> delete(@RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        if (CollUtil.isEmpty(queryWarehouseVo.getIdList())){
           return RestResult.fail("请勾选要删除的数据");
        }

        Boolean deleteFlg = service.removeBatchByIds(queryWarehouseVo.getIdList(),LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS仓库表列表
     *
     * @param queryWarehouseVo 查询WMS仓库表vo
     * @return WMS仓库表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS仓库表列表")
    public RestResult<List<WarehouseGetVo>> queryPage(@RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        //1、信息转换处理
        WarehouseQueryDto queryWarehouseDto = WarehouseMapper.INSTANCE.queryVo2Dto(queryWarehouseVo);

        //2、查询处理
        PageInfo<WarehouseViewDto> pageInfo = service.queryWarehousePage(queryWarehouseDto);

        List<WarehouseGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询WMS仓库表列表（不分页）
     *
     * @param queryWarehouseVo 查询WMS仓库表vo
     * @return WMS仓库表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS仓库表列表")
    public RestResult<List<WarehouseGetVo>> queryList(@RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        //1、信息转换处理
        WarehouseQueryDto queryWarehouseDto = WarehouseMapper.INSTANCE.queryVo2Dto(queryWarehouseVo);

        //2、查询处理
        List<Warehouse> viewDtoList = biz.queryList(queryWarehouseDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseGetVo> getVoList = WarehouseMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS仓库表详情
     *
     * @param id WMS仓库表ID
     * @return WMS仓库表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS仓库表ID查询WMS仓库表详情")
    public RestResult<WarehouseGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Warehouse viewWarehouseDto = biz.queryById(id);
        if (viewWarehouseDto == null) {
            return RestResult.success(null);
        }

        WarehouseGetVo getWarehouseVo = WarehouseMapper.INSTANCE.entity2Vo(viewWarehouseDto);
        return RestResult.success(getWarehouseVo);
    }

    /**
     * 导出仓库详情数据
     *
     * @param param 导出仓库详情数据vo
     * @return 仓库详情数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出仓库详情数据")
    public void export(@RequestBody @Valid WarehouseQueryVo param, HttpServletResponse response) {
        service.export( WarehouseMapper.INSTANCE.queryVo2Dto(param), response);
    }


}
