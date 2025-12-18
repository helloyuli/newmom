package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.ModelPartNewService;
import com.cnatii.mom.product.service.ModelPartService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.ModelAnalysisGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.output.ModelGetNew;
import com.cnatii.mom.product.vo.output.ModelPartGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisQueryVo;
import com.cnatii.mom.product.vo.query.ModelPartQueryVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式基础信息-部位表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-part")
@Tag(name = "款式基础信息-裁片(部位)表")
public class ModelPartController {

    private final ModelPartBiz biz;
    private final ModelPartService modelPartService;
    private final ModelPartNewService modelPartNewService;

    @Autowired(required = false)
    public ModelPartController(ModelPartBiz biz, ModelPartService modelPartService, ModelPartNewService modelPartNewService) {
        this.biz = biz;
        this.modelPartService = modelPartService;
        this.modelPartNewService = modelPartNewService;
    }


    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    /**
     * 生成款式基础信息-部位表
     *
     * @param postModelPartVo 生成款式基础信息-部位表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式基础信息-裁片表")
    public RestResult<String> add(@RequestBody @Valid ModelPartPostVo postModelPartVo) {
        log.info("ModelPartController#add,请求参数信息为postModelPartVo:{}", JsonUtils.toJsonString(postModelPartVo));

        // 1、新增处理
        ModelPartAddDto addDto = ModelPartMapper.INSTANCE.postVo2Dto(postModelPartVo);


        Boolean addFlg = modelPartService.insertPartModel(addDto,Boolean.TRUE);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基础信息-部位表
     *
     * @param putModelPartVo 更新款式基础信息-部位表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式基础信息-裁片表")
    public RestResult<String> update(@RequestBody @Valid ModelPartPutVo putModelPartVo) {
        log.info("ModelPartController#update,请求参数信息为putModelPartVo:{}", JsonUtils.toJsonString(putModelPartVo));

        // 1、更新处理
        ModelPartModifyDto modifyDto = ModelPartMapper.INSTANCE.putVo2Dto(putModelPartVo);


        Boolean updateFlg = modelPartService.updatePartModel(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基础信息-部位表
     *
     * @param id 款式基础信息-部位表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息-裁片表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelPartController#delete,请求参数信息为id:{}", id);

        Boolean deleteFlg = modelPartService.delete(id,Boolean.TRUE);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    @PostMapping("/batchDelete")
    @Operation(summary = "批量删除-款式裁片")
    public RestResult<String> batchDelete(@RequestBody ModelPartBatchPostVo modelPartBatchPostVo) {
        log.info("ModelPartController#batchDelete,请求参数信息为modelPartBatchPostVo:{}", JSON.toJSONString(modelPartBatchPostVo));

        if (CollUtil.isEmpty(modelPartBatchPostVo.getIdList()) || modelPartBatchPostVo.getIdList().size() == 0){
            throw new ServiceException("请选择裁片信息");
        }
        Boolean deleteFlg = modelPartService.batchDelete(modelPartBatchPostVo.getIdList());

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基础信息-部位表列表
     *
     * @param queryModelPartVo 查询款式基础信息-部位表vo
     * @return 款式基础信息-部位表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息-裁片表列表")
    public RestResult<List<ModelPartGetVo>> queryPage(@RequestBody @Valid ModelPartQueryVo queryModelPartVo) {
        log.info("ModelPartController#queryPage,请求参数信息为queryModelPartVo:{}", JsonUtils.toJsonString(queryModelPartVo));

        //1、信息转换处理
        ModelPartQueryDto queryModelPartDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryModelPartVo);

        queryModelPartDto.setSortColumn("+createTime,+id");

        //2、校验租户

        //3、查询处理
        PageInfo<ModelPartViewDto> pageInfo = modelPartService.queryModelPartPage(queryModelPartDto);

        List<ModelPartGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelPartMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    @PostMapping("/queryList")
    @Operation(summary = "根据条件分页查询款式基础信息-裁片表列表")
    public RestResult<List<ModelPartGetVo>> queryList(@RequestBody @Valid ModelPartQueryVo queryModelPartVo) {

        //1、信息转换处理
        ModelPartQueryDto queryModelPartDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryModelPartVo);
        queryModelPartDto.setSortColumn("+createTime,+id");

        //2、校验租户

        //3、查询处理
        List<ModelPartViewDto> modelPartViewDtos = modelPartService.queryList(queryModelPartDto);

        return RestResult.success(ModelPartMapper.INSTANCE.viewDtoList2Vo(modelPartViewDtos));
    }



    /**
    * @describe 获取款式下布种下拉框数据
    * @author sxm
    * @date 2023/11/24 17:14
    **/
    @PostMapping("/queryPartCodeSelect/{modelId}")
    @Operation(summary = "获取款式下布种下拉框数据")
    public RestResult<List<String>> queryPartCodeSelect(@PathVariable String modelId) {
        //3、查询处理
        List<ModelPartViewDto> modelPartViewDtoList = modelPartService.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelPartViewDtoList)) {
            return RestResult.success(null);
        }
        List<String> partCodeList = modelPartViewDtoList.stream().map(ModelPartViewDto::getPartCode).filter(Objects::nonNull).distinct().collect(Collectors.toList());
        return RestResult.success(partCodeList);
    }


