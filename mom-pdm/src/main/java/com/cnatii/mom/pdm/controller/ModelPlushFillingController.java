package com.cnatii.mom.pdm.controller;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.pdm.biz.ModelConfirmBiz;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
import com.cnatii.mom.pdm.service.ModelPlushFillingDetailService;
import com.cnatii.mom.pdm.service.ModelPlushFillingService;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingQueryVo;

import com.fasterxml.jackson.databind.node.ObjectNode;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 款式详情充绒表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-plush-filling")
@Tag(name = "款式详情充绒表")
public class ModelPlushFillingController {

    private final ModelPlushFillingService service;

    private final ModelPlushFillingDetailService serviceDetail;

    private final ModelConfirmBiz modelConfirmBiz;


    @Autowired(required = false)
    public ModelPlushFillingController(ModelPlushFillingService service, ModelPlushFillingDetailService serviceDetail, ModelConfirmBiz modelConfirmBiz) {
        this.service = service;
        this.serviceDetail = serviceDetail;
        this.modelConfirmBiz = modelConfirmBiz;
    }


    @PostMapping("/queryDetailByModelId")
    @Operation(summary = "根据款式id查询充绒表详情")
    public RestResult<Object> queryDetailBySizeGroupId(@RequestBody @Valid ModelPlushFillingQueryVo fillingQueryVo) {
        if (StrUtil.isBlank(fillingQueryVo.getModelId())){
            throw new ServiceException("款式主键未传");
        }
        return RestResult.success(service.queryDetailByModelId(fillingQueryVo));
    }

    @PostMapping("/saveOrUpdate")
    @Operation(summary = "充绒表新增行或者编辑行")
    public RestResult<String> saveOrUpdate(@RequestBody String param) {
        Boolean saveFlg = service.saveOrUpdate(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款充绒表详情表")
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
    @Operation(summary = "导入充绒表详情-博格导入")
    public RestResult<String> importDetail(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId){
        service.sizeSampleAreaImport(file,modelId);
        return RestResult.success("导入成功");
    }

    @PostMapping("/export")
    @Operation(summary = "导出充绒表详情")
    public void export(@RequestBody ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response){
        service.export(fillingQueryVo,response);
    }


    @PostMapping("/etSizeSampleAreaImport")
    @Operation(summary = "ET导入")
    public RestResult<String> sizeSampleAreaImport(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId){
        service.etSizeSampleAreaImport(file,modelId);
        return RestResult.success("导入成功");
    }


    /**
     * 尺寸和毛绒使用预览
     *
     * @param fillingQueryVo 填写查询vo
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/01/06 14:08:32
     */
    @PostMapping("/sizeAndPlushUsagePreview")
    @Operation(summary = "尺码充绒用量预览")
    public RestResult<ObjectNode> sizeAndPlushUsagePreview(@RequestBody ModelPlushFillingQueryVo fillingQueryVo){
        return service.sizeAndPlushUsagePreview(fillingQueryVo);
    }


    /**
     * 尺码充绒用量预览导出
     *
     * @param fillingQueryVo 填写查询vo
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/01/06 14:08:32
     */
    @PostMapping("/sizeAndPlushUsagePreviewExport")
    @Operation(summary = "尺码充绒用量预览导出")
    public void sizeAndPlushUsagePreviewExport(@RequestBody ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response){
         service.sizeAndPlushUsagePreviewExport(fillingQueryVo,response);
    }

    /**
     * 重新计算
     *
     * @param fillingQueryVo 填写查询vo
     * @author lifuhao
     * @date 2025/01/15 11:06:07
     */
    @PostMapping("/recalculate")
    @Operation(summary = "尺码充绒相关数据重新计算")
    public RestResult<String> recalculate(@RequestBody ModelPlushFillingQueryVo fillingQueryVo){
        return service.recalculate(fillingQueryVo)? RestResult.success("重新计算成功") : RestResult.fail("重新计算失败");
    }


    @PutMapping("/updateModelPlushFillingDetailOrAddImage")
    @Operation(summary = "充绒明细和图片编辑保存")
    public RestResult<String> updateModelPlushFillingDetail(@RequestBody ModelPlushFillingDetailModifyDto modifyDto) {
        Boolean saveFlg = serviceDetail.updateModelPlushFillingDetailOrAddImage(modifyDto);
        return saveFlg ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     *  上传充绒工艺图片
     *
     * @param param 参数
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/uploadPlushFillingImage")
    @Operation(summary = "上传充绒工艺图片")
    public RestResult<String> uploadPlushFillingImage(@RequestBody String param) {
        Boolean saveFlg = service.uploadPlushFillingImage(param);
        return saveFlg ? RestResult.success("上传成功") : RestResult.fail("上传失败");
    }


    /**
     * 导出充绒用量表
     */
    @PostMapping("/exportPlushFilling")
    @Operation(summary = "导出充绒用量表-新")
    public void exportPlushFilling(@RequestBody ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response) {
        // 数据转换
        ModelPlushFillingQueryDto queryDto = ModelPlushFillingMapper.INSTANCE.queryVo2Dto(fillingQueryVo);
        service.exportPlushFilling(queryDto, response);
    }


    /**
     *  编辑充绒量
     *
     * @param param 参数
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/editPlushFilling")
    @Operation(summary = "编辑充绒量")
    public RestResult<String> editPlushFilling(@RequestBody String param) {
        Boolean saveFlg = service.editPlushFilling(param);
        return saveFlg ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }


}
