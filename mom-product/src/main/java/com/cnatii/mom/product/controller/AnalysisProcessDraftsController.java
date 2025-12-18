package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.idempotent.annotation.RepeatSubmit;
import com.cnatii.mom.common.log.annotation.Log;
import com.cnatii.mom.common.log.enums.BusinessType;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.cnatii.mom.product.biz.AnalysisProcessDraftsBiz;
import com.cnatii.mom.product.entity.AnalysisProcessDrafts;
import com.cnatii.mom.product.mapper.AnalysisProcessDraftsMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisProcessMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.AnalysisProcessDraftsService;
import com.cnatii.mom.product.vo.input.AnalysisProcessDraftsPostVo;
import com.cnatii.mom.product.vo.input.AnalysisProcessDraftsPutVo;
import com.cnatii.mom.product.vo.input.ModelAnalysisPostVo;
import com.cnatii.mom.product.vo.output.AnalysisProcessDraftsGetVo;
import com.cnatii.mom.product.vo.query.AnalysisProcessDraftsQueryVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisProcessQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工序分析草稿箱表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/analysisProcessDrafts")
@Tag(name = "工序分析草稿箱表")
public class AnalysisProcessDraftsController {

    @Resource
    private AnalysisProcessDraftsBiz biz;

    @Resource
    private AnalysisProcessDraftsService analysisProcessDraftsService;


    /**
     * 生成工序分析草稿箱表
     *
     * @param postAnalysisProcessDraftsVo 生成工序分析草稿箱表vo
     * @return 新增结果
     */
    @PostMapping("/create")
    @Operation(summary = "新增工序分析草稿箱表")
    @RepeatSubmit
    public RestResult<String> add(@RequestBody @Valid AnalysisProcessDraftsPostVo postAnalysisProcessDraftsVo) {

        // 1、新增处理
        AnalysisProcessDraftsAddDto addDto = AnalysisProcessDraftsMapper.INSTANCE.postVo2Dto(postAnalysisProcessDraftsVo);

        Boolean addFlg = analysisProcessDraftsService.createProcess(addDto);

        return addFlg ? RestResult.success("新增成功") : RestResult.fail("新增失败");
    }


