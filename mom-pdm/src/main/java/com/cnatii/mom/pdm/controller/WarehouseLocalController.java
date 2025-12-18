package com.cnatii.mom.pdm.controller;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.pdm.biz.WarehouseLocalBiz;
import com.cnatii.mom.common.pdm.dto.add.WarehouseLocalAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseLocalViewDto;
import com.cnatii.mom.pdm.entity.WarehouseLocal;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WarehouseLocalMapper;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import com.cnatii.mom.pdm.vo.input.WarehouseLocalPostVo;
import com.cnatii.mom.pdm.vo.input.WarehouseLocalPutVo;
import com.cnatii.mom.pdm.vo.output.WarehouseLocalGetVo;
import com.cnatii.mom.pdm.vo.query.WarehouseLocalQueryVo;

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
 * 库位维护表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse-local")
@Tag(name = "库位维护表")
public class WarehouseLocalController {

    private final WarehouseLocalBiz biz;
    private final WarehouseLocalService service;

    @Autowired(required = false)
    public WarehouseLocalController(WarehouseLocalBiz biz, WarehouseLocalService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成库位维护表
     *
     * @param postWarehouseLocalVo 生成库位维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增库位维护表")
    public RestResult<String> add(@RequestBody @Valid WarehouseLocalPostVo postWarehouseLocalVo) {

        // 1、新增处理
        WarehouseLocalAddDto addDto = WarehouseLocalMapper.INSTANCE.postVo2Dto(postWarehouseLocalVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新库位维护表
     *
     * @param putWarehouseLocalVo 更新库位维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新库位维护表")
    public RestResult<String> update(@RequestBody @Valid WarehouseLocalPutVo putWarehouseLocalVo) {

        // 1、更新处理
        WarehouseLocalModifyDto modifyDto = WarehouseLocalMapper.INSTANCE.putVo2Dto(putWarehouseLocalVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除库位维护表
     *
     * @param id 库位维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除库位维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = biz.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/batchDelete")
    @Operation(summary = "删除仓库维护表")
    public RestResult<String> batchDelete(@RequestBody @Valid WarehouseLocalPutVo putWarehouseLocalVo) {

        if(CollUtil.isEmpty(putWarehouseLocalVo.getIdList())){
            throw new ServiceException("未选择删除数据");
        }

        boolean deleteFlg = biz.removeBatchByIds(putWarehouseLocalVo.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 分页查询库位维护表列表
     *
     * @param queryWarehouseLocalVo 查询库位维护表vo
     * @return 库位维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询库位维护表列表")
    public RestResult<List<WarehouseLocalGetVo>> queryPage(@RequestBody @Valid WarehouseLocalQueryVo queryWarehouseLocalVo) {

        //1、信息转换处理
        WarehouseLocalQueryDto queryWarehouseLocalDto = WarehouseLocalMapper.INSTANCE.queryVo2Dto(queryWarehouseLocalVo);

        //2、查询处理
        PageInfo<WarehouseLocalViewDto> pageInfo = service.queryWarehouseLocalPage(queryWarehouseLocalDto);

        List<WarehouseLocalGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseLocalMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
            getVoList.forEach( f-> f.setQrCode(ScanCodeType.KW.getCode()+f.getLocalCode()));
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询库位维护表列表（不分页）
     *
     * @param queryWarehouseLocalVo 查询库位维护表vo
     * @return 库位维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询库位维护表列表")
    public RestResult<List<WarehouseLocalGetVo>> queryList(@RequestBody @Valid WarehouseLocalQueryVo queryWarehouseLocalVo) {

        //1、信息转换处理
        WarehouseLocalQueryDto queryWarehouseLocalDto = WarehouseLocalMapper.INSTANCE.queryVo2Dto(queryWarehouseLocalVo);

        //2、查询处理
        queryWarehouseLocalDto.setStatus(Boolean.TRUE);
        List<WarehouseLocal> viewDtoList = biz.queryList(queryWarehouseLocalDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseLocalGetVo> getVoList = WarehouseLocalMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询库位维护表详情
     *
     * @param id 库位维护表ID
     * @return 库位维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据库位维护表ID查询库位维护表详情")
    public RestResult<WarehouseLocalGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        WarehouseLocal viewWarehouseLocalDto = biz.queryById(id);
        if (viewWarehouseLocalDto == null) {
            return RestResult.success(null);
        }

        WarehouseLocalGetVo getWarehouseLocalVo = WarehouseLocalMapper.INSTANCE.entity2Vo(viewWarehouseLocalDto);
        return RestResult.success(getWarehouseLocalVo);
    }


    @PostMapping("/exportXls")
    @Operation(summary = "库位维护导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid WarehouseLocalQueryVo queryWarehouseLocalVo) {

        WarehouseLocalQueryDto queryWarehouseLocalDto = WarehouseLocalMapper.INSTANCE.queryVo2Dto(queryWarehouseLocalVo);

        //3、查询处理
        service.exportXls(response,queryWarehouseLocalDto);
    }

    @GetMapping("/queryTree")
    @Operation(summary = "查询库位树形数据，")
    public RestResult<Object> queryTree() {

        //1、查询处理
        return RestResult.success(service.queryTree());
    }
}
