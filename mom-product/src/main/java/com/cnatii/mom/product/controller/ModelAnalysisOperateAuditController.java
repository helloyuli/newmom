package com.cnatii.mom.product.controller;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisOperateAuditBiz;
import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.cnatii.mom.product.mapper.ModelAnalysisOperateAuditMapper;
import com.cnatii.mom.product.service.ModelAnalysisOperateAuditService;
import com.cnatii.mom.product.vo.input.ModelAnalysisOperateAuditPostVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisOperateAuditGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisOperateAuditQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-operate-audit")
@Tag(name = "款式工序分析审核表")
public class ModelAnalysisOperateAuditController {

    @Resource
    private ModelAnalysisOperateAuditBiz biz;

    @Resource
    private ModelAnalysisOperateAuditService auditService;


    /**
     * 查询列表（不分页）
     *
     * @param queryModelAnalysisOperateAuditVo 查询vo
     * @return 列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询列表")
    public RestResult<List<ModelAnalysisOperateAuditGetVo>> queryList(@RequestBody @Valid ModelAnalysisOperateAuditQueryVo queryModelAnalysisOperateAuditVo) {

        //1、信息转换处理
        ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto = ModelAnalysisOperateAuditMapper.INSTANCE.queryVo2Dto(queryModelAnalysisOperateAuditVo);

        //2、查询处理
        List<ModelAnalysisOperateAudit> viewDtoList = biz.queryList(queryModelAnalysisOperateAuditDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisOperateAuditGetVo> getVoList = ModelAnalysisOperateAuditMapper.INSTANCE.entityList2VoList(viewDtoList);
        return RestResult.success(getVoList);
    }


    /**
     * 查询审核完成/未完成货号列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link String }>>
     */
    @PostMapping("/queryArticleNoList")
    @Operation(summary = "查询审核完成/未完成货号列表")
    public RestResult<List<String>> queryArticleNoList(@RequestBody @Valid ModelAnalysisOperateAuditQueryVo queryVo) {
        //1、信息转换处理
        ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto = ModelAnalysisOperateAuditMapper.INSTANCE.queryVo2Dto(queryVo);
        List<String> articleNoList = auditService.queryArticleNoList(queryModelAnalysisOperateAuditDto);
        return RestResult.success(articleNoList);
    }


    /**
     * 查询审核完成/未完成的版本列表
     */
    @PostMapping("/queryVersionList")
    @Operation(summary = "查询审核完成/未完成的版本列表")
    public RestResult<List<String>> queryVersionList(@RequestBody @Valid ModelAnalysisOperateAuditQueryVo queryVo) {
        //1、信息转换处理
        ModelAnalysisOperateAuditQueryDto queryDto = ModelAnalysisOperateAuditMapper.INSTANCE.queryVo2Dto(queryVo);
        List<String> versionList = auditService.queryVersionList(queryDto);
        return RestResult.success(versionList);
    }


    /**
     *  查询审核列表
     *
     * @param queryVo 查询vo
     * @return {@link RestResult }<{@link List }<{@link ModelAnalysisOperateAuditGetVo }>>
     */
    @PostMapping("/queryAuditList")
    @Operation(summary = "查询审核列表")
    public RestResult<List<ModelAnalysisOperateAuditGetVo>> queryAuditList(@RequestBody @Valid ModelAnalysisOperateAuditQueryVo queryVo) {
        //1、信息转换处理
        ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto = ModelAnalysisOperateAuditMapper.INSTANCE.queryVo2Dto(queryVo);

        //2、查询处理
        List<ModelAnalysisOperateAuditViewDto> viewDtoList = auditService.queryAuditList(queryModelAnalysisOperateAuditDto);

        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.success(null);
        }
        List<ModelAnalysisOperateAuditGetVo> getVoList = ModelAnalysisOperateAuditMapper.INSTANCE.viewDtoList2Vo(viewDtoList);
        return RestResult.success(getVoList);
    }

}
