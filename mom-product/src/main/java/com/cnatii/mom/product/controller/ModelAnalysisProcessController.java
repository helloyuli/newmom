package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.http.TotalVO;
import com.cnatii.mom.common.enums.product.DisableFlag;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisComponentViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessByArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWorkshopViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.ModelAnalysisProcessBiz;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisComponentMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisProcessService;
import com.cnatii.mom.product.service.ModelAnalysisProcessTaService;
import com.cnatii.mom.product.vo.input.*;
import com.cnatii.mom.product.vo.output.ModelAnalysisComponentGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessByArticleNoGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisWorkshopGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessMatchRatioVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessQueryVo;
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

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/modelAnalysisProcess")
@Tag(name = "款式工序分析工序表")
public class ModelAnalysisProcessController {

    private final ModelAnalysisProcessBiz biz;

    private final ModelAnalysisProcessService service;

    @Resource
    private ModelAnalysisProcessTaService taService;

    @Autowired(required = false)
    public ModelAnalysisProcessController(ModelAnalysisProcessBiz biz, ModelAnalysisProcessService service) {
        this.biz = biz;
        this.service = service;
    }


    /**
     * 生成款式工序法分析工序表
     *
     * @param postModelAnalysisProcessVo 生成款式工序法分析工序表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增款式工序分析工序表")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid ModelAnalysisProcessPostVo postModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#add,请求参数信息为postModelAnalysisProcessVo:{}", JsonUtils.toJsonString(postModelAnalysisProcessVo));

        // 1、新增处理
        ModelAnalysisProcessAddDto addDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postModelAnalysisProcessVo);

        Boolean addFlg = service.addProcess(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新款式工序法分析工序表
     *
     * @param putModelAnalysisProcessVo 更新款式工序法分析工序表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新款式工序分析工序表")
    @RepeatSubmit
    public RestResult<String> update(@RequestBody @Valid ModelAnalysisProcessPutVo putModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#update,请求参数信息为putModelAnalysisProcessVo:{}", JsonUtils.toJsonString(putModelAnalysisProcessVo));

        // 1、更新处理
        ModelAnalysisProcessModifyDto modifyDto = ModelAnalysisProcessMapper.INSTANCE.putVo2Dto(putModelAnalysisProcessVo);

        Boolean updateFlg = service.updateProcess(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 更新款式工序法分析工序表
     *
     * @param putModelAnalysisProcessVo 更新款式工序法分析工序表vo
     * @return 更新结果
     */
    @PutMapping("/taUpdate")
    @Operation(summary = "更新款式工序分析工序表")
    @RepeatSubmit
    public RestResult<String> taUpdate(@RequestBody @Valid ModelAnalysisProcessPutVo putModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#update,请求参数信息为putModelAnalysisProcessVo:{}", JsonUtils.toJsonString(putModelAnalysisProcessVo));

        // 1、更新处理
        ModelAnalysisProcessModifyDto modifyDto = ModelAnalysisProcessMapper.INSTANCE.putVo2Dto(putModelAnalysisProcessVo);

        Boolean updateFlg = service.taUpdate(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }



    /**
     * 更新款式工序法分析工序顺序号(支持顺延)
     *
     * @param putModelAnalysisProcessVo 更新款式工序法分析工序表vo
     * @return 更新结果
     */
    @PutMapping("/taUpdateSortNumber")
    @Operation(summary = "更新款式工序法分析工序顺序号(支持顺延)")
    @RepeatSubmit
    public RestResult<String> taUpdateSortNumber(@RequestBody @Valid ModelAnalysisProcessPutVo putModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#taUpdateSortNumber,请求参数信息为putModelAnalysisProcessVo:{}", JsonUtils.toJsonString(putModelAnalysisProcessVo));

        // 1、更新处理
        ModelAnalysisProcessModifyDto modifyDto = ModelAnalysisProcessMapper.INSTANCE.putVo2Dto(putModelAnalysisProcessVo);

        Boolean updateFlg = service.taUpdateSortNumber(modifyDto);

        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    @PutMapping("/updateCompute")
    @Operation(summary = "更新款式工序分析工序中的计算字段")
    @RepeatSubmit
    public RestResult<String> updateCompute(@RequestBody @Valid ModelAnalysisProcessPutVo putModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#update,请求参数信息为putModelAnalysisProcessVo:{}", JsonUtils.toJsonString(putModelAnalysisProcessVo));

        // 1、更新处理
        ModelAnalysisProcessModifyDto modifyDto = ModelAnalysisProcessMapper.INSTANCE.putVo2Dto(putModelAnalysisProcessVo);
        service.updateSingleProcess(modifyDto);
        return RestResult.success("更新成功");
    }


    /**
     * 批量更新工序
     *
     * @param putVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchUpdate")
    @Operation(summary = "批量更新工序")
    @RepeatSubmit
    public RestResult<String> batchUpdate(@RequestBody @Valid ModelAnalysisProcessBatchPutVo putVo) {
        List<ModelAnalysisProcess> processList = ModelAnalysisProcessMapper.INSTANCE.putVoList2EntityList(putVo.getPutVoList());
        service.batchUpdateProcess(putVo.getAnalysisId(), putVo.getArticleNo(), processList);
        return RestResult.success("更新成功");
    }


    /**
     * 删除款式工序法分析工序表
     *
     * @param putVo 款式工序法分析工序表Id
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "禁用款式工序分析工序")
    @RepeatSubmit
    public RestResult<String> delete(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisProcessController#delete,请求参数信息为id:{}", putVo.getId());

        Boolean deleteFlg = service.deleteById(putVo.getId());

        return deleteFlg ? RestResult.success("禁用成功") : RestResult.fail("禁用失败");
    }


    /**
     * 删除款式工序分析工序
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/remove")
    @Operation(summary = "删除款式工序分析工序")
    @RepeatSubmit
    public RestResult<String> remove(@RequestBody ModelAnalysisPutVo putVo) {
        service.removeById(putVo.getId());
        return RestResult.success("删除成功");
    }

    /**
     * 款式工序分析下工序批量删除
     *
     * @param postVo 后置vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/batchRemove")
    @Operation(summary = "款式工序分析下工序批量删除")
    @RepeatSubmit
    public RestResult<String> batchRemove(@RequestBody ModelPartBatchPostVo postVo) {
        service.batchRemove(postVo.getIdList());
        return RestResult.success("删除成功");
    }


    /**
     * 启用款式工序分析工序
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/able")
    @Operation(summary = "启用款式工序分析工序")
    @RepeatSubmit
    public RestResult<String> able(@RequestBody ModelAnalysisPutVo putVo) {
        log.info("ModelAnalysisProcessController#able,请求参数信息为id:{}", putVo.getId());
        boolean deleteFlag = biz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>()
                .set(ModelAnalysisProcess::getDisableFlag, DisableFlag.ABLE.getCode())
                .set(ModelAnalysisProcess::getUpdater, LoginHelper.getUserId())
                .set(ModelAnalysisProcess::getUpdateName, LoginHelper.getUsername())
                .set(ModelAnalysisProcess::getUpdateTime, LocalDateTime.now())
                .eq(ModelAnalysisProcess::getId, putVo.getId()));
        return deleteFlag ? RestResult.success("启用成功") : RestResult.fail("启用失败");
    }

    /**
     * @Description: 款式工序分析下工序批量禁用
     * @Author: sxm
     * @Date: 2024/4/8 15:43
     */
    @PostMapping("/batchDelete")
    @Operation(summary = "款式工序分析下工序批量禁用")
    @RepeatSubmit
    public RestResult<String> batchDelete(@RequestBody @Valid ModelPartBatchPostVo modelPartBatchPostVo) {
        log.info("ModelAnalysisProcessController#batchDelete,请求参数信息为idList:{}", modelPartBatchPostVo.getIdList());
        Boolean deleteFlg = service.batchDelete(modelPartBatchPostVo.getIdList());

        return deleteFlg ? RestResult.success("禁用成功") : RestResult.fail("禁用失败");
    }

    /**
     * 款式工序分析工序批量启用
     *
     * @param modelPartBatchPostVo 模型零件批处理后vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/batchAble")
    @Operation(summary = "款式工序分析工序批量启用")
    @RepeatSubmit
    public RestResult<String> batchAble(@RequestBody @Valid ModelPartBatchPostVo modelPartBatchPostVo) {
        log.info("ModelAnalysisProcessController#batchAble,请求参数信息为idList:{}", modelPartBatchPostVo.getIdList());
        boolean deleteFlag = biz.update(new LambdaUpdateWrapper<ModelAnalysisProcess>().set(ModelAnalysisProcess::getDisableFlag, DisableFlag
                .ABLE.getCode()).in(ModelAnalysisProcess::getId, modelPartBatchPostVo.getIdList()));
        return deleteFlag ? RestResult.success("启用成功") : RestResult.fail("启用失败");
    }


    /**
     * 分页查询款式工序法分析工序表列表
     *
     * @param queryModelAnalysisProcessVo 查询款式工序法分析工序表vo
     * @return 款式工序法分析工序表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询款式工序分析工序表列表")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryPage(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#queryPage,请求参数信息为queryModelAnalysisProcessVo:{}", JsonUtils.toJsonString(queryModelAnalysisProcessVo));

        //1、信息转换处理
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);

        //2、查询处理
        PageInfo<ModelAnalysisProcessViewDto> pageInfo = service.queryPage(queryModelAnalysisProcessDto);

        List<ModelAnalysisProcessGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询款式工序法分析工序表列表（不分页）
     *
     * @param queryModelAnalysisProcessVo 查询款式工序法分析工序表vo
     * @return 款式工序法分析工序表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询款式工序分析工序表列表")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryList(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#queryList,请求参数信息为queryModelAnalysisProcessVo:{}", JsonUtils.toJsonString(queryModelAnalysisProcessVo));

        //1、信息转换处理
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);
        //按照顺序号排序
        queryModelAnalysisProcessDto.setSortColumn("+sort_number");
        //2、查询处理
        List<ModelAnalysisProcessViewDto> viewDtoList = service.queryList(queryModelAnalysisProcessDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisProcessGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 根据款号数量匹配对应的订单系数
     *
     * @param matchRatioVo
     * @return
     */
    @PutMapping("/matchRatio")
    @Operation(summary = "根据款号数量匹配对应的订单系数")
    public RestResult<String> queryList(@RequestBody @Valid ModelAnalysisProcessMatchRatioVo matchRatioVo) {
        Boolean matchFlag = service.matchOrderRatio(matchRatioVo);
        return matchFlag ? RestResult.success("订单系数匹配完成") : RestResult.fail("订单系数匹配失败");
    }

    @PostMapping("/queryListByModelId")
    @Operation(summary = "根据查询款式工序分析工序表列表")
    public RestResult<List<ModelAnalysisProcess>> queryListByModelId(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {

        //1、信息转换处理
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);
        //按照顺序号排序
        queryModelAnalysisProcessDto.setSortColumn("+sort_number");
        List<ModelAnalysisProcess> modelAnalysisProcesses = biz.queryList(queryModelAnalysisProcessDto);
        return RestResult.success(modelAnalysisProcesses);
    }


    /**
     * 根据工序分析阶段的查询工序信息
     * @param queryModelAnalysisProcessVo
     * @return
     */
    @PostMapping("/queryDefaultStageProcessList")
    @Operation(summary = "根据工序分析阶段的查询工序信息")
    public RestResult<List<ModelAnalysisProcessViewDto>> queryDefaultStageProcessList(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);
        List<ModelAnalysisProcessViewDto> modelAnalysisProcessViewDtos = service.queryDefaultStageProcessList(queryModelAnalysisProcessDto);
        return RestResult.success(modelAnalysisProcessViewDtos);
    }


    /**
     * 查询款式工序法分析工序表列表（不分页）
     *
     * @param queryModelAnalysisProcessVo 查询款式工序法分析工序表vo
     * @return 款式工序法分析工序表列表
     */
    @PostMapping("/queryHasWagesList")
    @Operation(summary = "根据条件查询款式工序分析工序表列表(带合计工价)")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryHasWagesList(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#queryHasWagesList,请求参数信息为queryModelAnalysisProcessVo:{}", JsonUtils.toJsonString(queryModelAnalysisProcessVo));

        //1、信息转换处理
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);
        //按照顺序号排序
        queryModelAnalysisProcessDto.setSortColumn("+cost_sort_number");
        //2、查询处理
        List<ModelAnalysisProcessViewDto> viewDtoList = service.queryList(queryModelAnalysisProcessDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<TotalVO> totalVos = service.querySumWages(viewDtoList);
        List<ModelAnalysisProcessGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList, totalVos);
    }

