package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.other.ModelTemplateDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelPartBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.OtherMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelPdmService;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.vo.input.ModelPostVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ColorMeasure;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.RelationModelGetVo;
import com.cnatii.mom.product.vo.output.other.ModelTemplateVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式基础信息 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model")
@Tag(name = "款式基础信息")
public class ModelController {

    private final ModelBiz biz;
    private final ModelService service;
    private final ModelPartBiz modelPartBiz;

    private final ModelPdmService modelPdmService;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Autowired(required = false)
    public ModelController(ModelBiz biz, ModelService service, ModelPartBiz modelPartBiz, ModelPdmService modelPdmService) {
        this.biz = biz;
        this.service = service;
        this.modelPartBiz = modelPartBiz;
        this.modelPdmService = modelPdmService;
    }


    /**
     * 生成款式基础信息
     *
     * @param postModelVo 生成款式基础信息vo
     * @return 新增结果
     */
    @RepeatSubmit
    @PostMapping("/create")
    @Operation(summary = "新增款式基础信息")
    public RestResult<String> add(@RequestBody @Valid ModelPostVo postModelVo) {
        log.info("ModelController#add,请求参数信息为postModelVo:{}", JsonUtils.toJsonString(postModelVo));

        // 1、新增处理
        ModelAddDto addDto = ModelMapper.INSTANCE.postVo2Dto(postModelVo);
        addDto.setSourceType(Source.INSERT.getCode());

        Boolean addFlg = service.insertModel(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式基础信息
     *
     * @param putModelVo 更新款式基础信息vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/update")
    @Operation(summary = "更新款式基础信息")
    public RestResult<String> update(@RequestBody @Valid ModelPutVo putModelVo) {
        log.info("ModelController#update,请求参数信息为putModelVo:{}", JsonUtils.toJsonString(putModelVo));

        // 1、更新处理
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);

        Boolean updateFlg = service.updateModel(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新款式基础信息
     *
     * @param putModelVo 更新款式基础信息vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PutMapping("/batchUpdate")
    @Operation(summary = "打样任务批量更新款式基础信息")
    public RestResult<String> batchUpdate(@RequestBody @Valid ModelPutVo putModelVo) {
        // 1、更新处理
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);

        Boolean updateFlg = service.batchUpdate(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基础信息
     *
     * @param id 款式基础信息Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return 款式基础信息列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息列表")
    public RestResult<List<ModelGetVo>> queryPage(@RequestBody @Valid ModelQueryVo queryModelVo) {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        queryModelVo.setNotStageDictionaryDetailCodeList(dictCodeList);

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        //2、查询处理
        PageInfo<ModelViewDto> pageInfo = service.queryModelPage(queryModelDto);
        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询款式列表
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return 款式基础信息列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询款式列表")
    public RestResult<List<ModelGetVo>> queryList(@RequestBody @Valid ModelQueryVo queryModelVo) {
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
        queryModelDto.setNotStageDictionaryDetailCodeList(dictCodeList);
        //3、查询处理
        List<ModelViewDto> modelViewDtoList = service.queryModelSimpleList(queryModelDto);
        List<ModelGetVo> getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(modelViewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 下拉获取款号数据
     *
     * @param queryModelVo 下拉获取款号数据vo
     * @return 下拉获取款号数据
     */
    @PostMapping("/queryModelCodeListDistinct")
    @Operation(summary = "下拉获取款号数据")
    public RestResult<List<ModelGetVo>> queryModelCodeListDistinct(@RequestBody @Valid ModelQueryVo queryModelVo) {
        return RestResult.success(service.queryModelCodeListDistinct(queryModelVo));
    }


    /**
     * 这边返回的id 是色域的id，只是做一个给前端选择的  后续查询玩之后，前端选择对应的id也是  色域的id，保存也要做一下处理，根据色域id反查款式id
     */
    @PostMapping("/queryArticleNoPage")
    @Operation(summary = "queryArticleNoPage-款式信息分页查询货号列表")
    public RestResult<List<ModelGetVo>> queryArticleNoPage(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        if (StrUtil.isNotBlank(queryModelVo.getColourArticleNo())) {
            queryModelDto.setArticleNo(queryModelVo.getColourArticleNo());
        }

        //3、查询处理
        PageInfo<ModelViewDto> pageInfo = service.queryArticleNoPage(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式基础信息详情
     *
     * @param id 款式基础信息ID
     * @return 款式基础信息信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息ID查询款式基础信息详情")
    public RestResult<ModelGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        ModelViewDto modelViewDto = service.queryById(id);
        if (modelViewDto == null) {
            return RestResult.success(null);
        }

        ModelGetVo getModelVo = ModelMapper.INSTANCE.viewDto2Vo(modelViewDto);
        return RestResult.success(getModelVo);
    }

    /**
     * 查询款式模板(部件、工序)
     */
    @Operation(summary = "查询款式模板(部件、工序)")
    @GetMapping("/queryModelTemplate")
    public RestResult<ModelTemplateVo> queryModelTemplate(@RequestBody ModelQueryVo queryModelVo) {
        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        //2、查询处理
        ModelTemplateDto modelTemplateDto = service.queryModelTemplate(queryModelDto);
        if (modelTemplateDto == null) {
            return RestResult.success(null);
        }

        ModelTemplateVo modelTemplateVo = OtherMapper.INSTANCE.modelTemplateDto2Vo(modelTemplateDto);
        return RestResult.success(modelTemplateVo);

    }


    /**
     * 款式通过excel批量导入
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExcel")
    @Operation(summary = "通过excel导入用户数据")
    public RestResult<String> importExcel(@Valid MultipartFile file) {

        return service.importExcel(file);
    }

    /**
     * 同步款式信息
     *
     * @param queryDto 同步款式信息
     * @return 同步结果
     */
    @Operation(summary = "同步款式信息")
    @PostMapping("/sync")
    @RepeatSubmit
    public RestResult<String> sync(@RequestBody @Valid ModelSyncVo queryDto) {
        //校验筛选条件不能为空
        if (StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getStageDictionaryDetailCode())) {
            throw new CheckedException("季度、阶段先选择才能同步款式!");
        }
        return service.sync(queryDto, Boolean.TRUE);
    }

    /**
     * 同步款式信息
     *
     * @param param 同步款式信息
     * @return 同步结果
     */
    @Operation(summary = "同步款式信息")
    @PostMapping("/syncInfoByZZMes")
    @RepeatSubmit
    public RestResult<String> syncInfoByZZMes(@RequestBody @Valid ThirdZZMesQueryOrderParam param) {
        //校验筛选条件不能为空
        if (StrUtil.isNotBlank(param.getLikeModelCode())) {
            param.setModelCode(param.getLikeModelCode());
            param.setLikeModelCode(null);
        }
        if (StrUtil.isBlank(param.getModelCode()) && StrUtil.isBlank(param.getSeriesName())) {
            throw new CheckedException("系列或者款号不可同时为空!");
        }
        if (StrUtil.isBlank(param.getStageDictionaryDetailCode())) {
            throw new CheckedException("阶段不可为空!");
        }
        return RestResult.success(service.syncByZZMes(param));
    }


    /**
     * 同步款式尺码信息
     *
     * @param queryDto 同步款式尺码信息
     * @return 同步结果
     */
    @Operation(summary = "同步款式尺码信息")
    @PostMapping("/syncModelSize")
    @RepeatSubmit
    public RestResult<String> syncModelSize(@RequestBody @Valid ModelQueryDto queryDto) {
        service.syncModelSize(queryDto);
        return RestResult.success("同步成功");
    }

    /**
     * todo 三方接口未确定先这样做
     * 开发管理款式信息，大货阶段
     * @param queryDto
     * @return
     */
    @Operation(summary = "(同安)大货阶段获取审核状态")
    @PostMapping("/taCraftReviewSync")
    @RepeatSubmit
    public RestResult<String> taCraftReviewSync(@RequestBody @Valid ModelSyncVo queryDto) {
        //校验筛选条件不能为空
        //季度、品牌、阶段
        if (StrUtil.isBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getStageDictionaryDetailCode())
                || StrUtil.isBlank(queryDto.getBrandId())) {
            throw new CheckedException("季度|品牌|阶段必须选择才能同步款式!");
        }
        service.taCraftReviewSync(queryDto);

        return RestResult.success("同步成功");

    }



    /**
     * 查询所有款式远程调用
     */
    @Operation(summary = "查询所有款式")
    @PostMapping("/queryHttpAllModel")
    public RestResult<List<ModelViewDto>> queryHttpAllModelList(@RequestBody ModelQueryDto queryDto) {
        List<Model> list = biz.queryList(queryDto);
        return RestResult.success(ModelMapper.INSTANCE.entityList2ViewDtoList(list));
    }

    /**
     * 按id查询款式信息
     *
     * @param id id
     * @return {@link ModelViewDto}
     */
    @GetMapping(value = "/queryHttpById/{id}")
    public RestResult<ModelViewDto> queryHttpById(@PathVariable("id") String id) {
        return RestResult.success(service.queryById(id));
    }


    /**
     * 款式裁片 excel批量导入
     *
     * @param file 文件
     */
    @PostMapping("/import")
    @Operation(summary = "通过excel导入款式数据")
    public RestResult<String> importCsvOrExcel(@RequestParam("file") MultipartFile file) {

        return service.importCsvOrExcel(file);
    }

    @PostMapping("/checkPart")
    @Operation(summary = "校验款式裁片是否存在")
    public RestResult<String> checkPartByModelId(@RequestBody String param) {

        log.info("ModelPartController#checkPartByModelId,请求参数信息为param:{}", param);
        JSONObject parseObj = JSONUtil.parseObj(param);
        if (!parseObj.containsKey("id")) {
            throw new ServiceException("款式主键未传");
        }

        //校验
        JSONArray jsonArray = parseObj.getJSONArray("id");
        String modelId = jsonArray.get(0).toString();

        List<ModelPart> modelPartList = modelPartBiz.queryList(new ModelPartQueryDto().setModelId(modelId));
        if (CollUtil.isEmpty(modelPartList)) {
            throw new ServiceException("款式未维护裁片");
        }
        return RestResult.success("存在裁片");
    }


    @PostMapping("/queryModelCodePage")
    @Operation(summary = "根据条件分页查询款式基础信息列表")
    public RestResult<List<JSONObject>> queryModelCodePage(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        return service.queryModelCodePage(queryModelDto);
    }


    /**
     * 生成样衣任务
     *
     * @param putModelVo 更新款式基础信息vo
     * @return 更新结果
     */
    @RepeatSubmit
    @PostMapping("/addSampleClothingTask")
    @Operation(summary = "生成样衣任务")
    public RestResult<String> addSampleClothingTask(@RequestBody @Valid ModelPutVo putModelVo) {
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);
        Boolean updateFlg = modelPdmService.addSampleClothingTask(modifyDto);
        return updateFlg ? RestResult.success("操作成功") : RestResult.fail("操作成功");
    }


    /**
     *  外单关联大货款式查询
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return {@link RestResult }<{@link List }<{@link RelationModelGetVo }>>
     */
    @PostMapping("/queryRelationModelPage")
    @Operation(summary = "外单关联大货款式查询")
    public RestResult<List<RelationModelGetVo>> queryRelationModelPage(@RequestBody @Valid ModelQueryVo queryModelVo) {
        // 1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        // 2、查询
        return service.queryRelationModelPage(queryModelDto);
    }

    /**
     *  外单关联大货款式
     *
     * @param putModelVo 更新款式基础信息vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/relationModel")
    @Operation(summary = "外单关联大货款式")
    public RestResult<String> relationModel(@RequestBody @Valid ModelPutVo putModelVo) {
        // 1、信息转换处理
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);

        Boolean updateFlg = service.relationModel(modifyDto);

        return updateFlg ? RestResult.success("关联成功") : RestResult.fail("关联失败");
    }


    /**
     *  解除外单关联大货款式
     *
     * @param putModelVo 更新款式基础信息vo
     * @return {@link RestResult }<{@link String }>
     */
    @PutMapping("/unRelationModel")
    @Operation(summary = "解除外单关联大货款式")
    public RestResult<String> unRelationModel(@RequestBody @Valid ModelPutVo putModelVo) {
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);

        Boolean updateFlg = service.unRelationModel(modifyDto);

        return updateFlg ? RestResult.success("解除成功") : RestResult.fail("解除失败");
    }

    /**
     *  导入外单关联大货款式
     *
     * @param file  文件
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/importRelation")
    @Operation(summary = "导入外单关联大货款式")
    public RestResult<String> importRelation(@RequestParam("file") MultipartFile file) {
        Boolean updateFlg =  service.importRelation(file);
        return updateFlg ? RestResult.success("导入成功") : RestResult.fail("导入失败") ;
    }


    /**
     *  获取款式基础信息下拉框
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return {@link RestResult }<{@link List }<{@link ColorMeasure }>>
     */
    @PostMapping("/optionsModelCode")
    @Operation(summary = "获取款式基础信息下拉框")
    public RestResult<List<ColorMeasure>> optionsModelCode(@RequestBody @Valid ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        return service.optionsModelCode(queryModelDto);
    }


    /**
     *  根据款式查询套装标识
     *
     * @param queryModelVo 查询款式基础信息vo
     * @return {@link RestResult }<{@link ColorMeasure }>
     */
    @PostMapping("/querySuit")
    @Operation(summary = "根据款式查询套装标识")
    public RestResult<List<ColorMeasure>> querySuit(@RequestBody @Valid ModelQueryVo queryModelVo) {
        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);

        return service.querySuit(queryModelDto);
    }

    /**
     * 生成封样任务 (同安)
     *
     * @param putModelVo 生成封样 vo
     * @return 生成封样结果
     */
    @RepeatSubmit
    @PostMapping("/taAddSampleSealingTask")
    @Operation(summary = "生成封样任务(同安)")
    public RestResult<String> taAddSampleSealingTask(@RequestBody @Valid ModelPutVo putModelVo) {
        return modelPdmService.taAddSampleSealingTask(ModelMapper.INSTANCE.putVo2Dto(putModelVo)) ?
                RestResult.success("操作成功") : RestResult.fail("操作成功");
    }



    /**
     * 生成产前样任务 (同安)
     *
     * @param putModelVo 生成产前样任务 vo
     * @return 生成产前样任务结果
     */
    @RepeatSubmit
    @PostMapping("/taAddPreProductionSampleTask")
    @Operation(summary = "生成产前样任务(同安)")
    public RestResult<String> taAddPreProductionSampleTask(@RequestBody @Valid ModelPutVo putModelVo) {
        return modelPdmService.taAddPreProductionSampleTask(ModelMapper.INSTANCE.putVo2Dto(putModelVo)) ?
                RestResult.success("操作成功") : RestResult.fail("操作成功");
    }

    @PostMapping("/taBatchUpdateSuit")
    @Operation(summary = "同安-批量更新套装标识")
    public RestResult<String> taBatchUpdateSuit(@RequestBody @Valid ModelPutVo modelPutVo) {
        // 1. 信息转换
        ModelModifyDto modelModifyDto = ModelMapper.INSTANCE.putVo2Dto(modelPutVo);

        // 2。修改处理
        Boolean updateFlg = service.taBatchUpdateSuit(modelModifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

}
