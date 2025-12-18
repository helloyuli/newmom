package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工序派工工序表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
public interface ModelAnalysisDispatchProcessService {

    /**
     * 查询工序派工工序表列表
     * @param queryDto
     * @return
     */
    List<ModelAnalysisDispatchProcessViewDto> queryDetailList(ModelAnalysisDispatchProcessQueryDto queryDto);

    /**
     * 获取顺序号下拉数据
     * @param queryVo
     * @return
     */
    List<JSONObject> optionsSort(ModelAnalysisDispatchProcessQueryVo queryVo);

    /**
     * 工序派工工序表入
     * @param file
     * @param dispatchId
     */
    void importExcel(MultipartFile file, String dispatchId);

    /**
     * 工序派工工序表导出
     * @param queryDto
     * @param response
     */
    void exportExcel(ModelAnalysisDispatchProcessQueryDto queryDto, HttpServletResponse response);

    List<ModelAnalysisDispatchProcessViewDto> queryList(ModelAnalysisDispatchProcessQueryDto queryDto);

    /**
     * 批量派工查询工序
     * @param queryDto
     * @return
     */
    List<ModelAnalysisDispatchProcessViewDto> batchQueryDetailList(ModelAnalysisDispatchProcessQueryDto queryDto);


    /**
     * 批量派工查询货号组装详情
     * @param queryModelAnalysisDispatchProcessDto
     * @return
     */
    JSONObject batchQueryArticleNoDetail(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto);
}
