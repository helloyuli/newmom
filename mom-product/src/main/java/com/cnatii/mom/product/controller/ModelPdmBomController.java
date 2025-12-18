package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.service.ModelBomPdmService;
import com.cnatii.mom.product.vo.input.ModelBomCopyPostVo;
import com.cnatii.mom.product.vo.input.ModelBomExportVo;
import com.cnatii.mom.product.vo.input.ModelBomPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomPdmGetVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupSampleGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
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
 * 款式基础信息-BOM表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/pdm/model-bom")
@Tag(name = "pdm-款式bon信息")
public class ModelPdmBomController {

    private final ModelBomPdmService modelBomPdmService;

    @Autowired(required = false)
    public ModelPdmBomController(ModelBomPdmService modelBomPdmService) {
        this.modelBomPdmService = modelBomPdmService;
    }


    /**
     * 根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换)
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return 款式基础信息-BOM表列表
     */
    @PostMapping("/queryModelColourGroupList")
    @Operation(summary = "根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换)")
    public RestResult<List<ModelBomPdmGetVo>> queryModelColourGroupList(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        return modelBomPdmService.queryModelColourGroupList(queryModelBomVo);
    }


    @PostMapping("/queryModelColourGroupPage")
    @Operation(summary = "查询款式BOM信息分页列表")
    public RestResult<List<ModelColourGroupSampleGetVo>> queryModelColourGroupPage(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        return modelBomPdmService.queryModelColourGroupPage(queryModelBomVo);
    }


    @PostMapping("/copyModelColourGroup")
    @Operation(summary = "为指定款式对应色域组复制款式BOM信息")
    public RestResult<String> copyModelColourGroup(@RequestBody @Valid ModelBomCopyPostVo copyPostVo) {
        return modelBomPdmService.copyModelColourGroup(copyPostVo);
    }

    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息-BOM表")
    public RestResult<String> delete(@PathVariable String id) {


        Boolean deleteFlg = modelBomPdmService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 生成款式基础信息-BOM表
     *
     * @param postModelBomVo 生成款式基础信息-BOM表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @RepeatSubmit(interval = 3000)
    @Operation(summary = "新增款式基础信息-BOM表")
    public RestResult<String> add(@RequestBody @Valid ModelBomPostVo postModelBomVo) {

        Boolean addFlg = modelBomPdmService.insertModelBom(postModelBomVo);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基础信息-BOM表
     *
     * @param putModelBomVo 更新款式基础信息-BOM表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式基础信息-BOM表")
    public RestResult<String> update(@RequestBody @Valid ModelBomPutVo putModelBomVo) {

        Boolean updateFlg = modelBomPdmService.updateModelBom(putModelBomVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");

    }

    @PutMapping("/batchUpdate")
    @Operation(summary = "更新款式基础信息-BOM表")
    public RestResult<String> batchUpdate(@RequestBody @Valid List<ModelBomPutVo> putVoList) {

        Boolean updateFlg = modelBomPdmService.batchUpdateModelBom(putVoList);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");

    }

    /**
     * 款式BOM通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "款式BOM批量导入数据")
    public RestResult<String> importExcel(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelBomPdmService.importExcel(file, modelId, PdmModelBomImportType.CHANG_TING_ANTA);
    }

    /**
     * 款式BOM通过excel批量导入(导入模板不一样)
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/taImportExcel")
    @Operation(summary = "款式BOM批量导入数据（同安）")
    public RestResult<String> taImportExcel(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelBomPdmService.importExcel(file, modelId, PdmModelBomImportType.TONG_AN_ANTA);
    }

    /**
     * 款式BOM列表-导出
     *
     * @param exportVo
     * @param response
     */
    @PostMapping({"/exportExcel"})
    @Operation(summary = "款式BOM列表-导出")
    public void exportExcel(@RequestBody @Valid ModelBomExportVo exportVo, HttpServletResponse response) {
        modelBomPdmService.exportExcel(exportVo.getModelId(), response);
    }

    @PostMapping("/allocationNumber")
    @Operation(summary = "分配库存")
    public RestResult<String> allocationNumber(@RequestBody ModelBomPutVo putModelBomVo) {

        Boolean updateFlg = modelBomPdmService.allocationNumber(putModelBomVo);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 将bom同步到sap
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/syncBomToSap")
    @Operation(summary = "同步bom到SAP")
    public RestResult<String> syncBomToSap(@RequestBody ModelBomQueryVo queryVo) {
        ModelBomQueryDto queryDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryVo);
        String resultStr = modelBomPdmService.syncBomToSap(queryDto);
        return RestResult.success(resultStr);
    }
}
