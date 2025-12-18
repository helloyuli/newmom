package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.mapper.ModelBomMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelBomService;
import com.cnatii.mom.product.vo.input.ModelBomPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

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
@RequestMapping("/model-bom")
@Tag(name = "款式基础信息-BOM表")
public class ModelBomController {

    private final ModelBomService modelBomService;

    @Autowired(required = false)
    public ModelBomController(ModelBomService modelBomService) {
        this.modelBomService = modelBomService;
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
        log.info("ModelBomController#add,请求参数信息为postModelBomVo:{}", JsonUtils.toJsonString(postModelBomVo));

        // 1、新增处理
        ModelBomAddDto addDto = ModelBomMapper.INSTANCE.postVo2Dto(postModelBomVo);

        Boolean addFlg = modelBomService.insertModelBom(addDto);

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
        log.info("ModelBomController#update,请求参数信息为putModelBomVo:{}", JsonUtils.toJsonString(putModelBomVo));

        // 1、更新处理
        ModelBomModifyDto modifyDto = ModelBomMapper.INSTANCE.putVo2Dto(putModelBomVo);

        Boolean updateFlg = modelBomService.updateModelBom(modifyDto);


        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除款式基础信息-BOM表
     *
     * @param id 款式基础信息-BOM表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除款式基础信息-BOM表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("ModelBomController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = modelBomService.delete(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询款式基础信息-BOM表列表
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return 款式基础信息-BOM表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式基础信息-BOM表列表")
    public RestResult<List<ModelBomGetVo>> queryPage(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        log.info("ModelBomController#queryPage,请求参数信息为queryModelBomVo:{}", JsonUtils.toJsonString(queryModelBomVo));

        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        if (queryModelBomVo.getStyleId() != null) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }
        if (StrUtil.isNotBlank(queryModelBomVo.getColourArticleNo())) {
            queryModelBomDto.setArticleNo(queryModelBomVo.getColourArticleNo());
        }
        //2、校验租户

        //3、查询处理
        PageInfo<ModelBomViewDto> pageInfo = modelBomService.queryModelBomPage(queryModelBomDto);

        List<ModelBomGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelBomMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式bom-布种
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return 款式BOM - 布种表列表
     */
    @PostMapping("/queryBomPartCodeList")
    @Operation(summary = "查询款式bom-布种")
    public RestResult<List<ModelBomGetVo>> queryBomPartCodeList(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        log.info("ModelBomController#queryBomPartCodeList,请求参数信息为queryModelBomVo:{}", JsonUtils.toJsonString(queryModelBomVo));

        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        if (queryModelBomVo.getStyleId() != null) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }

        List<ModelBomViewDto> modelBomPartCodeList = modelBomService.queryBomPartCodeList(queryModelBomDto);

        if (CollUtil.isEmpty(modelBomPartCodeList)) {
            return RestResult.success(null);
        }

        return RestResult.success(ModelBomMapper.INSTANCE.viewDtoList2Vo(modelBomPartCodeList));
    }


    /**
     * 查询款式基础信息-BOM表列表（不分页）
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return 款式基础信息-BOM表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式基础信息-BOM表列表")
    public RestResult<List<ModelBomGetVo>> queryList(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        log.info("ModelBomController#queryList,请求参数信息为queryModelBomVo:{}", JsonUtils.toJsonString(queryModelBomVo));

        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        if (queryModelBomVo.getStyleId() != null) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }
        if (StrUtil.isNotBlank(queryModelBomVo.getColourArticleNo())) {
            queryModelBomDto.setArticleNo(queryModelBomVo.getColourArticleNo());
        }
        //2、校验租户

        //3、查询处理
//        List<ModelBom> viewDtoList = biz.queryList(queryModelBomDto);

        List<ModelBomViewDto> modelBomViewDtoList = modelBomService.queryList(queryModelBomDto);

        if (CollUtil.isEmpty(modelBomViewDtoList)) {
            return RestResult.success(null);
        }

        List<ModelBomGetVo> getVoList = ModelBomMapper.INSTANCE.viewDtoList2Vo(modelBomViewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询款式基础信息-BOM表详情
     *
     * @param id 款式基础信息-BOM表ID
     * @return 款式基础信息-BOM表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式基础信息-BOM表ID查询款式基础信息-BOM表详情")
    public RestResult<ModelBomGetVo> queryById(@PathVariable String id) {
        log.info("ModelBomController#queryById,请求参数信息为id:{}", id);

        ModelBomViewDto modelBomViewDto = modelBomService.queryById(id);
        if (modelBomViewDto == null) {
            return RestResult.success(null);
        }


        ModelBomGetVo getModelBomVo = ModelBomMapper.INSTANCE.viewDto2Vo(modelBomViewDto);
        return RestResult.success(getModelBomVo);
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

        return modelBomService.importExcel(file, modelId, false, PdmModelBomImportType.CHANG_TING_ANTA);
    }

    @PostMapping("/taImportExcel")
    @Operation(summary = "款式BOM批量导入数据(同安)")
    public RestResult<String> taImportExcel(@RequestParam("file") MultipartFile file, @RequestParam("modelId") String modelId) {

        return modelBomService.importExcel(file, modelId, false, PdmModelBomImportType.TONG_AN_ANTA);
    }

    /**
     * todo  后续可能废弃
     */
    @GetMapping("/queryBomTitleByModelId/{modelId}")
    @Operation(summary = "根据款式id查询BOM列表title", description = "modelId例子:984e401ad0614e769c42d49b18315c21")
    public RestResult<Object> queryBomTitleByModelId(@PathVariable String modelId) {

        Object modelBomTitleDto = modelBomService.queryBomTitleByModelId(modelId, false);
        return RestResult.success(modelBomTitleDto);
    }


    /**
     * todo  后续可能废弃
     */
    @PostMapping("/queryVariableBomPage")
    @Operation(summary = "根据条件查可表询BOM列表")
    public RestResult<List<ObjectNode>> queryVariableBomPage(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {


        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        queryModelBomDto.setSortColumn("+createTime");
        if (StrUtil.isNotBlank(queryModelBomVo.getStyleId())) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }


        //查询处理
        PageInfo<ObjectNode> pageInfo = modelBomService.queryVariableBomPage(queryModelBomDto);
        if (pageInfo == null) {
            return RestResult.success(null);
        }
        List<ObjectNode> list = pageInfo.getList();

        Page page = PageMapper.INSTANCE.mapping(pageInfo);

        return RestResult.success(list, page);
    }


    /**
     * 新-根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换) ---->  替换queryVariableBomPage接口
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return 款式基础信息-BOM表列表
     */
    @PostMapping("/queryModelColourGroupList")
    @Operation(summary = "新-根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换)")
    public RestResult<List<ModelBomGetVo>> queryModelColourGroupList(@RequestBody @Valid ModelBomQueryVo queryModelBomVo) {
        log.info("ModelBomController#queryModelColourGroupList,请求参数信息为queryModelBomVo:{}", JsonUtils.toJsonString(queryModelBomVo));

        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        queryModelBomDto.setSortColumn("+createTime");
        if (StrUtil.isNotBlank(queryModelBomVo.getStyleId())) {
            queryModelBomDto.setModelId(queryModelBomVo.getStyleId());
        }
        if (StrUtil.isNotBlank(queryModelBomVo.getArticleNo())) {
            queryModelBomDto.setColourArticleNo(queryModelBomVo.getArticleNo());
        }

        //3、查询处理
        List<ModelBomViewDto> modelBomViewDtoList = modelBomService.queryModelColourGroupList(queryModelBomDto);

        if (CollUtil.isEmpty(modelBomViewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelBomGetVo> modelBomGetVos = ModelBomMapper.INSTANCE.viewDtoList2Vo(modelBomViewDtoList);

        //处理提醒数据
        String remind = "";
        List<ModelBomGetVo> getVoArrayList = new ArrayList<>();
        remind = getRemind(queryModelBomVo, modelBomGetVos, remind, getVoArrayList);

        return RestResult.success(getVoArrayList, null, remind);
    }


    /**
     * 根据条件删除-款式BOM单条数据
     *
     * @param objectNode 条件
     */
    @PostMapping("/deleteOne")
    @Operation(summary = "删除款式基础信息-BOM表")
    public RestResult<String> deleteOne(@RequestBody ObjectNode objectNode) {
        log.info("ModelBomController#deleteOne,请求参数信息为objectNode:{}", JSON.toJSONString(objectNode));


        Boolean deleteFlg = modelBomService.deleteOne(objectNode);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    @PostMapping("/queryByPartCodeDict")
    @Operation(summary = "查询布种以及对应的物料信息")
    public RestResult<List<ObjectNode>> queryByPartCodeDict(@RequestBody ModelBomQueryVo queryModelBomVo) {

        return RestResult.success(modelBomService.queryByPartCodeDict(queryModelBomVo));
    }


    /**
     *  查询BOM-布种
     *
     * @param queryModelBomVo 查询款式基础信息-BOM表vo
     * @return {@link RestResult }<{@link List }<{@link ObjectNode }>>
     */
    @PostMapping("/optionsBomPartCode")
    @Operation(summary = "查询BOM-布种")
    public RestResult<List<ObjectNode>> optionsBomPartCode(@RequestBody ModelBomQueryVo queryModelBomVo) {
        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);
        queryModelBomDto.setSortColumn("-part_code");

        return RestResult.success(modelBomService.optionsBomPartCode(queryModelBomDto));
    }




    @PostMapping("/queryKittingStatusBomList")
    @Operation(summary = "查询齐套状态bom列表")
    public RestResult<List<ModelBomGetVo>> queryKittingStatusBomList(@RequestBody ModelBomQueryVo queryModelBomVo) {
        //1、信息转换处理
        ModelBomQueryDto queryModelBomDto = ModelBomMapper.INSTANCE.queryVo2Dto(queryModelBomVo);

        return RestResult.success(modelBomService.queryKittingStatusBomList(queryModelBomDto));
    }

    @PostMapping("/batchKittingStatus")
    @Operation(summary = "批量修改bom齐套状态")
    public RestResult<String> batchKittingStatus(@RequestBody ModelBomPutVo modelBomPutVo) {


        return modelBomService.batchKittingStatus(modelBomPutVo) ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 处理提醒数据
     *
     * @param queryModelBomVo
     * @param modelBomGetVos
     * @param remind
     * @param getVoArrayList
     * @return
     */
    private String getRemind(ModelBomQueryVo queryModelBomVo, List<ModelBomGetVo> modelBomGetVos, String remind, List<ModelBomGetVo> getVoArrayList) {

        List<ModelBomGetVo> bomViewDtoList = new ArrayList<>();
        if (StrUtil.isNotBlank(queryModelBomVo.getArticleNo())) {
            Map<String, List<ModelBomGetVo>> stringListMap = modelBomGetVos
                    .stream()
                    .filter(f -> StrUtil.isNotBlank(f.getPartCode()))
                    .sorted(Comparator.comparing(ModelBomGetVo::getPartCode))
                    .collect(Collectors.groupingBy(m -> m.getMaterialCode() + "-" + m.getMaterialName() + "-" + m.getCustomerName() + "-" + m.getItemColour() + "-" + m.getFabricFunctionality() + "-" + m.getFabricFinish() + "-" + m.getMaterialsDesc()));

            if (CollUtil.isNotEmpty(stringListMap)) {
                ArrayList<String> remindList = new ArrayList<>();

                AtomicInteger atomicInteger = new AtomicInteger(1);
                //多个布种为相同材料优先排序，并用其他颜色区分
                //遍历有布种的数据  ，合裁有优先排前面
                stringListMap.entrySet().stream()
                        .filter(entry -> entry.getValue() != null)
                        .sorted((o1, o2) -> o2.getValue().size() - o1.getValue().size())
                        .forEach(listEntry -> {

                            List<ModelBomGetVo> entryValue = listEntry.getValue();
                            bomViewDtoList.addAll(entryValue);

                            //多个布种且存在A布种加其他布种
                            List<String> partCodeList = entryValue.stream().map(ModelBomGetVo::getEscmPartCode).distinct().toList();
                            if (partCodeList.size() > 1) {
                                String partCodeJoin = String.join("", partCodeList);
                                remindList.add(partCodeJoin);

                                // 行-背景颜色 （合裁布种数大于1个以上更改）
                                int rowColorType = atomicInteger.getAndIncrement();
                                entryValue.forEach(f -> f.setRowColorType(rowColorType));
                            }
                        });

                if (CollUtil.isNotEmpty(remindList) && remindList.size() > 0) {
                    remind = String.join(",", remindList) + ",布种为相同材料，请合并裁剪";
                }

            }

            List<ModelBomGetVo> bomGetVos = modelBomGetVos.stream().filter(f -> StrUtil.isBlank(f.getPartCode())).toList();
            if (CollUtil.isNotEmpty(bomGetVos)) {
                bomViewDtoList.addAll(bomGetVos);
            }

            // 相同物料名称的排在一起并且根据布种字母正序排序，为null的放后面
            LinkedHashMap<String, List<ModelBomGetVo>> modelBomViewDtoListMap = bomViewDtoList.stream()
                    .sorted(Comparator.comparing(m -> StrUtil.isBlank(m.getPartCode()) ? null : m.getPartCode(), Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)))
                    .collect(Collectors.groupingBy(ModelBomGetVo::getMaterialName, LinkedHashMap::new, Collectors.toList()));

            // 排排序集合
            List<ModelBomGetVo> sortModelBomViewDtoList = new ArrayList<>();
            modelBomViewDtoListMap.keySet().forEach(key -> {
                List<ModelBomGetVo> modelBomViewDtos = modelBomViewDtoListMap.get(key);
                if (modelBomViewDtoListMap.get(key).size() > 1) {
                    //存在相同名称的放前面
                    getVoArrayList.addAll(modelBomViewDtos);
                } else {
                    sortModelBomViewDtoList.addAll(modelBomViewDtos);
                }
            });

            // 剩下的排序再放进去
            if (CollUtil.isNotEmpty(sortModelBomViewDtoList)) {
                getVoArrayList.addAll(sortModelBomViewDtoList.stream().sorted(Comparator.comparing(m -> StrUtil.isBlank(m.getPartCode()) ? null : m.getPartCode(),
                        Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER))).toList());
            }

        }
        return remind;
    }

}