//    /**
//     * 查询款式基础信息-部位表列表（不分页）
//     *
//     * @param queryModelPartVo 查询款式基础信息-部位表vo
//     * @return 款式基础信息-部位表列表
//     */
//    @PostMapping("/queryList")
//    @Operation(summary = "根据条件查询款式基础信息-部位表列表")
//    public RestResult<List<ModelPartGetVo>> queryList(@RequestBody @Valid ModelPartQueryVo queryModelPartVo) {
//        log.info("ModelPartController#queryList,请求参数信息为queryModelPartVo:{}", JsonUtils.toJsonString(queryModelPartVo));
//
//        //1、信息转换处理
//        ModelPartQueryDto queryModelPartDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryModelPartVo);
//
//        //2、校验租户
//
//        //3、查询处理
//        List<ModelPart> viewDtoList = biz.queryList(queryModelPartDto);
//
//        if (CollUtil.isEmpty(viewDtoList)) {
//            return RestResult.success(null);
//        }
//        List<ModelPartGetVo> getVoList = ModelPartMapper.INSTANCE.entityList2VoList(viewDtoList);
//        return RestResult.success(getVoList);
//    }


    /**
     * 查询款式基础信息-部位表详情
     *
     * @param id 款式基础信息-部位表ID
     * @return 款式基础信息-部位表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息-裁片ID查询款式基础信息-裁片表详情")
    public RestResult<ModelPartGetVo> queryById(@PathVariable String id) {
        log.info("ModelPartController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelPart viewModelPartDto = biz.queryById(id);
        if (viewModelPartDto == null) {
            return RestResult.success(null);
        }

        ModelPartGetVo getModelPartVo = ModelPartMapper.INSTANCE.entity2Vo(viewModelPartDto);
        return RestResult.success(getModelPartVo);
    }



    /**
     * 款式裁片 excel批量导入
     * @param file 文件
     * @param modelId 款号
     */
    @PostMapping("/import")
    @Operation(summary = "通过excel导入款式裁片数据")
    public RestResult<String> importCsvOrExcel(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelPartService.importCsvOrExcel(file, modelId);
    }


    /**
     * 款式裁片 excel批量导入新
     * @param file 文件
     * @param modelId 款号
     */
    @PostMapping("/importTaNew")
    @Operation(summary = "通过excel导入款式裁片数据")
    public RestResult<String> importExcelTaNew(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelPartService.importExcelTaNew(file, modelId);
    }

    /**
     * 款式裁片 excel批量导入校验
     * @param file 文件
     * @param modelId 款号
     * @return
     */
    @PostMapping("/importVerify")
    @Operation(summary = "通过excel导入款式裁片数据校验")
    public RestResult<ObjectNode> importCsvOrExcelVerify(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelPartService.importCsvOrExcelVerify(file, modelId);
    }

    @PostMapping("/etImport")
    @Operation(summary = "ET-通过excel导入款式裁片数据")
    public RestResult<String> etImport(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId/*, @RequestParam("status") Boolean status*/) {

        return modelPartService.etImport(file, modelId/*, status*/);
    }



    /**
     * 根据条件导出裁片明细
     *
     * @param queryModelPartVo
     * @param response
     */
    @PostMapping("/exportPart")
    @Operation(summary = "裁片明细导出")
    public void exportPart(@RequestBody  ModelPartQueryVo queryModelPartVo, HttpServletResponse response) {

        //1、信息转换处理
        ModelPartQueryDto partQueryDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryModelPartVo);

        //导出日产量汇总
        modelPartService.exportPart(partQueryDto, response);
    }

    /**
     * 裁片明细复制
     * @param partPostVo
     * @return
     */
    @RepeatSubmit
    @PostMapping("/copyModelPart")
    @Operation(summary = "裁片明细复制")
    public RestResult<String> copyModelPart(@RequestBody @Valid CropModelPartPutVo partPostVo) {
        modelPartService.copyInformation(partPostVo);
        return RestResult.success("复制成功");
    }


    @PostMapping("/queryPartPage")
    @Operation(summary = "查询裁片款式列表")
    public RestResult<List<ModelGetNew>> queryPartPage(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //过滤开发的阶段
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        queryModelVo.setNotStageDictionaryDetailCodeList(dictCodeList);
        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
        //3、查询处理
        PageInfo<ModelGetNew> pageInfo = modelPartNewService.queryPartPage(queryModelDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    @PostMapping("/confirmPartStatus")
    @Operation(summary = "确认裁片状态")
    public RestResult<String> confirmPartStatus(@RequestBody ModelPutVo modelPutVo) {

        Boolean updateFlg = modelPartNewService.confirmPartStatus(modelPutVo);

        return RestResult.success(updateFlg ? "确认成功" : "确认失败");
    }



    @PostMapping("/taCreate")
    @Operation(summary = "(同安)新增款式基础信息-裁片表")
    public RestResult<String> taAdd(@RequestBody @Valid ModelPartPostVo postModelPartVo) {

        // 1、新增处理
        ModelPartAddDto addDto = ModelPartMapper.INSTANCE.postVo2Dto(postModelPartVo);

        Boolean addFlg = modelPartNewService.taInsertPartModel(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }

//    @PostMapping("/taBatchCreate")
//    @Operation(summary = "(同安)批量新增裁片表")
//    public RestResult<String> taBatchCreate(@RequestBody @Valid List<ModelPartPostVo> postVoList) {
//
//        Boolean addFlg = true;
//        for (ModelPartPostVo modelPartPostVo : postVoList) {
//            // 1、新增处理
//            ModelPartAddDto addDto = ModelPartMapper.INSTANCE.postVo2Dto(modelPartPostVo);
//            addFlg = modelPartNewService.taInsertPartModel(addDto);
//        }
//
//        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
//    }

    @PostMapping("/taUpdate")
    @Operation(summary = "(同安)更新款式基础信息-裁片表")
    public RestResult<String> taUpdate(@RequestBody @Valid ModelPartPutVo putModelPartVo) {
        // 1、更新处理
        ModelPartModifyDto modifyDto = ModelPartMapper.INSTANCE.putVo2Dto(putModelPartVo);

        Boolean updateFlg = modelPartService.updatePartModel(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @PostMapping("/taBatchUpdate")
    @Operation(summary = "(同安)批量保存裁片表")
    public RestResult<String> taBatchUpdateList(@RequestBody @Valid ModelPartPutVo putModelPartVo) {


        Boolean updateFlg = modelPartService.taBatchUpdateList(putModelPartVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PostMapping("/taUpdateListByModel")
    @Operation(summary = "(同安)批量修改裁片")
    public RestResult<String> taUpdateListByModel(@RequestBody @Valid ModelPartPutVo putModelPartVo) {


        Boolean updateFlg = modelPartService.taUpdateListByModel(putModelPartVo);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    @DeleteMapping("/taDelete/{id}")
    @Operation(summary = "(同安)删除款式基础信息-裁片表")
    public RestResult<String> taDelete(@PathVariable String id) {
        Boolean deleteFlg = modelPartNewService.taDelete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 已有款式复制查询裁片列表
     * @param queryVo
     * @return
     */
    @PostMapping("/queryPartArticlePage")
    @Operation(summary = "已有款式复制查询裁片列表")
    public RestResult<List<JSONObject>> queryPartArticlePage(@RequestBody @Valid ModelPartQueryVo queryVo) {
        //1、信息转换处理
        ModelPartQueryDto modelPartQueryDto = ModelPartMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<JSONObject> pageInfo = modelPartNewService.queryPartArticlePage(modelPartQueryDto);
        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(pageInfo.getList(), page);
    }


    /**
     * 裁片复制其他货号裁片数据
     * @param copyVo
     * @return
     */
    @PostMapping("/copyArticleNoPart")
    @Operation(summary = "裁片复制其他货号裁片数据")
    @RepeatSubmit
    public RestResult<String> copyArticleNoPart(@RequestBody ModelPartPutVo copyVo) {

        modelPartNewService.copyArticleNoPart(copyVo);

        return RestResult.success("拷贝成功");
    }

}
