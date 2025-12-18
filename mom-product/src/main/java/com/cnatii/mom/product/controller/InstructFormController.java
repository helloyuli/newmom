package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.InstructFormDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.product.biz.InstructFormBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelBomBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.mapper.InstructFormMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.InstructFormService;
import com.cnatii.mom.product.vo.input.InstructFormPutVo;
import com.cnatii.mom.product.vo.output.InstructFormGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.InstructFormQueryVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.PartCodeVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 工作指令单表 前端控制器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/instruct-form")
@Tag(name = "工作指令单表")
public class InstructFormController {

    private final InstructFormBiz biz;

    private final ModelBiz modelBiz;


    private final ModelBomBiz modelBomBiz;
    private final InstructFormService instructFormService;


    @Autowired(required = false)
    public InstructFormController(InstructFormBiz biz, ModelBiz modelBiz, ModelBomBiz modelBomBiz, InstructFormService instructFormService) {
        this.biz = biz;
        this.modelBiz = modelBiz;
        this.modelBomBiz = modelBomBiz;
        this.instructFormService = instructFormService;
    }


    /**
     * 启用禁用
     *
     * @param putInstructFormVo 启用禁用
     * @return 更新结果
     */
    @PutMapping("/updateStatus")
    @Operation(summary = "指令单列表启用禁用")
    public RestResult<String> updateStatus(@RequestBody @Valid InstructFormPutVo putInstructFormVo) {
        log.info("InstructFormController#updateStatus,请求参数信息为putInstructFormVo:{}", JsonUtils.toJsonString(putInstructFormVo));

        // 1、更新处理
        InstructFormDto instructFormDto = InstructFormMapper.INSTANCE.putVo2EntityDto(putInstructFormVo);


        Boolean updateFlg = instructFormService.updateStatusById(instructFormDto);

        return updateFlg ? RestResult.success("作废启用成功") : RestResult.fail("作废启用失败");
    }


    /**
     * 删除指令单
     *
     * @param id 删除指令单
     * @return 删除指令单
     */
    @DeleteMapping("/delete/{id}")
    @Operation(summary = "删除指令单")
    public RestResult<String> delete(@Parameter(description = "工作指令单主键") @PathVariable String id) {
        log.info("InstructFormController#delete,请求参数信息为id:{}", id);

        Boolean updateFlg = instructFormService.deleteById(id);

        return updateFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }


