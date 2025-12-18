package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.query.ModelAnalysisWagesArticleNoQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisWagesArticleNoViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisWagesArticleNoBiz;
import com.cnatii.mom.product.entity.ModelAnalysisWagesArticleNo;
import com.cnatii.mom.product.mapper.ModelAnalysisWagesArticleNoMapper;
import com.cnatii.mom.product.service.ModelAnalysisWagesArticleNoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 工价创建货号表feign接口
 *
 * @author WangY
 * @date 2024/08/21
 */
@RestController
@RequestMapping("/remote/product_model_analysis_wages_article_no")
public class ModelAnalysisWagesArticleNoRemote {

    @Resource
    private ModelAnalysisWagesArticleNoService service;
    @Resource
    private ModelAnalysisWagesArticleNoBiz biz;

    /**
     * 查询列表
     */
    @PostMapping("/queryReportRecordCropUnSync")
    public List<ReportRecordCropUnSyncViewDto> queryReportRecordCropUnSync() {
        return service.queryReportRecordCropUnSync();
    }

    /**
     * 查询列表
     */
    @PostMapping("/queryList")
    public List<ModelAnalysisWagesArticleNoViewDto> queryList(ModelAnalysisWagesArticleNoQueryDto queryDto) {
        List<ModelAnalysisWagesArticleNo> list = biz.queryList(queryDto);
        return ModelAnalysisWagesArticleNoMapper.INSTANCE.entityList2ViewDtoList(list);
    }

}
