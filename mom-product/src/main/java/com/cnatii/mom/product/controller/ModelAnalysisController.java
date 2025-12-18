package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.data.FunctionType;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.AnalysisStatus;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisBiz;
import com.cnatii.mom.product.biz.ModelAnalysisOperateAuditBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.service.ModelAnalysisService;
import com.cnatii.mom.product.vo.input.ModelAnalysisPostVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPushVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPutVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisQueryVo;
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
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式工序法分析表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelAnalysis")
@Tag(name = "款式工序法分析表")
public class ModelAnalysisController {

    @Resource
    private ModelAnalysisService service;

    @Resource
    private ModelAnalysisBiz biz;

    @Resource
    private ModelAnalysisProcessService processService;

    @Resource
    private ModelColourGroupBiz colourGroupBiz;

    @Resource
    private ModelBiz modelBiz;

    @Autowired
    private ModelAnalysisOperateAuditBiz modelAnalysisOperateAuditBiz;

    /**
     * 创建款式工序分析记录
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/createAnalysis")
    @Operation(summary = "创建款式工序分析记录")
    public RestResult<String> createAnalysis(@RequestBody @Valid ModelAnalysisPostVo postVo) {
        ModelAnalysisAddDto addDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        service.createAnalysis(addDto);
        return RestResult.success("操作成功");
    }

    /**
     * 同安创建款式工序分析记录
     *
     * @param postVo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taCreateAnalysis")
    @Operation(summary = "同安-创建款式工序分析记录")
    public RestResult<String> taCreateAnalysis(@RequestBody @Valid ModelAnalysisPostVo postVo) {
        ModelAnalysisAddDto addDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        service.taCreateAnalysis(addDto);
        return RestResult.success("操作成功");
    }


    /**
     * 分页查询款式工序法分析表列表
     *
     * @param queryModelAnalysisVo 查询款式工序法分析表vo
     * @return 款式工序法分析表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序法分析表列表")
    public RestResult<List<ModelAnalysisGetVo>> queryPage(@RequestBody @Valid ModelAnalysisQueryVo queryModelAnalysisVo) {
        log.info("ModelAnalysisController#queryPage,请求参数信息为queryModelAnalysisVo:{}", JsonUtils.toJsonString(queryModelAnalysisVo));

        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryModelAnalysisVo);

        //2、查询处理
        PageInfo<ModelAnalysisViewDto> pageInfo = service.queryPage(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }

    /**
     * 款式工序分析-已有款式复制列表接口
     *
     * @param queryVo 模型分析过程查询vo
     * @return {@link RestResult}<{@link List}<{@link ModelAnalysisProcessGetVo}>>
     */
    @PostMapping("/queryArticlePage")
    @Operation(summary = "款式工序分析-已有款式复制列表接口")
    public RestResult<List<ModelAnalysisGetVo>> queryArticlePage(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryArticlePage,请求参数信息为ModelAnalysisQueryVo:{}", JsonUtils.toJsonString(queryVo));
        // 前端由于组件原因无法去除货号参数(能够复制本货号工序)，故后台去除
        //queryVo.setArticleNo(null);
        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ModelAnalysisViewDto> pageInfo = service.queryArticleList(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }


    /**
     * 款式工序分析-已有款式复制查询列表接口（版本）
     *
     * @param queryVo 模型分析过程查询vo
     * @return {@link RestResult}<{@link List}<{@link ModelAnalysisProcessGetVo}>>
     */
    @PostMapping("/queryVersionArticlePage")
    @Operation(summary = "款式工序分析-已有款式复制列表接口-版本")
    public RestResult<List<ModelAnalysisGetVo>> queryVersionArticlePage(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryArticlePage,请求参数信息为ModelAnalysisQueryVo:{}", JsonUtils.toJsonString(queryVo));
        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ModelAnalysisViewDto> pageInfo = service.queryVersionArticlePage(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }


    /**
     * 工价创建分页查询接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelAnalysisGetVo }>>
     */
    @PostMapping("/queryPriceCreatePage")
    @Operation(summary = "工价创建分页查询接口")
    public RestResult<List<ModelAnalysisGetVo>> queryPriceCreatePage(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryPriceCreatePage,请求参数信息为ModelAnalysisQueryVo:{}", JsonUtils.toJsonString(queryVo));

        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ModelAnalysisViewDto> pageInfo = service.queryPriceCreatePage(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }


    /**
     * 同安-工价创建分页查询接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelAnalysisGetVo }>>
     */
    @PostMapping("/taQueryPriceCreatePage")
    @Operation(summary = "同安-工价创建分页查询接口")
    public RestResult<List<ModelAnalysisGetVo>> taQueryPriceCreatePage(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryPriceCreatePage,请求参数信息为ModelAnalysisQueryVo:{}", JsonUtils.toJsonString(queryVo));

        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ModelAnalysisViewDto> pageInfo = service.taQueryPriceCreatePage(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }

    /**
     * 工价创建分页查询接口
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelAnalysisGetVo }>>
     */
    @PostMapping("/queryCropPriceCreatePage")
    @Operation(summary = "配套工段工价创建分页查询接口")
    public RestResult<List<ModelAnalysisGetVo>> queryCropPriceCreatePage(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryCropPriceCreatePage,请求参数信息为ModelAnalysisQueryVo:{}", JsonUtils.toJsonString(queryVo));

        //1、信息转换处理
        ModelAnalysisQueryDto queryModelAnalysisDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<ModelAnalysisViewDto> pageInfo = service.queryCropPriceCreatePage(queryModelAnalysisDto);

        return getListRestResult(pageInfo);
    }


    /**
     * 获取列表休息结果
     *
     * @param pageInfo 页面信息
     * @return {@link RestResult}<{@link List}<{@link ModelAnalysisGetVo}>>
     */
    private RestResult<List<ModelAnalysisGetVo>> getListRestResult(PageInfo<ModelAnalysisViewDto> pageInfo) {
        List<ModelAnalysisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询款式工序法分析表详情
     *
     * @param id 款式工序法分析表ID
     * @return 款式工序法分析表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "查询款式工序分析信息(审核未完成，可编辑)")
    public RestResult<ModelAnalysisGetVo> queryById(@PathVariable String id) {
        //1、查询处理
        ModelAnalysisViewDto viewDto = service.queryById(id, FunctionType.EDIT.getCode());
        if (viewDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisGetVo getModelAnalysisVo = ModelAnalysisMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getModelAnalysisVo);
    }

    /**
     * 查询款式工序法分析表详情
     *
     * @param id 款式工序法分析表ID
     * @return 款式工序法分析表信息
     */
    @GetMapping("/queryByIdAndAuditFinish/{id}")
    @Operation(summary = "查询款式工序分析信息(审核完成，仅只读)")
    public RestResult<ModelAnalysisGetVo> queryByIdAndAuditFinish(@PathVariable String id) {
        //1、查询处理
        ModelAnalysisViewDto viewDto = service.queryById(id, FunctionType.VIEW.getCode());
        if (viewDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisGetVo getModelAnalysisVo = ModelAnalysisMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getModelAnalysisVo);
    }


    /**
     * 查询款式工序法分析表详情
     *
     * @param queryVo 查询dto
     * @return 款式工序法分析表信息
     */
    @PostMapping("/queryByCropModel")
    @Operation(summary = "查询款式工序分析信息")
    public RestResult<ModelAnalysisGetVo> queryByCropModel(@RequestBody @Valid ModelAnalysisQueryVo queryVo) {
        // 1、信息转换处理
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        // 2、查询处理
        ModelAnalysisViewDto viewDto = service.queryByCropModel(queryDto);
        if (viewDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisGetVo getModelAnalysisVo = ModelAnalysisMapper.INSTANCE.viewDto2Vo(viewDto);
        return RestResult.success(getModelAnalysisVo);
    }


    /**
     * 校验提交
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/checkSubmit")
    @Operation(summary = "款式工序分析校验提交")
    public RestResult<String> checkSubmit(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#submit,请求参数信息为id:{}", JSONUtil.toJsonStr(putVo));
        String returnMsg = service.checkSubmit(putVo.getId());
        return StrUtil.isBlank(returnMsg) ? RestResult.success("") : RestResult.fail(returnMsg);
    }


    /**
     * 款式工序分析审核(仅用于生成下一阶段的任务)
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/examine")
    @Operation(summary = "款式工序分析审核(仅用于生成下一阶段的任务)")
    @RepeatSubmit
    public RestResult<String> examine(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#partExamine,请求参数信息为id:{}", JSONUtil.toJsonStr(putVo));

        ModelAnalysisModifyDto modify = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);

        service.examine(modify);
        return RestResult.success("审核成功");
    }


    /**
     * 款式工序分析版本审核(仅用于生成下一阶段的任务)
     *
     * @param putVo 输入vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/reviewVersion")
    @Operation(summary = "款式工序分析版本审核(仅用于生成下一阶段的任务)")
    @RepeatSubmit
    public RestResult<String> reviewVersion(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#exmine,请求参数信息为id:{}", JSONUtil.toJsonStr(putVo));
        ModelAnalysisModifyDto modify = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);

        Boolean examineFlag = service.reviewVersion(modify);
        return examineFlag ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    /**
     * 款式工序分析审核(仅限于生成配套报工工价创建)
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/cropExamine")
    @Operation(summary = "款式工序分析审核(仅限于生成配套报工工价创建)")
    @RepeatSubmit
    public RestResult<String> cropExamine(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#cropExamine,请求参数信息为id:{}", JSONUtil.toJsonStr(putVo));

        ModelAnalysisModifyDto modify = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);

        Boolean examineFlag = service.cropExamine(modify);
        return examineFlag ? RestResult.success("审核成功") : RestResult.fail("审核失败");
    }

    /**
     * 工序分析导入预估工价
     */
    @PostMapping("/importEstimateWages")
    @Operation(summary = "导入预估工价")
    public RestResult<String> importKanbanData(@RequestParam("file") MultipartFile file) {
        return service.importEstimateWages(file) ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 款式工序提交工价
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/submitWage")
    @Operation(summary = "款式工序提交工价")
    @RepeatSubmit
    public RestResult<String> submitWage(@RequestBody ModelAnalysisPushVo putVo) {
        return service.submitWage(putVo) ? RestResult.success("提交成功") : RestResult.fail("提交失败");
    }


    /**
     * 款式工序分析导出工序
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/exportProcess")
    @Operation(summary = "工序分析导出")
    @RepeatSubmit
    public void exportProcess(@RequestBody @Valid ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        log.info("ModelAnalysisController#exportProcess,请求参数信息为putVo:{}", JSONUtil.toJsonStr(queryVo));
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportExcel(queryDto, response);
    }

    /**
     * 同安-款式工序分析导出工序
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/taExportProcess")
    @Operation(summary = "同安-工序分析导出")
    @RepeatSubmit
    public void taExportProcess(@RequestBody @Valid ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);
        service.taExportExcel(queryDto, response);
    }

    /**
     * 工序编排导出
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/exportProcessArrange")
    @Operation(summary = "工序编排导出")
    @RepeatSubmit
    public void exportProcessArrange(@RequestBody @Valid ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        log.info("ModelAnalysisController#exportProcessArrange,请求参数信息为putVo:{}", JSONUtil.toJsonStr(queryVo));
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);
        service.exportProcessArrange(queryDto, response);
    }

    /**
     * 工价创建导出
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/exportProcessWages")
    @Operation(summary = "工价创建导出")
    @RepeatSubmit
    public void exportProcessWages(@RequestBody @Valid ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        log.info("ModelAnalysisController#exportProcessArrange,请求参数信息为putVo:{}", JSONUtil.toJsonStr(queryVo));
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);
        processService.exportProcessWages(queryDto, response);
    }


    /**
     * 工价创建导出-同安
     *
     * @param queryVo  查询vo
     * @param response 回答
     */
    @PostMapping("/exportVersionProcessWages")
    @Operation(summary = "工价创建导出-同安")
    @RepeatSubmit
    public void taExportProcessWages(@RequestBody @Valid ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        log.info("ModelAnalysisController#exportProcessArrange,请求参数信息为putVo:{}", JSONUtil.toJsonStr(queryVo));
        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);
        processService.exportVersionProcessWages(queryDto, response);
    }


    /**
     * 修改款式中的宽放及订单系数
     *
     * @param putVo 输入vo
     */
    @PostMapping("/modifyModel")
    @Operation(summary = "修改款式中的宽放及订单系数")
    @RepeatSubmit
    public RestResult<String> modifyModel(@RequestBody @Valid ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#modifyModel,请求参数信息为putVo:{}", JSONUtil.toJsonStr(putVo));
        ModelAnalysisModifyDto modelAnalysisModifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        Boolean modifyFlag = service.modifyModel(modelAnalysisModifyDto);
        return modifyFlag ? RestResult.success("修改成功") : RestResult.fail("修改失败");
    }


    /**
     * 工序推送
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @RepeatSubmit
    @PostMapping("/pushProcess")
    @Operation(summary = "工序推送")
    public RestResult<String> pushProcess(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#pushProcess,请求参数信息为analysisId:{}", putVo.getId());
        Boolean pushFlag = service.pushProcess(putVo.getId());
        return pushFlag ? RestResult.success("推送成功") : RestResult.fail("推送失败");
    }


    /**
     * 配套工序推送
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @RepeatSubmit
    @PostMapping("/pushProcessCrop")
    @Operation(summary = "配套工序推送")
    public RestResult<String> pushProcessCrop(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#pushProcessCrop,请求参数信息为analysisId:{}", putVo.getId());
        Boolean pushFlag = service.pushProcessCrop(putVo);
        return pushFlag ? RestResult.success("推送成功") : RestResult.fail("推送失败");
    }


    /**
     * 清空工价
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/clearWages")
    @Operation(summary = "清空工价")
    @RepeatSubmit
    public RestResult<String> clearWages(@RequestBody ModelAnalysisPostVo postVo) {
        log.info("ModelAnalysisController#clearWages,请求参数信息为analysisId:{}", JSONUtil.toJsonStr(postVo));
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        Boolean clearFlag = service.clearWages(modelAnalysisAddDto);
        return clearFlag ? RestResult.success("清空成功") : RestResult.fail("清空失败");
    }

    /**
     * 拷贝工价
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/copyWages")
    @Operation(summary = "拷贝工价")
    @RepeatSubmit
    public RestResult<String> copyWages(@RequestBody ModelAnalysisPostVo postVo) {
        log.info("ModelAnalysisController#copyWages,请求参数信息为analysisId:{}", JSONUtil.toJsonStr(postVo));
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        Boolean copyFlag = service.copyWages(modelAnalysisAddDto);
        return copyFlag ? RestResult.success("拷贝成功") : RestResult.fail("拷贝失败");
    }


    /**
     * 拷贝工价-同安
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/taCopyWages")
    @Operation(summary = "拷贝工价-同安")
    @RepeatSubmit
    public RestResult<String> taCopyWages(@RequestBody ModelAnalysisPostVo postVo) {
        log.info("ModelAnalysisController#copyWages,请求参数信息为analysisId:{}", JSONUtil.toJsonStr(postVo));
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        Boolean copyFlag = service.taCopyWages(modelAnalysisAddDto);
        return copyFlag ? RestResult.success("拷贝成功") : RestResult.fail("拷贝失败");
    }


    /**
     * 退回工序分析
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/backProcessAnalysis")
    @Operation(summary = "退回工序分析")
    @RepeatSubmit
    public RestResult<String> backProcessAnalysis(@RequestBody ModelAnalysisPutVo putVo) {
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        service.backProcessAnalysis(modifyDto);
        return RestResult.success("退回成功");
    }


    /**
     * 退回版本工序
     *
     * @param putVo vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/backProcessVersion")
    @Operation(summary = "退回工序分析(版本)")
    @RepeatSubmit
    public RestResult<String> backProcessVersion(@RequestBody ModelAnalysisPutVo putVo) {
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        service.backProcessVersion(modifyDto);
        return RestResult.success("退回成功");
    }


    @PostMapping("/update")
    @Operation(summary = "工序分析编辑")
    public RestResult<Boolean> update(@RequestBody ModelAnalysisPutVo putVo) {
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        return RestResult.success(biz.update(modifyDto));
    }


    /**
     * 工价预览
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/08/14 09:20:09
     */
    @PostMapping("/pricePreview")
    @Operation(summary = "工价预览")
    public RestResult<JSONObject> pricePreview(@RequestBody ModelAnalysisPutVo putVo) {
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        return RestResult.success(service.pricePreview(modifyDto));
    }


    /**
     * 同安-同步订单系数
     *
     * @param putVo 修改
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("taSyncOrderLevel")
    @Operation(summary = "同安-同步订单系数")
    public RestResult<String> taSyncOrderLevel(@RequestBody @Valid ModelAnalysisPutVo putVo) {
        // 信息转换
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);

        Boolean updateFlg = service.taSyncOrderLevel(modifyDto);

        return updateFlg ? RestResult.success("同步成功") : RestResult.fail("同步成功");
    }

    /**
     *  冻结工序编排
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/freezeProcessArrange")
    @Operation(summary = "冻结工序编排")
    public RestResult<String> freezeProcessArrange(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#freezeProcessArrange,请求参数信息为analysisId:{}", JSONUtil.toJsonStr(putVo));
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);

        Boolean freezeFlag =  service.freezeProcessArrange(modifyDto);

        return freezeFlag ? RestResult.success("冻结成功") : RestResult.fail("冻结失败");
    }


    /**
     *  解冻工序编排
     *
     * @param putVo 把vo
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/unfreezeProcessArrange")
    @Operation(summary = "解冻工序编排")
    public RestResult<String> unfreezeProcessArrange(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisController#unfreezeProcessArrange,请求参数信息为analysisId:{}", JSONUtil.toJsonStr(putVo));
        ModelAnalysisModifyDto modifyDto = ModelAnalysisMapper.INSTANCE.putVo2Dto(putVo);
        Boolean unfreezeFlag =  service.unfreezeProcessArrange(modifyDto);

        return unfreezeFlag ? RestResult.success("解冻成功") : RestResult.fail("解冻失败");
    }


    @PostMapping("/fixNewTableData")
    @Operation(summary = "修复新增审核表历史数据")
    public RestResult<String> fixNewTableData() {
        //查询出所有工序编排审核完成的记录
        List<ModelAnalysis> modelAnalyses = biz.queryList(ModelAnalysisQueryDto.builder().stageList(CollUtil.toList(AnalysisStage.PROCESS_ANALYSIS.getCode(), AnalysisStage.PROCESS_ARRANGE.getCode())).build());
        //获取所有的modelId
        List<String> modelIdList = modelAnalyses.stream().map(ModelAnalysis::getModelId).distinct().toList();
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, Model> modelMap = null;
        if (CollUtil.isNotEmpty(models)) {
            modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        }
        //获取所有的modelId的颜色列表
        List<ModelColourGroup> colourGroupList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        Map<String, List<ModelColourGroup>> colorMap = null;
        if (CollUtil.isNotEmpty(colourGroupList)) {
            colorMap = colourGroupList.stream().collect(Collectors.groupingBy(ModelColourGroup::getModelId));
        }
        //获取所有的已有记录的审核列表
        List<ModelAnalysisOperateAudit> auditList = modelAnalysisOperateAuditBiz.queryList(ModelAnalysisOperateAuditQueryDto.builder().modelIdList(modelIdList).build());
        List<String> alreadyList = null;
        if (CollUtil.isNotEmpty(auditList)) {
            alreadyList = auditList.stream().map(i -> i.getModelId() + i.getStage()).distinct().toList();
        }
        //获取需要批量新增的数据
        List<ModelAnalysisOperateAuditAddDto> batchAddList = new ArrayList<>();
        for (ModelAnalysis modelAnalysis : modelAnalyses) {
            if (CollUtil.isNotEmpty(alreadyList) && alreadyList.contains(modelAnalysis.getModelId() + modelAnalysis.getStage())) {
                continue;
            }
            if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(modelAnalysis.getModelId())) {
                Model model = modelMap.get(modelAnalysis.getModelId());
                //获取款式颜色的记录
                if (CollUtil.isNotEmpty(colorMap) && colorMap.containsKey(modelAnalysis.getModelId())) {
                    //取颜色记录
                    List<ModelColourGroup> tmpColorList = colorMap.get(modelAnalysis.getModelId());
                    for (ModelColourGroup modelColourGroup : tmpColorList) {
                        ModelAnalysisOperateAuditAddDto tmpAdd = new ModelAnalysisOperateAuditAddDto();
                        tmpAdd.setModelId(modelAnalysis.getModelId());
                        tmpAdd.setModelCode(model.getModelCode());
                        tmpAdd.setAnalysisId(modelAnalysis.getId());
                        tmpAdd.setArticleNo(modelColourGroup.getColourArticleNo());
                        tmpAdd.setStage(modelAnalysis.getStage());
                        if (AnalysisStatus.APPROVED.getCode().equals(modelAnalysis.getStatus())) {
                            tmpAdd.setAuditStatus(BooleanEnum.YES.getIntCode());
                        } else {
                            tmpAdd.setAuditStatus(BooleanEnum.NO.getIntCode());
                        }
                        tmpAdd.setAuditTime(modelAnalysis.getUpdateTime());
                        tmpAdd.setAuditPerson(modelAnalysis.getUpdater());
                        tmpAdd.setAuditPersonName(modelAnalysis.getUpdateName());
                        batchAddList.add(tmpAdd);
                    }
                }
            }
        }
        if (CollUtil.isNotEmpty(batchAddList)) {
            modelAnalysisOperateAuditBiz.batchAdd(batchAddList);
        }
        return RestResult.success("修复成功");
    }
}
