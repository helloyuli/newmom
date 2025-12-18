package com.cnatii.mom.product.controller;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanSumViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.mapper.CropPlanMapper;
import com.cnatii.mom.product.service.CropPlanService;
import com.cnatii.mom.product.vo.input.CropPlanPostVo;
import com.cnatii.mom.product.vo.input.CropPlanPutVo;
import com.cnatii.mom.product.vo.input.CropPlanRestockPostVo;
import com.cnatii.mom.product.vo.output.CropPlanGetVo;
import com.cnatii.mom.product.vo.query.CropPlanQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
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
 * 裁剪计划主表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/cropPlan")
@Tag(name = "裁剪计划主表")
public class CropPlanController {


    private final CropPlanService service;

    @Autowired
    public CropPlanController(CropPlanService service) {
        this.service = service;
    }




    /**
     * 更新裁剪计划主表
     *
     * @param putCropPlanVo 更新裁剪计划主表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新裁剪计划主表")
    public RestResult<String> update(@RequestBody @Valid CropPlanPutVo putCropPlanVo) {
        log.info("CropPlanController#update,请求参数信息为putCropPlanVo:{}", JsonUtils.toJsonString(putCropPlanVo));

        // 1、更新处理
        ProductCropPlanModifyDto modifyDto = CropPlanMapper.INSTANCE.putVo2Dto(putCropPlanVo);


        Boolean updateFlg = service.saveCropPlan(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 删除裁剪计划主表
     *
     * @param id 裁剪计划主表Id
     * @return 删除结果
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除裁剪计划主表")
    public RestResult<String> delete(@PathVariable String id) {
        log.info("CropPlanController#delete,请求参数信息为id:{}", id);


        Boolean deleteFlg = service.deleteCropPlan(id);

        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 分页查询裁剪计划主表列表
     *
     * @param queryCropPlanVo 查询裁剪计划主表vo
     * @return 裁剪计划主表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询裁剪计划主表列表")
    public RestResult<List<CropPlanGetVo>> queryPage(@RequestBody @Valid CropPlanQueryVo queryCropPlanVo) {
        log.info("CropPlanController#queryPage,请求参数信息为queryCropPlanVo:{}", JsonUtils.toJsonString(queryCropPlanVo));

        //1、信息转换处理
        ProductCropPlanQueryDto queryCropPlanDto = CropPlanMapper.INSTANCE.queryVo2Dto(queryCropPlanVo);

        //2、校验租户

        //3、查询处理
        PageInfo<ProductCropPlanViewDto> pageInfo = service.queryCropPlanPage(queryCropPlanDto);

        List<CropPlanGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = CropPlanMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询裁剪计划主表列表（不分页）
     *
     * @param queryCropPlanVo 查询裁剪计划主表vo
     * @return 裁剪计划主表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询裁剪计划主表列表")
    public RestResult<List<CropPlanGetVo>> queryList(@RequestBody @Valid CropPlanQueryVo queryCropPlanVo) {
        log.info("CropPlanController#queryList,请求参数信息为queryCropPlanVo:{}", JsonUtils.toJsonString(queryCropPlanVo));

        //1、信息转换处理
        ProductCropPlanQueryDto queryCropPlanDto = CropPlanMapper.INSTANCE.queryVo2Dto(queryCropPlanVo);

        //2、校验租户

        //3、查询处理
        List<ProductCropPlanViewDto> viewDtoList = service.queryCropPlanList(queryCropPlanDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<CropPlanGetVo> getVoList = CropPlanMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询裁剪计划主表详情
     *
     * @param id 裁剪计划主表ID
     * @return 裁剪计划主表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据裁剪计划主表ID查询裁剪计划主表详情")
    public RestResult<CropPlanGetVo> queryById(@PathVariable String id) {
        log.info("CropPlanController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ProductCropPlanViewDto viewDto = service.queryById(id);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        CropPlanGetVo getCropPlanVo = CropPlanMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getCropPlanVo);
    }


    /**
     * 查询裁剪计划主表详情
     *
     * @param queryCropPlanVo
     * @return 裁剪计划主表信息
     */
    @PostMapping("/queryCropMaterial")
    @Operation(summary = "按照条件查询裁剪计划物料数据")
    public RestResult<List<ProductCropPlanSumViewDto>> queryCropMaterial(@RequestBody @Valid CropPlanQueryVo queryCropPlanVo) {
        log.info("CropPlanController#queryCropMaterial,请求参数信息为queryCropPlanVo:{}", queryCropPlanVo);

        ProductCropPlanQueryDto queryCropPlanDto = CropPlanMapper.INSTANCE.queryVo2Dto(queryCropPlanVo);

        //1、查询处理

        List<ProductCropPlanSumViewDto> sumList = service.queryCropMaterial(queryCropPlanDto);

        return RestResult.success(sumList);
    }

    /**
     * 更新通用损耗
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/updateCommonLoss")
    @Operation(summary = "更新通用损耗")
    public RestResult<String> updateCommonLoss(@RequestBody CropPlanPutVo putVo){
        log.info("CropPlanController#updateCommonLoss,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));

        ProductCropPlanModifyDto modifyDto = CropPlanMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateFlag = service.updateCommonLoss(modifyDto);
        return updateFlag?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }


    /**
     * 创建裁剪任务单
     *
     * @param id id 裁剪计划id
     * @return {@link RestResult}<{@link ?}>
     */
    @GetMapping("/createCropInstructForm/{id}")
    @Operation(summary = "生成裁剪任务单")
    public RestResult<String> createCropInstructForm(@PathVariable String id) {
        log.info("CropPlanController#createCropInstructForm,请求参数信息为id:{}", id);
        Boolean createFlag = service.createCropInstructForm(id);
        return createFlag ? RestResult.success("生成成功") : RestResult.fail("生成失败");
    }

