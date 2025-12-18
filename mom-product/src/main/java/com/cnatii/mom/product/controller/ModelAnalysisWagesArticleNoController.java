package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisWagesArticleNoBiz;
import com.cnatii.mom.product.mapper.ModelAnalysisWagesArticleNoMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelAnalysisWagesArticleNoService;
import com.cnatii.mom.product.vo.output.ModelAnalysisWagesArticleNoGetVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisWagesArticleNoQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 工序工价提交货号记录表 前端控制器
 * </p>
 *
 * @author hcy
 * @since 2025-06-19
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/model-analysis-wages-article-no")
@Tag(name = "工序工价提交货号记录表")
public class ModelAnalysisWagesArticleNoController {

    @Resource
    private ModelAnalysisWagesArticleNoService modelAnalysisWagesArticleNoService;
    private final ModelAnalysisWagesArticleNoBiz biz;

    @Autowired(required = false)
    public ModelAnalysisWagesArticleNoController(ModelAnalysisWagesArticleNoBiz biz) {
        this.biz = biz;
    }


    /**
     * 分页查询工序工价提交货号记录表列表
     *
     * @param queryModelAnalysisWagesArticleNoVo 查询工序工价提交货号记录表vo
     * @return 工序工价提交货号记录表列表
     */
    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询工序工价提交货号记录表列表")
    public RestResult<List<ModelAnalysisWagesArticleNoGetVo>> queryPage(@RequestBody @Valid ModelAnalysisWagesArticleNoQueryVo queryModelAnalysisWagesArticleNoVo) {

        //1、信息转换处理
        ModelAnalysisWagesArticleNoQueryDto queryModelAnalysisWagesArticleNoDto = ModelAnalysisWagesArticleNoMapper.INSTANCE.queryVo2Dto(queryModelAnalysisWagesArticleNoVo);

        //2、查询处理
        PageInfo<ModelAnalysisWagesArticleNoViewDto> pageInfo = biz.queryModelAnalysisWagesArticleNoPage(queryModelAnalysisWagesArticleNoDto);

        List<ModelAnalysisWagesArticleNoGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelAnalysisWagesArticleNoMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }


    /**
     * 查询配套工序报工工价是否提交
     *
     * @return 工序工价提交货号记录表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "查询配套工序报工工价是否提交")
    public RestResult<List<ReportRecordCropUnSyncViewDto>> queryList() {
        return RestResult.success(modelAnalysisWagesArticleNoService.queryReportRecordCropUnSync());
    }


}