    /**
     * 根据条件分页查询工作指令单裁剪信息表列表
     *
     * @param instructFormQueryVo 根据条件分页查询工作指令单裁剪信息表列表
     * @return 根据条件分页查询工作指令单裁剪信息表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工作指令单裁剪信息表列表")
    public RestResult<List<InstructFormGetVo>> queryPage(@RequestBody @Valid InstructFormQueryVo instructFormQueryVo) {
        log.info("InstructFormController#queryPage,请求参数信息为instructFormQueryVo:{}", JsonUtils.toJsonString(instructFormQueryVo));

        //1、信息转换处理
        InstructFormQueryDto queryInstructFormCropInfoDto = InstructFormMapper.INSTANCE.queryVo2Dto(instructFormQueryVo);



        //3、查询处理
        PageInfo<InstructFormGetVo> pageInfo = instructFormService.queryInstructFormPage(queryInstructFormCropInfoDto);

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        if (ObjectUtil.isNotEmpty(pageInfo)) {
            return RestResult.success(pageInfo.getList(), page);
        } else {
            return RestResult.success(null, page);
        }

    }


    /**
     * 获取款式列表信息（不分页）
     *
     * @param modelQueryVo 获取款式列表信息vo
     * @return 获取款式列表信息
     */
    @PostMapping("/queryModeList")
    @Operation(summary = "选择款式列表")
    public RestResult<List<ModelGetVo>> queryModeList(@RequestBody @Valid ModelQueryVo modelQueryVo) {
        log.info("InstructFormController#queryModeList,请求参数信息为modelQueryVo:{}", JsonUtils.toJsonString(modelQueryVo));

        ModelQueryDto modelQueryDto = ModelMapper.INSTANCE.queryVo2Dto(modelQueryVo);

        List<Model> modelList = modelBiz.queryList(modelQueryDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (modelList != null) {
            getVoList = ModelMapper.INSTANCE.entityList2VoList(modelList);
        }

        return RestResult.success(getVoList);
    }


    @GetMapping("/queryModeOrderByModelId/{id}")
    @Operation(summary = "根据款式id查询款式信息包含订单数量")
    public RestResult<ModelGetVo> queryModeByModelId(@PathVariable String id) {
        log.info("InstructFormController#queryModeByModelId,请求参数信息为id:{}", id);

        ModelGetVo modelGetVo = instructFormService.queryById(id);

        return RestResult.success(modelGetVo);
    }


    @GetMapping("/queryModeByInstructFormId/{id}")
    @Operation(summary = "根据工作指令主键查询款式详情以及订单信息")
    public RestResult<ModelGetVo> queryModeByInstructFormId(@PathVariable String id) {
        log.info("InstructFormController#queryModeByInstructFormId,请求参数信息为id:{}", id);

        ModelGetVo modelGetVo = instructFormService.queryModeByInstructFormId(id);

        return RestResult.success(modelGetVo);
    }


    @PostMapping("/queryPartCode")
    @Operation(summary = "根据款式主键和物料编码获取部位代码")
    public RestResult<String> queryPartCodeByMaterialId(@RequestBody @Valid PartCodeVo partCodeVo) {
        log.info("InstructFormController#queryPartCodeByMaterialId,请求参数信息为partCodeVo:{}", JSONUtil.toJsonStr(partCodeVo));

        String partCode = instructFormService.queryPartCodeByMaterialId(partCodeVo);

        return RestResult.success(partCode);
    }


    /**
     * 查询工作指令单该款式下的订单数量
     *
     * @param id 查询工作指令单该款式下的订单数量
     * @return 查询工作指令单该款式下的订单数量
     */
    @PostMapping("/queryOrderModelByModelId/{id}")
    @Operation(summary = "查询工作指令单该款式下的订单数量")
    public RestResult<ModelGetVo> queryOrderModelByModelId(@PathVariable String id) {
        log.info("InstructFormController#queryOrderModelByModelId,请求参数信息为:", id);
        Long sumOrderNumber;
        Model model = modelBiz.queryById(id);
        if (model != null) {
            sumOrderNumber = instructFormService.queryOrderModelByModelId(id);
            //信息转换处理
            ModelGetVo modelGetVo = ModelMapper.INSTANCE.entity2Vo(model);
            modelGetVo.setOrderNum(sumOrderNumber.intValue());
            return RestResult.success(modelGetVo);
        } else {
            return RestResult.success();
        }
    }


    //todo  等发测试一段时间调好再删
//
//    /**
//     * 查询该款式信息包括订单信息
//     *
//     * @param id 获取查询该款式信息包括订单信息
//     * @return 根据款式id 查询该款式信息包括订单信息
//     */
//    @Log(businessType = BusinessType.QUERY, title = "根据款式主键，查询该款式信息包括订单信息")
//    @GetMapping("/queryModelByModelId/{id}")
//    @Operation(summary = "根据款式主键，查询该款式信息包括订单信息")
//    public RestResult<List<OrderInfoVo>> queryModelByModelId(@PathVariable String id) {
//        log.info("InstructFormController#queryModelByModelId,请求参数信息为}:", id);
//        List<OrderInfoVo> orderInfoVoList = instructFormService.queryOrderInfoByByModelId(id);
//        return RestResult.success(orderInfoVoList);
//    }

    /**
     * {
     * "instructFormId":"指令单id",
     * "modelId":"款式id"
     * }
     * 根据条件获取订单信息
     *
     * @param objectNode 请求条件
     * @return 返回列表数据
     */
    @Operation(summary = "根据条件获取订单信息 指令单id或者款式id")
    @PostMapping("/queryOrderInfoList")
    public RestResult<Object> queryOrderInfoList(@RequestBody ObjectNode objectNode) {
        log.info("InstructFormController#queryOrderInfoList,请求参数信息为{}:", JSON.toJSONString(objectNode));

        Object result = instructFormService.queryOrderInfoList(objectNode);
        return RestResult.success(result);
    }

    /**
     * 根据条件获取订单信息
     *
     * @param objectNode 请求条件
     * @return 返回列表数据
     */
    @Operation(summary = "保存当前指令单的订单数据")
    @PostMapping("/saveInstructFormOrderInfo")
    public RestResult<Object> saveInstructFormOrderInfo(@RequestBody ObjectNode objectNode) {
        log.info("InstructFormController#saveInstructFormOrderInfo,请求参数信息为{}:", JSON.toJSONString(objectNode));

        return RestResult.success(instructFormService.saveInstructFormOrderInfo(objectNode));
    }


    /**
     * 查询工作指令单表详情
     *
     * @param id 工作指令单表ID
     * @return 工作指令单表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工作指令单表ID查询工作指令单表详情")
    public RestResult<InstructFormGetVo> queryById(@PathVariable String id) {
        log.info("InstructFormController#queryById,请求参数信息为id:{}", id);

        InstructFormGetVo instructFormGetVo = instructFormService.querymainFabricInfo(id);

        return RestResult.success(instructFormGetVo);
    }


    @GetMapping("/queryExcipientsById/{id}")
    @Operation(summary = "根据工作指令单表ID查询辅料信息\"")
    public RestResult<List<List<Object>>> queryExcipientsById(@PathVariable String id) {
        log.info("InstructFormController#queryExcipientsById,请求参数信息为id:{}", id);

        //1、查询处理
        List<List<Object>> lists = instructFormService.queryViewExcipients(id);

        return RestResult.success(lists);
    }

    /**
     * 工作指令单动态表格接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link Object}>
     */
    @PostMapping("/queryDynamicInstructForm")
    @Operation(summary = "工作指令单动态表格接口")
    public RestResult<Object> queryDynamicInstructForm(@RequestBody InstructFormQueryVo queryVo) {
        log.info("InstructFormController#queryDynamicInstructForm,请求参数为modelQueryVo:{}", JSONUtil.toJsonStr(queryVo));
        InstructFormQueryDto queryDto = InstructFormMapper.INSTANCE.queryVo2Dto(queryVo);

        Object object = instructFormService.queryDynamicInstructForm(queryDto);
        if (object == null) {
            return RestResult.success(null);
        }
        return RestResult.success(object);
    }


    @RepeatSubmit
    @GetMapping("/createCropPlan/{id}")
    @Operation(summary = "生成裁剪计划单")
    public RestResult<String> createCropPlan(@PathVariable String id) {
        Boolean createFlag = instructFormService.createCropPlan(id);
        return createFlag ? RestResult.success("生成成功") : RestResult.fail("生成失败");
    }

    @RepeatSubmit
    @GetMapping("/revokeCropPlan/{id}")
    @Operation(summary = "撤销裁剪计划单")
    public RestResult<String> revokeCropPlan(@PathVariable String id) {
        Boolean revokeFlag = instructFormService.revokeCropPlan(id);
        return revokeFlag ? RestResult.success("撤销成功") : RestResult.fail("撤销失败");
    }

}