    @GetMapping("/createCropInstructFormCheck/{id}")
    @Operation(summary = "校验-生成裁剪任务单")
    public RestResult<JSONObject> createCropInstructFormCheck(@PathVariable String id) {
        log.info("CropPlanController#createCropInstructFormCheck,请求参数信息为id:{}", id);
        return RestResult.success(service.createCropInstructFormCheck(id));
    }


    /**
     * 撤销裁剪任务单
     *
     * @param id id
     * @return {@link RestResult}<{@link ?}>
     */
    @GetMapping("/revokeCropInstructForm/{id}")
    @Operation(summary = "撤销裁剪任务单")
    public RestResult<String> revokeCropInstructForm(@PathVariable String id) {
        log.info("CropPlanController#revokeCropInstructForm,请求参数信息为id:{}", id);
        Boolean revokeFlag = service.revokeCropInstructForm(id);
        return revokeFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销失败");
    }


    /**
     * 撤销裁剪任务单
     *
     * @param id id
     * @return {@link RestResult}<{@link ?}>
     */
    @GetMapping("/revokeRestockInstructForm/{id}")
    @Operation(summary = "撤销补裁裁剪任务单")
    public RestResult<String> revokeRestockInstructForm(@PathVariable String id) {
        log.info("CropPlanController#revokeCropInstructForm,请求参数信息为id:{}", id);
        Boolean revokeFlag = service.revokeRestockInstructForm(id);
        return revokeFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销失败");
    }

    /**
     * 保存裁剪计划
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/saveCropInfo")
    @Operation(summary = "保存裁剪计划")
    public RestResult<String> saveCropInfo(@RequestBody CropPlanPutVo putVo) {
        log.info("CropPlanController#saveCropInfo,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));
        ProductCropPlanModifyDto modifyDto = CropPlanMapper.INSTANCE.putVo2Dto(putVo);
        Boolean saveFlag = service.saveCropPlan(modifyDto);
        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    @PostMapping("/testCreateCropPlan")
    public RestResult<String> testCreateCropPlan(@RequestBody CropPlanQueryVo postVo){

        Boolean emptyCropPlan = service.createEmptyCropPlan(ProductCropPlanAddDto.builder().modelId(postVo.getModelId()).instructFormId(postVo.getInstructFormId()).build());
        return emptyCropPlan?RestResult.success(""):RestResult.fail("");
    }
    @PostMapping("/updateReplaceMarker")
    @Operation(summary = "唛架更新一键更新裁剪计划唛架")
    public RestResult<String> updateReplaceMarker(@RequestBody CropPlanPutVo putVo){
        log.info("CropPlanController#updateMarker,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));

        Boolean updateFlag = service.updateReplaceMarker(putVo.getId());
        return updateFlag?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }
    @PostMapping("/updateUsage")
    @Operation(summary = "一键更新裁剪计划用量")
    public RestResult<String> updateUsage(@RequestBody CropPlanPutVo putVo){
        log.info("CropPlanController#updateUsage,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));

        Boolean updateFlag = service.updateUsage(putVo.getId());
        return updateFlag?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }


    @PostMapping("/batchUpdateCropPlanMakeCode")
    @Operation(summary = "批量更新需要设置通码的款号数据")
    public RestResult<String> batchUpdateCropPlanMakeCode(@RequestBody CropPlanPutVo putVo){
        List<String> modelCodeList = putVo.getModelCodeList();
        Boolean updateFlag = service.batchUpdateCropPlanMakeCode(modelCodeList);
        return updateFlag?RestResult.success("更新成功"):RestResult.fail("更新失败");
    }


    /**
     *  新增补裁裁剪计划
     *
     * @param postVo 补裁裁剪计划
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/addRestockCropPlan")
    @Operation(summary = "新增补裁裁剪计划")
    @RepeatSubmit
    public RestResult<String> addRestockCropPlan(@RequestBody CropPlanRestockPostVo postVo){
        log.info("CropPlanController#addRestockCropPlan,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        Boolean addFlag = service.addRestockCropPlan(postVo);

        return addFlag ? RestResult.success("新增成功"):RestResult.fail("新增失败");

    }


    /**
     *  编辑补裁裁剪计划
     *
     * @param postVo 补裁裁剪计划
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/updateRestockCropPlan")
    @Operation(summary = "编辑补裁裁剪计划")
    @RepeatSubmit
    public RestResult<String> updateRestockCropPlan(@RequestBody CropPlanRestockPostVo postVo){
        log.info("CropPlanController#addRestockCropPlan,请求参数信息为postVo:{}", JSONUtil.toJsonStr(postVo));

        Boolean addFlag = service.updateRestockCropPlan(postVo);

        return addFlag ? RestResult.success("新增成功"):RestResult.fail("新增失败");

    }


    /**
     * 推送补裁裁剪任务单
     *
     * @param putVo vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/pushRestockInstructForm")
    @Operation(summary = "推送补裁裁剪任务单")
    @RepeatSubmit
    public RestResult<String> pushRestockInstructForm(@RequestBody CropPlanPutVo putVo){
        log.info("CropPlanController#pushRestockInstructForm,请求参数信息为postVo:{}", JSONUtil.toJsonStr(putVo));
        // 1.信息转换
        ProductCropPlanModifyDto modifyDto = CropPlanMapper.INSTANCE.putVo2Dto(putVo);

        Boolean pushFlag = service.pushRestockInstructForm(modifyDto.getId());

        return pushFlag ? RestResult.success("推送成功"):RestResult.fail("推送失败");
    }

}
