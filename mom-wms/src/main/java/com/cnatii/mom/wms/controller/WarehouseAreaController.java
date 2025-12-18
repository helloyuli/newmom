package com.cnatii.mom.wms.controller;

import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.wms.biz.WarehouseAreaBiz;
import com.cnatii.mom.common.wms.dto.add.WarehouseAreaAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseAreaModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseAreaQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseAreaViewDto;
import com.cnatii.mom.wms.entity.WarehouseArea;
import com.cnatii.mom.wms.mapper.PageMapper;
import com.cnatii.mom.wms.mapper.WarehouseAreaMapper;
import com.cnatii.mom.wms.service.WarehouseAreaService;
import com.cnatii.mom.wms.vo.input.WarehouseAreaPostVo;
import com.cnatii.mom.wms.vo.input.WarehouseAreaPutVo;
import com.cnatii.mom.wms.vo.output.WarehouseAreaGetVo;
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
 * WMS仓储库区表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse-area")
@Tag(name = "WMS仓储库区表")
public class WarehouseAreaController {

    private final WarehouseAreaBiz biz;

    private final WarehouseAreaService service;

    @Autowired(required = false)
    public WarehouseAreaController(WarehouseAreaBiz biz, WarehouseAreaService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成WMS仓储库区表
     *
     * @param postWarehouseAreaVo 生成WMS仓储库区表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增WMS仓储库区表")
    public RestResult<String> add(@RequestBody @Valid WarehouseAreaPostVo postWarehouseAreaVo) {

        // 1、新增处理
        WarehouseAreaAddDto addDto = WarehouseAreaMapper.INSTANCE.postVo2Dto(postWarehouseAreaVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新WMS仓储库区表
     *
     * @param putWarehouseAreaVo 更新WMS仓储库区表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新WMS仓储库区表")
    public RestResult<String> update(@RequestBody @Valid WarehouseAreaPutVo putWarehouseAreaVo) {

        // 1、更新处理
        WarehouseAreaModifyDto modifyDto = WarehouseAreaMapper.INSTANCE.putVo2Dto(putWarehouseAreaVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除WMS仓储库区表
     *
     * @param id WMS仓储库区表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除WMS仓储库区表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id, LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除WMS仓储库区表
     *
     * @param queryWarehouseAreaVo WMS仓储库区表信息
     * @return 删除结果
     */
    @PostMapping("/deleteList")
    @Operation(summary = "批量删除WMS仓库库区表")
    public RestResult<String> delete(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        if (CollUtil.isEmpty(queryWarehouseAreaVo.getIdList())){
            return RestResult.fail("请勾选要删除的数据");
        }

        Boolean deleteFlg = service.removeBatchByIds(queryWarehouseAreaVo.getIdList(), LoginHelper.getUserId());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询WMS仓储库区表列表
     *
     * @param queryWarehouseAreaVo 查询WMS仓储库区表vo
     * @return WMS仓储库区表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询WMS仓储库区表列表")
    public RestResult<List<WarehouseAreaGetVo>> queryPage(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        //1、信息转换处理
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //2、查询处理
        PageInfo<WarehouseAreaViewDto> pageInfo = service.queryWarehouseAreaPage(queryWarehouseAreaDto);

        List<WarehouseAreaGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseAreaMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询WMS仓储库区表列表（不分页）
     *
     * @param queryWarehouseAreaVo 查询WMS仓储库区表vo
     * @return WMS仓储库区表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询WMS仓储库区表列表")
    public RestResult<List<WarehouseAreaGetVo>> queryList(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {

        //1、信息转换处理
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);

        //2、查询处理
        List<WarehouseArea> viewDtoList = biz.queryList(queryWarehouseAreaDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseAreaGetVo> getVoList = WarehouseAreaMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询WMS仓储库区表详情
     *
     * @param id WMS仓储库区表ID
     * @return WMS仓储库区表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据WMS仓储库区表ID查询WMS仓储库区表详情")
    public RestResult<WarehouseAreaGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarehouseArea viewWarehouseAreaDto = biz.queryById(id);
        if (viewWarehouseAreaDto == null) {
            return RestResult.success(null);
        }

        WarehouseAreaGetVo getWarehouseAreaVo = WarehouseAreaMapper.INSTANCE.entity2Vo(viewWarehouseAreaDto);
        return RestResult.success(getWarehouseAreaVo);
    }


    /**
     * 导出仓储库区详情数据
     *
     * @param param 导出仓储库区详情数据vo
     * @return 仓储库区详情数据
     */
    @PostMapping("/export")
    @Operation(summary = "导出仓储库区详情数据")
    public void export(@RequestBody @Valid WarehouseAreaQueryVo param, HttpServletResponse response) {
        service.export( WarehouseAreaMapper.INSTANCE.queryVo2Dto(param), response);
    }

    /**
     *  查询库区列表
     *
     * @param queryWarehouseAreaVo 查询WMS仓储库区表vo
     * @return {@link RestResult }<{@link List }<{@link WarehouseAreaGetVo }>>
     */
    @PostMapping("/queryAreaList")
    @Operation(summary = "查询库区列表")
    public RestResult<List<WarehouseAreaGetVo>> queryAreaList(@RequestBody @Valid WarehouseAreaQueryVo queryWarehouseAreaVo) {
        // 信息转换
        WarehouseAreaQueryDto queryWarehouseAreaDto = WarehouseAreaMapper.INSTANCE.queryVo2Dto(queryWarehouseAreaVo);
        queryWarehouseAreaDto.setAreaStatus(Boolean.TRUE);

        List<WarehouseArea> viewDtoList = service.queryAreaList(queryWarehouseAreaDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseAreaGetVo> getVoList = WarehouseAreaMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);

    }

}
