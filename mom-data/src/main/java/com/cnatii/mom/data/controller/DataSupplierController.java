package com.cnatii.mom.data.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.data.biz.DataSupplierBiz;
import com.cnatii.mom.common.data.dto.add.DataSupplierAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSupplierModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSupplierQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSupplierViewDto;
import com.cnatii.mom.data.entity.Supplier;
import com.cnatii.mom.data.mapper.PageMapper;
import com.cnatii.mom.data.mapper.DataSupplierMapper;
import com.cnatii.mom.data.service.DataSupplierService;
import com.cnatii.mom.data.vo.input.DataSupplierPostVo;
import com.cnatii.mom.data.vo.input.DataSupplierPutVo;
import com.cnatii.mom.data.vo.output.DataSupplierGetVo;
import com.cnatii.mom.data.vo.query.DataSupplierQueryVo;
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
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 供应商信息维护 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-07
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/data-supplier")
@Tag(name = "供应商信息维护")
public class DataSupplierController {

    private final DataSupplierBiz biz;

    private final DataSupplierService service;

    @Autowired(required = false)
    public DataSupplierController(DataSupplierBiz biz, DataSupplierService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成供应商信息维护
     *
     * @param postDataSupplierVo 生成供应商信息维护vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增供应商信息维护")
    public RestResult<String> add(@RequestBody @Valid DataSupplierPostVo postDataSupplierVo) {

        // 1、新增处理
        DataSupplierAddDto addDto = DataSupplierMapper.INSTANCE.postVo2Dto(postDataSupplierVo);

        Boolean addFlg = service.add(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新供应商信息维护
     *
     * @param putDataSupplierVo 更新供应商信息维护vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新供应商信息维护")
    public RestResult<String> update(@RequestBody @Valid DataSupplierPutVo putDataSupplierVo) {

        // 1、更新处理
        DataSupplierModifyDto modifyDto = DataSupplierMapper.INSTANCE.putVo2Dto(putDataSupplierVo);

        Boolean updateFlg = service.update(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除供应商信息维护
     *
     * @param id 供应商信息维护Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除供应商信息维护")
    public RestResult<String> delete(@PathVariable String id) {

        UpdateWrapper<Supplier> updateWrapper = new UpdateWrapper<>();
        Boolean deleteFlg = biz.update(updateWrapper.eq("id", id).set("del_flag", 1));

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询供应商信息维护列表
     *
     * @param queryDataSupplierVo 查询供应商信息维护vo
     * @return 供应商信息维护列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询供应商信息维护列表")
    public RestResult<List<DataSupplierGetVo>> queryPage(@RequestBody @Valid DataSupplierQueryVo queryDataSupplierVo) {

        //1、信息转换处理
        DataSupplierQueryDto queryDataSupplierDto = DataSupplierMapper.INSTANCE.queryVo2Dto(queryDataSupplierVo);

        //2、查询处理
        PageInfo<DataSupplierViewDto> pageInfo = service.queryDataSupplierPage(queryDataSupplierDto);

        List<DataSupplierGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = DataSupplierMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询供应商信息维护列表（不分页）
     *
     * @param queryDataSupplierVo 查询供应商信息维护vo
     * @return 供应商信息维护列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询供应商信息维护列表")
    public RestResult<List<DataSupplierGetVo>> queryList(@RequestBody @Valid DataSupplierQueryVo queryDataSupplierVo) {

        //1、信息转换处理
        DataSupplierQueryDto queryDataSupplierDto = DataSupplierMapper.INSTANCE.queryVo2Dto(queryDataSupplierVo);

        //2、查询处理
        List<Supplier> viewDtoList = biz.queryList(queryDataSupplierDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<DataSupplierGetVo> getVoList = DataSupplierMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询供应商信息维护详情
     *
     * @param id 供应商信息维护ID
     * @return 供应商信息维护信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据供应商信息维护ID查询供应商信息维护详情")
    public RestResult<DataSupplierGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        Supplier viewSupplierDto = biz.queryById(id);
        if (viewSupplierDto == null) {
            return RestResult.success(null);
        }

        DataSupplierGetVo getDataSupplierVo = DataSupplierMapper.INSTANCE.entity2Vo(viewSupplierDto);
        return RestResult.success(getDataSupplierVo);
    }


    /**
     * 供应商通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入供应商数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {

        return service.importExcel(file);
    }



    /**
     * 导出供应商信息
     *
     * @param param 导出供应商信息vo
     * @return 导出供应商信息
     */
    @PostMapping("/export")
    @Operation(summary = "导出供应商信息详情数据")
    public void export(@RequestBody @Valid  DataSupplierQueryVo param, HttpServletResponse response) {
        service.export(DataSupplierMapper.INSTANCE.queryVo2Dto(param), response);
    }

}
