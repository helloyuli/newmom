package com.cnatii.mom.pdm.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.pdm.dto.add.WarehouseAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WarehouseModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WarehouseViewDto;
import com.cnatii.mom.pdm.biz.WarehouseBiz;
import com.cnatii.mom.pdm.entity.Warehouse;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WarehouseMapper;
import com.cnatii.mom.pdm.service.WarehouseService;
import com.cnatii.mom.pdm.vo.input.WarehousePostVo;
import com.cnatii.mom.pdm.vo.input.WarehousePutVo;
import com.cnatii.mom.pdm.vo.output.WarehouseGetVo;
import com.cnatii.mom.pdm.vo.query.WarehouseQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 仓库维护表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/warehouse")
@Tag(name = "仓库维护表")
public class WarehouseController {

    private final WarehouseBiz biz;
    private final WarehouseService service;

    @Autowired(required = false)
    public WarehouseController(WarehouseBiz biz, WarehouseService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成仓库维护表
     *
     * @param postWarehouseVo 生成仓库维护表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit
    @Operation(summary = "新增仓库维护表")
    public RestResult<String> add(@RequestBody @Valid WarehousePostVo postWarehouseVo) {

        // 1、新增处理
        WarehouseAddDto addDto = WarehouseMapper.INSTANCE.postVo2Dto(postWarehouseVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新仓库维护表
     *
     * @param putWarehouseVo 更新仓库维护表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新仓库维护表")
    public RestResult<String> update(@RequestBody @Valid WarehousePutVo putWarehouseVo) {

        // 1、更新处理
        WarehouseModifyDto modifyDto = WarehouseMapper.INSTANCE.putVo2Dto(putWarehouseVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除仓库维护表
     *
     * @param id 仓库维护表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除仓库维护表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/batchDelete")
    @Operation(summary = "删除仓库维护表")
    public RestResult<String> batchDelete(@RequestBody @Valid WarehousePutVo putWarehouseVo ) {

        if(CollUtil.isEmpty(putWarehouseVo.getIdList())){
            throw new ServiceException("未选择删除数据");
        }

        Boolean deleteFlg = service.batchDelete(putWarehouseVo.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 分页查询仓库维护表列表
     *
     * @param queryWarehouseVo 查询仓库维护表vo
     * @return 仓库维护表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询仓库维护表列表")
    public RestResult<List<WarehouseGetVo>> queryPage(@RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        //1、信息转换处理
        WarehouseQueryDto queryWarehouseDto = WarehouseMapper.INSTANCE.queryVo2Dto(queryWarehouseVo);

        //2、查询处理
        PageInfo<WarehouseViewDto> pageInfo = biz.queryWarehousePage(queryWarehouseDto);

        List<WarehouseGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = WarehouseMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询仓库维护表列表（不分页）
     *
     * @param queryWarehouseVo 查询仓库维护表vo
     * @return 仓库维护表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询仓库维护表列表")
    public RestResult<List<WarehouseGetVo>> queryList(@RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        //1、信息转换处理
        WarehouseQueryDto queryWarehouseDto = WarehouseMapper.INSTANCE.queryVo2Dto(queryWarehouseVo);

        //2、查询处理
        queryWarehouseDto.setStatus(Boolean.TRUE);
        List<Warehouse> viewDtoList = biz.queryList(queryWarehouseDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<WarehouseGetVo> getVoList = WarehouseMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询仓库维护表详情
     *
     * @param id 仓库维护表ID
     * @return 仓库维护表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据仓库维护表ID查询仓库维护表详情")
    public RestResult<WarehouseGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Warehouse viewWarehouseDto = biz.queryById(id);
        if (viewWarehouseDto == null) {
            return RestResult.success(null);
        }

        WarehouseGetVo getWarehouseVo = WarehouseMapper.INSTANCE.entity2Vo(viewWarehouseDto);
        return RestResult.success(getWarehouseVo);
    }

    @PostMapping("/exportXls")
    @Operation(summary = "仓库维护导出")
    public void exportXls(HttpServletResponse response, @RequestBody @Valid WarehouseQueryVo queryWarehouseVo) {

        WarehouseQueryDto queryWarehouseDto = WarehouseMapper.INSTANCE.queryVo2Dto(queryWarehouseVo);

        //3、查询处理
        service.exportXls(response,queryWarehouseDto);
    }
}