    /**
     * 查询款式工序法分析工序表列表（不分页）
     *
     * @param queryModelAnalysisProcessVo 查询款式工序法分析工序表vo
     * @return 款式工序法分析工序表列表
     */
    @PostMapping("/queryHasWagesPage")
    @Operation(summary = "根据条件查询款式工序分析工序表分页(带合计工价)")
    public RestResult<List<ModelAnalysisProcessGetVo>> queryHasWagesPage(@RequestBody @Valid ModelAnalysisProcessQueryVo queryModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#queryHasWagesPage,请求参数信息为queryModelAnalysisProcessVo:{}", JsonUtils.toJsonString(queryModelAnalysisProcessVo));

        //1、信息转换处理
        ModelAnalysisProcessQueryDto queryModelAnalysisProcessDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryModelAnalysisProcessVo);
        //按照顺序号排序
        queryModelAnalysisProcessDto.setSortColumn("+cost_sort_number");
        //2、查询处理
        PageInfo<ModelAnalysisProcessViewDto> pageInfo = service.queryPage(queryModelAnalysisProcessDto);
        List<ModelAnalysisProcessGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisProcessMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<ModelAnalysisProcessViewDto> viewDtoList = service.queryList(queryModelAnalysisProcessDto);
        List<TotalVO> totalVOS = service.querySumWages(viewDtoList);
        return RestResult.success(getVoList, page, totalVOS);
    }


    /**
     * 查询款式工序法分析工序表详情
     *
     * @param id 款式工序法分析工序表ID
     * @return 款式工序法分析工序表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据款式工序法分析工序表ID查询款式工序法分析工序表详情")
    public RestResult<ModelAnalysisProcessGetVo> queryById(@PathVariable String id) {
        log.info("ModelAnalysisProcessController#queryById,请求参数信息为id:{}", id);

        //1、查询处理
        ModelAnalysisProcess viewModelAnalysisProcessDto = biz.queryById(id);
        if (viewModelAnalysisProcessDto == null) {
            return RestResult.success(null);
        }

        ModelAnalysisProcessGetVo getModelAnalysisProcessVo = ModelAnalysisProcessMapper.INSTANCE.entity2Vo(viewModelAnalysisProcessDto);
        return RestResult.success(getModelAnalysisProcessVo);
    }


    /**
     * 复制款式工序分析
     *
     * @param postModelAnalysisProcessVo 参数
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/copyAnalysis")
    @Operation(summary = "复制款式工序分析")
    @RepeatSubmit
    public RestResult<String> copyAnalysis(@RequestBody ModelAnalysisProcessPostVo postModelAnalysisProcessVo) {
        log.info("ModelAnalysisProcessController#copyAnalysis,请求参数信息为id:{}", JSONUtil.toJsonStr(postModelAnalysisProcessVo));

        ModelAnalysisProcessAddDto modelAnalysisProcessAddDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postModelAnalysisProcessVo);

        Boolean copyFlag = service.copyAnalysis(modelAnalysisProcessAddDto);

        return copyFlag ? RestResult.success("拷贝成功") : RestResult.fail("拷贝失败");
    }

    /**
     * 工序编排复制工序
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/copyAnalysisArrange")
    @Operation(summary = "工序编排复制工序")
    @RepeatSubmit
    public RestResult<String> copyAnalysisArrange(@RequestBody ModelAnalysisProcessPostVo postVo) {
        log.info("ModelAnalysisProcessController#copyAnalysis,请求参数信息为id:{}", JSONUtil.toJsonStr(postVo));

        ModelAnalysisProcessAddDto modelAnalysisProcessAddDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postVo);

        service.copyAnalysisArrange(modelAnalysisProcessAddDto);

        return RestResult.success("拷贝成功");
    }


    /**
     * 工序编排复制工序-同安
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/taCopyAnalysisArrange")
    @Operation(summary = "工序编排复制工序-同安")
    @RepeatSubmit
    public RestResult<String> taCopyAnalysisArrange(@RequestBody ModelAnalysisProcessPostVo postVo) {
        log.info("taCopyAnalysisArrange#copyAnalysis,请求参数信息为id:{}", JSONUtil.toJsonStr(postVo));

        ModelAnalysisProcessAddDto modelAnalysisProcessAddDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postVo);

        service.taCopyAnalysisArrange(modelAnalysisProcessAddDto);

        return RestResult.success("拷贝成功");
    }


    /**
     * 批量导入工价
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析编号
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importExistProcessWages")
    @Operation(summary = "批量导入工价")
    @RepeatSubmit
    public RestResult<String> importExistProcessWages(@RequestParam("file") MultipartFile file,
                                                      @RequestParam("articleNo") String articleNo,
                                                      @RequestParam("analysisId") String analysisId) {
        Boolean importFlag = service.importExistProcessWages(file, articleNo, analysisId, null);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 批量导入工价
     *
     * @param file       文件
     * @param versionNumber  文章编号
     * @param analysisId 分析编号
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/taImportExistProcessWages")
    @Operation(summary = "批量导入工价-版本")
    @RepeatSubmit
    public RestResult<String> taImportExistProcessWages(@RequestParam("file") MultipartFile file,
                                                      @RequestParam("versionNumber") Integer versionNumber,
                                                      @RequestParam("analysisId") String analysisId) {
        Boolean importFlag = service.importExistProcessWages(file, null, analysisId, versionNumber);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }


    /**
     * 批量导入工序,以工序代码为准,工序代码存在则更新,不存在则新增.
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importProcess")
    @Operation(summary = "批量导入工序")
    @RepeatSubmit
    public RestResult<String> importProcess(@RequestParam("file") MultipartFile file,
                                            @RequestParam("articleNo") String articleNo,
                                            @RequestParam("analysisId") String analysisId) {
        Boolean importFlag = service.importProcess(file, articleNo, analysisId);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     * 工序编排批量导入工序,以工序代码为准,工序代码存在则更新,不存在则新增.
     *
     * @param file       文件
     * @param articleNo  文章编号
     * @param analysisId 分析id
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importProcessArrange")
    @Operation(summary = "工序编排批量导入工序")
    @RepeatSubmit
    public RestResult<String> importProcessArrange(@RequestParam("file") MultipartFile file,
                                                   @RequestParam("articleNo") String articleNo,
                                                   @RequestParam("analysisId") String analysisId) {
        Boolean importFlag = service.importProcessArrange(file, articleNo, analysisId);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     * @Description: 查询款式工序分析下的工段
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    @PostMapping("/queryAnalysisWorkshop")
    @Operation(summary = "查询款式工序分析下的工段")
    public RestResult<List<ModelAnalysisWorkshopGetVo>> queryAnalysisWorkshop(@RequestBody @Valid ModelAnalysisProcessQueryVo queryVo) {

        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        List<ModelAnalysisWorkshopViewDto> viewDtoList = service.queryAnalysisWorkshop(queryDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisWorkshopGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.workshopViewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * @Description: 查询款式工序分析工段下的工序
     * @Author: sxm
     * @Date: 2024/3/22 15:31
     */
    @PostMapping("/queryProcessByWorkshop")
    @Operation(summary = "查询款式工序分析工段下的工序")
    public RestResult<List<ModelAnalysisProcessByArticleNoGetVo>> queryProcessByWorkshop(@RequestBody @Valid ModelAnalysisProcessByWorkshopPostVo postVo) {
        //2、查询处理
        List<ModelAnalysisProcessByArticleNoViewDto> viewDtoList = service.queryProcessByWorkshop(postVo);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisProcessByArticleNoGetVo> getVoList = ModelAnalysisProcessMapper.INSTANCE.articleNoProcessViewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 工序批量保存
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchSaveProcess")
    @Operation(summary = "批量保存工序")
    @RepeatSubmit
    public RestResult<String> batchSaveProcess(@RequestBody @Valid ModelAnalysisPostVo postVo) {

        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        Boolean saveFlag = service.batchSaveProcess(modelAnalysisAddDto);
        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 远程调用:查询对应款式工序分析的工序
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link List}<{@link ModelAnalysisProcessViewDto}>>
     */
    @PostMapping("/queryHttpAnalysisProcess")
    @Operation(summary = "远程调用:查询对应款式工序分析的工序")
    public RestResult<List<ModelAnalysisProcessViewDto>> queryHttpAnalysisProcess(@RequestBody ModelAnalysisProcessQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryHttpAnalysisProcess,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));

        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        return RestResult.success(service.queryHttpList(queryDto));


    }


    /**
     * 查询款式工序分析部件
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelAnalysisComponentGetVo }>>
     */
    @PostMapping("/queryComponent")
    @Operation(summary = "查询款式工序分析部件")
    public RestResult<List<ModelAnalysisComponentGetVo>> queryComponent(@RequestBody ModelAnalysisQueryVo queryVo) {
        log.info("ModelAnalysisProcessController#queryComponent,请求参数信息为queryVo:{}", JSONUtil.toJsonStr(queryVo));

        ModelAnalysisQueryDto queryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        List<ModelAnalysisComponentViewDto> list = service.queryComponent(queryDto);

        if (CollUtil.isEmpty(list)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisComponentGetVo> getVoList = ModelAnalysisComponentMapper.INSTANCE.viewDtoList2Vo(list);
        return RestResult.success(getVoList);

    }


    /**
     * 清空基准时间，异常事件，测定事件，异常单价，工序等级等
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/clearData")
    @Operation(summary = "清空基准时间，异常事件，测定事件，异常单价，工序等级等")
    @RepeatSubmit
    public RestResult<String> clearData(@RequestBody ModelAnalysisProcessPostVo postVo) {
        ModelAnalysisProcessAddDto addDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postVo);
        service.clearData(addDto);
        return RestResult.success("清空成功");
    }

    /**
     * 批量修改工序等级
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchUpdateProcessLevel")
    @Operation(summary = "批量修改工序等级")
    @RepeatSubmit
    public RestResult<String> batchUpdateProcessLevel(@RequestBody ModelAnalysisProcessPostVo postVo) {
        ModelAnalysisProcessAddDto addDto = ModelAnalysisProcessMapper.INSTANCE.postVo2Dto(postVo);
        service.batchUpdateProcessLevel(addDto);
        return RestResult.success("修改成功");
    }

    /**
     * 根据标识对需要计算的数据进行计算
     *
     * @param getVo 查看dto
     * @return {@link RestResult }<{@link ModelAnalysisProcessViewDto }>
     */
    @PostMapping("/computeData")
    @Operation(summary = "根据标识对需要计算的数据进行计算")
    @RepeatSubmit
    public RestResult<ModelAnalysisProcessGetVo> computeData(@RequestBody ModelAnalysisProcessGetVo getVo) {
        return RestResult.success(service.computeData(getVo));
    }

    /**
     * 工序编排一键添加默认工序
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/simpleAddProcess")
    @Operation(summary = "工序编排一键添加默认工序")
    public RestResult<String> simpleAddProcess(@RequestBody ModelAnalysisPostVo postVo) {
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        service.simpleAddProcess(modelAnalysisAddDto);
        return RestResult.success("添加成功");
    }

    /**
     * 配套工序维护
     *
     * @param postVo 邮政信箱
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/mobileAddProcess")
    @Operation(summary = "移动端添加工序功能")
    public RestResult<String> mobileAddProcess(@RequestBody ModelAnalysisPostVo postVo) {
        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        service.mobileAddProcess(modelAnalysisAddDto);
        return RestResult.success("添加成功");
    }


    @PostMapping("/fixNewProcessTableData")
    @Operation(summary = "修复工序编号为空的历史数据")
    public RestResult<String> fixNewProcessTableData(){
        service.fixNewProcessTableData();
        return RestResult.success("修复成功");
    }

    @PostMapping("/fixNewProcessTableDataRemain")
    @Operation(summary = "修复工序编号为空数据剩余")
    public RestResult<String> fixNewProcessTableDataRemain(){
        return service.fixNewProcessTableDataRemain();
    }


    /**
     * 款式工序导入
     *
     * @param file  文件
     * @param analysisId 工序分析主键
     * @param versionNumber 工单号
     * @return {@link RestResult }<{@link String }>
     */
    @PostMapping("/taImportExcel")
    @Operation(summary = "导入款式工序-同安")
    public RestResult<String> taImportExcel(@RequestParam("file") MultipartFile file,
                                            @RequestParam("analysisId") String analysisId,
                                            @RequestParam("versionNumber") Integer versionNumber) {
        taService.taImportExcel(file, analysisId, versionNumber);
        return RestResult.success("导入成功");
    }


    /**
     *  同安款式工序导出
     *
     * @param queryVo 查询vo
     * @param response 响应
     */
    @PostMapping("/taProcessExportExcel")
    @Operation(summary = "导出款式工序-同安")
    public void taProcessExportExcel(@RequestBody  ModelAnalysisQueryVo queryVo, HttpServletResponse response) {
        // 1.信息转换
        ModelAnalysisQueryDto analysisQueryDto = ModelAnalysisMapper.INSTANCE.queryVo2Dto(queryVo);

        taService.taProcessExportExcel(analysisQueryDto, response);
    }

}