    /**
     * 更新工序分析草稿箱表
     *
     * @param putAnalysisProcessDraftsVo 更新工序分析草稿箱表vo
     * @return 更新结果
     */
    @PutMapping("/update")
    @Operation(summary = "更新工序分析草稿箱表")
    @RepeatSubmit
    public RestResult<String> update(@RequestBody @Valid AnalysisProcessDraftsPutVo putAnalysisProcessDraftsVo) {

        // 1、更新处理
        AnalysisProcessDraftsModifyDto modifyDto = AnalysisProcessDraftsMapper.INSTANCE.putVo2Dto(putAnalysisProcessDraftsVo);
        Boolean updateFlg = analysisProcessDraftsService.update(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新工序名称
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/updateProcessName")
    @Operation(summary = "更新工序名称")
    @RepeatSubmit
    public RestResult<String> updateProcessName(@RequestBody @Valid AnalysisProcessDraftsPutVo putVo) {
        // 1、更新处理
        AnalysisProcessDraftsModifyDto modifyDto = AnalysisProcessDraftsMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateFlg = analysisProcessDraftsService.updateProcessName(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }

    /**
     * 更新工序名称
     *
     * @param putVo 输入vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/updateProcessCode")
    @Operation(summary = "更新工序代码")
    @RepeatSubmit
    public RestResult<String> updateProcessCode(@RequestBody @Valid AnalysisProcessDraftsPutVo putVo) {
        // 1、更新处理
        AnalysisProcessDraftsModifyDto modifyDto = AnalysisProcessDraftsMapper.INSTANCE.putVo2Dto(putVo);
        Boolean updateFlg = analysisProcessDraftsService.updateProcessCode(modifyDto);
        return updateFlg ? RestResult.success("更新成功") : RestResult.fail("更新失败");
    }


    /**
     * 同步工序分析
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncAnalysis")
    @Operation(summary = "同步工序分析")
    @RepeatSubmit
    public RestResult<String> syncAnalysis(@RequestBody @Valid AnalysisProcessDraftsQueryVo queryVo) {
        AnalysisProcessDraftsQueryDto queryDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean syncFlag = analysisProcessDraftsService.syncAnalysis(queryDto, false);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }

    /**
     * 同步工序分析
     *
     * @param queryVo 查询vo
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/syncAllAnalysis")
    @Operation(summary = "同步工序分析(所有货号)")
    @RepeatSubmit
    public RestResult<String> syncAllAnalysis(@RequestBody @Valid AnalysisProcessDraftsQueryVo queryVo) {
        AnalysisProcessDraftsQueryDto queryDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryVo);
        Boolean syncFlag = analysisProcessDraftsService.syncAnalysis(queryDto, true);
        return syncFlag ? RestResult.success("同步成功") : RestResult.fail("同步失败");
    }


    /**
     * 删除工序分析草稿箱表
     *
     * @param putVo 输入vo
     * @return 删除结果
     */
    @PostMapping("/delete")
    @Operation(summary = "删除")
    @RepeatSubmit
    public RestResult<String> delete(@RequestBody AnalysisProcessDraftsPutVo putVo) {
        Boolean deleteFlg = biz.delete(putVo.getId());
        return deleteFlg ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 批量删除工序分析草稿箱表
     *
     * @param queryVo 查询vo
     * @return 删除结果
     */
    @PostMapping("/batchDelete")
    @Operation(summary = "批量删除")
    @RepeatSubmit
    public RestResult<String> batchDelete(@RequestBody AnalysisProcessDraftsQueryVo queryVo) {
        boolean removeFlag = biz.remove(new LambdaQueryWrapper<AnalysisProcessDrafts>().in(AnalysisProcessDrafts::getId, queryVo.getIdList()));
        return removeFlag ? RestResult.success("删除成功") : RestResult.fail("删除失败");
    }

    /**
     * 分页查询工序分析草稿箱表列表
     *
     * @param queryAnalysisProcessDraftsVo 查询工序分析草稿箱表vo
     * @return 工序分析草稿箱表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工序分析草稿箱表列表")
    public RestResult<List<AnalysisProcessDraftsGetVo>> queryPage(@RequestBody @Valid AnalysisProcessDraftsQueryVo queryAnalysisProcessDraftsVo) {

        //1、信息转换处理
        AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryAnalysisProcessDraftsVo);

        //2、查询处理
        PageInfo<AnalysisProcessDraftsViewDto> pageInfo = biz.queryAnalysisProcessDraftsPage(queryAnalysisProcessDraftsDto);

        List<AnalysisProcessDraftsGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = AnalysisProcessDraftsMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询工序分析草稿箱表列表（不分页）
     *
     * @param queryAnalysisProcessDraftsVo 查询工序分析草稿箱表vo
     * @return 工序分析草稿箱表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询工序分析草稿箱表列表")
    public RestResult<List<AnalysisProcessDraftsGetVo>> queryList(@RequestBody @Valid AnalysisProcessDraftsQueryVo queryAnalysisProcessDraftsVo) {

        //1、信息转换处理
        AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryAnalysisProcessDraftsVo);

        //2、查询处理
        List<AnalysisProcessDraftsViewDto> viewDtoList = analysisProcessDraftsService.queryList(queryAnalysisProcessDraftsDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<AnalysisProcessDraftsGetVo> getVoList = AnalysisProcessDraftsMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

    /**
     * 查询草稿列表
     *
     * @param queryAnalysisProcessDraftsVo 查询分析过程草稿vo
     * @return {@link RestResult }<{@link JSONArray }>
     */
    @PostMapping("/queryDraftsList")
    @Operation(summary = "根据条件查询工序分析草稿箱表列表(动态列表)")
    public RestResult<JSONArray> queryDraftsList(@RequestBody @Valid AnalysisProcessDraftsQueryVo queryAnalysisProcessDraftsVo) {

        //1、信息转换处理
        AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto = AnalysisProcessDraftsMapper.INSTANCE.queryVo2Dto(queryAnalysisProcessDraftsVo);
        queryAnalysisProcessDraftsDto.setWorkshopCode(queryAnalysisProcessDraftsVo.getWorkshop());
        queryAnalysisProcessDraftsDto.setComponentCode(queryAnalysisProcessDraftsVo.getComponent());
        //2、查询处理
        JSONArray jsonArray = analysisProcessDraftsService.queryDraftsList(queryAnalysisProcessDraftsDto);

        if (CollUtil.isEmpty(jsonArray)) {
            return RestResult.success(null);
        }
        return RestResult.success(jsonArray);
    }


    /**
     * 查询工序分析草稿箱表详情
     *
     * @param id 工序分析草稿箱表ID
     * @return 工序分析草稿箱表信息
     */
    @GetMapping("/queryById/{id}")
    @Operation(summary = "根据工序分析草稿箱表ID查询工序分析草稿箱表详情")
    public RestResult<AnalysisProcessDraftsGetVo> queryById(@PathVariable String id) {

        //1、查询处理
        AnalysisProcessDrafts viewAnalysisProcessDraftsDto = biz.queryById(id);
        if (viewAnalysisProcessDraftsDto == null) {
            return RestResult.success(null);
        }

        AnalysisProcessDraftsGetVo getAnalysisProcessDraftsVo = AnalysisProcessDraftsMapper.INSTANCE.entity2Vo(viewAnalysisProcessDraftsDto);
        return RestResult.success(getAnalysisProcessDraftsVo);
    }

    /**
     * 导入草稿箱
     *
     * @param file       文件
     * @param analysisId 分析id
     * @param articleNo  文章编号
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/importDraftsExcel")
    @Operation(summary = "导入草稿箱")
    @RepeatSubmit
    public RestResult<String> importDraftsExcel(@RequestPart(name = "file") MultipartFile file,
                                           @RequestParam(name = "analysisId") String analysisId,
                                           @RequestParam(name = "articleNo") String articleNo) {
        Boolean importFlag = analysisProcessDraftsService.importDraftsExcel(file, analysisId, articleNo);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

    /**
     * 拷贝工序到草稿
     *
     * @param postVo 请求对象
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/copyProcessToDrafts")
    @Operation(summary = "复制工序")
    @RepeatSubmit
    public RestResult<String> copyProcessToDrafts(@RequestBody AnalysisProcessDraftsPostVo postVo) {
        AnalysisProcessDraftsAddDto addDto = AnalysisProcessDraftsMapper.INSTANCE.postVo2Dto(postVo);
        Boolean copyFlag = analysisProcessDraftsService.copyProcessToDrafts(addDto);
        return copyFlag ? RestResult.success("复制成功") : RestResult.fail("复制失败");
    }


    /**
     * 工序批量保存
     *
     * @param postVo 后置vo
     * @return {@link RestResult }<{@link ? }>
     */
    @PostMapping("/batchSaveDraftsProcess")
    @Operation(summary = "批量保存工序")
    @RepeatSubmit
    public RestResult<String> batchSaveDraftsProcess(@RequestBody @Valid ModelAnalysisPostVo postVo) {

        ModelAnalysisAddDto modelAnalysisAddDto = ModelAnalysisMapper.INSTANCE.postVo2Dto(postVo);
        Boolean saveFlag = analysisProcessDraftsService.batchSaveDraftsProcess(modelAnalysisAddDto);
        return saveFlag ? RestResult.success("保存成功") : RestResult.fail("保存失败");
    }

    /**
     * 计算工序的标准时间，工价等
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link AnalysisProcessDraftsGetVo }>
     */
    @PostMapping("/computeDrafts")
    @Operation(summary = "计算工序的标准时间，工价等")
    public RestResult<AnalysisProcessDraftsGetVo> computeDrafts(@RequestBody ModelAnalysisProcessQueryVo queryVo) {
        ModelAnalysisProcessQueryDto queryDto = ModelAnalysisProcessMapper.INSTANCE.queryVo2Dto(queryVo);
        AnalysisProcessDraftsViewDto viewDto = analysisProcessDraftsService.computeDrafts(queryDto);
        return RestResult.success(AnalysisProcessDraftsMapper.INSTANCE.viewDto2Vo(viewDto));
    }


    /**
     * 批量导入草稿箱
     *
     * @param file 文件
     * @return {@link RestResult}<{@link ?}>
     */
    @PostMapping("/batchImportDraftsExcel")
    @Operation(summary = "导入草稿箱")
    @RepeatSubmit
    public RestResult<String> importDraftsExcel(@RequestPart(name = "file") MultipartFile file) {
        Boolean importFlag = analysisProcessDraftsService.batchImportDraftsExcel(file);
        return importFlag ? RestResult.success("导入成功") : RestResult.fail("导入失败");
    }

}
