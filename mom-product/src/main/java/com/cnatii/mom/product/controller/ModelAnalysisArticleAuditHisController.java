package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.cnatii.mom.product.mapper.ModelAnalysisArticleAuditHisMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisArticleAuditHisService;
import com.cnatii.mom.product.vo.output.ModelAnalysisArticleAuditHisGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleAuditHisQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工价审核记录表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-article-audit-his")
@Tag(name = "工价审核记录表")
public class ModelAnalysisArticleAuditHisController {

    @Resource
    private ModelAnalysisArticleAuditHisService service;


    /**
     * 分页查询工价审核记录表列表
     *
     * @param queryModelAnalysisArticleAuditHisVo 查询工价审核记录表vo
     * @return 工价审核记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工价审核记录表列表")
    public RestResult<List<ModelAnalysisArticleAuditHisGetVo>> queryPage(@RequestBody @Valid ModelAnalysisArticleAuditHisQueryVo queryModelAnalysisArticleAuditHisVo) {

        //1、信息转换处理
        ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto = ModelAnalysisArticleAuditHisMapper.INSTANCE.queryVo2Dto(queryModelAnalysisArticleAuditHisVo);

        //2、查询处理
        PageInfo<ModelAnalysisArticleAuditHisViewDto> pageInfo = service.queryPage(queryModelAnalysisArticleAuditHisDto);

        List<ModelAnalysisArticleAuditHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisArticleAuditHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
