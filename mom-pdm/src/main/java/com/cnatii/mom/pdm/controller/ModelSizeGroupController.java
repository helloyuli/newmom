package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupMapper;
import com.cnatii.mom.pdm.service.ModelSizeGroupService;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupCountryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupCountryQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


/**
 * <p>
 * 款式尺寸表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-size-group")
@Tag(name = "款式尺寸表")
public class ModelSizeGroupController {

    private final ModelSizeGroupService service;

    @Autowired(required = false)
    public ModelSizeGroupController(ModelSizeGroupService service) {
        this.service = service;
    }

    /**
     * 通过款号（模糊查询）查询ModelSizeGroup里面的国家+款号+阶段信息
     *
     * @param queryVo 查询参数
     * @return 国家+款号+阶段信息列表
     */
    @PostMapping(value = "/queryModelSizeGroupCountry")
    @Operation(summary = "通过款号（模糊查询）查询ModelSizeGroup里面的国家+款号+阶段信息")
    public RestResult<List<ModelSizeGroupCountryVo>> queryModelSizeGroupCountry(@RequestBody @Valid ModelSizeGroupCountryQueryVo queryVo) {
        List<ModelSizeGroupCountryVo> result = service.queryModelSizeGroupCountry(queryVo);
        return RestResult.success(result);
    }

    @PostMapping("/queryDetailByModelId")
    @Operation(summary = "根据款式id查询尺寸库详情")
    public RestResult<ObjectNode> queryDetailByModelId(@RequestBody @Valid ModelSizeGroupQueryVo queryModelSizeGroupVo) {

        if (StrUtil.isBlank(queryModelSizeGroupVo.getModelId())){
            throw new ServiceException("款式主键未传");
        }

        return service.queryDetailByModelId(queryModelSizeGroupVo.getModelId());
    }

    @PostMapping("/queryDetail")
    @Operation(summary = "根据款式id查询尺寸库详情")
    public RestResult<ObjectNode> queryDetail(@RequestBody @Valid ModelSizeGroupQueryVo queryModelSizeGroupVo) {

        if (StrUtil.isBlank(queryModelSizeGroupVo.getModelId())){
            throw new ServiceException("款式主键未传");
        }

        return service.queryDetail(ModelSizeGroupMapper.INSTANCE.queryVo2Dto(queryModelSizeGroupVo));
    }

    @PostMapping("/taQueryDetailByModelId")
    @Operation(summary = "同安根据款式id查询尺寸库详情")
    public RestResult<ObjectNode> taQueryDetailByModelId(@RequestBody @Valid ModelSizeGroupQueryVo queryModelSizeGroupVo) {

        if (StrUtil.isBlank(queryModelSizeGroupVo.getModelId())) {
            throw new ServiceException("款式主键未传");
        }

        return service.taQueryDetailByModelId(queryModelSizeGroupVo.getModelId());
    }

    @PostMapping("/taQueryPrintDetail")
    @Operation(summary = "打印规格表(款主键|尺码)")
    public RestResult<com.alibaba.fastjson.JSONObject> taQueryPrintDetail(@RequestBody @Valid ModelSizeGroupQueryVo queryModelSizeGroupVo) {


        return service.taQueryPrintDetail(queryModelSizeGroupVo);
    }

    @PostMapping("/saveOrUpdate")
    @Operation(summary = "尺寸  新增行或者编辑行")
    public RestResult<String> saveOrUpdate(@RequestBody String param) {
        Boolean saveFlg = service.saveOrUpdate(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式尺寸库详情表")
    public RestResult<String> delete(@PathVariable String id) {

        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PutMapping("/batchSaveOrUpdate")
    @Operation(summary = "批量编辑或者批量保存")
    public RestResult<String> batchSaveOrUpdate(@RequestBody String param) {


        Boolean  saveFlg = service.batchSaveOrUpdate(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


    @PostMapping("/importDetail")
    @Operation(summary = "导入尺寸表详情")
    public RestResult<String> importDetail(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId){
        service.importDetail(file,modelId);
        return RestResult.success("导入成功");
    }

    @PostMapping("/taImportDetail")
    @Operation(summary = "同安导入尺寸表详情", description = "同安导入尺寸表详情, 覆盖导入。删除旧的尺码数据")
    public RestResult<String> taImportDetail(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {
        service.taImportDetail(file, modelId);
        return RestResult.success("导入成功");
    }

    @PostMapping("/export")
    @Operation(summary = "导出尺寸表详情")
    public void export(@RequestBody ModelSizeGroupQueryVo queryModelSizeGroupVo, HttpServletResponse response){
        service.export(queryModelSizeGroupVo,response);
    }

    @PostMapping("/syncSizeGroup")
    @Operation(summary = "同步款式至尺寸库")
    public RestResult<String> syncSizeGroup(@RequestBody ObjectNode node){
        Boolean syncBoolean = service.syncSizeGroup(node);
        return syncBoolean ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    @PostMapping("/syncObtainSizeGroupDetail")
    @Operation(summary = "同步获取款式至尺寸库详情")
    public RestResult<String> syncObtainSizeGroupDetail(@RequestBody String param){
        Boolean syncBoolean = service.syncObtainSizeGroupDetail(param);
        return syncBoolean ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }


    @PostMapping("/queryDetailByModelIdAndSize")
    @Operation(summary = "巡检用于获取尺寸信息接口")
    public RestResult<Object> queryDetailByModelIdAndSize(@RequestBody String param){
        return service.queryDetailByModelIdAndSize(param);
    }
}
