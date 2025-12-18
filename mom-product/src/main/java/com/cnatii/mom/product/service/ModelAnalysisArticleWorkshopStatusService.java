package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleWorkshopStatusAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleWorkshopStatusQueryDto;
import com.cnatii.mom.product.vo.input.ModelAnalysisArticleWorkshopStatusPutVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisArticleWorkshopStatusQueryVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 工价创建货号工段状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-03
 */
public interface ModelAnalysisArticleWorkshopStatusService {

    /**
     * 提交确认
     * @param addDto
     */
    void submitConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto);

    /**
     * 批量确认
     * @param addDto
     */
    void batchConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto);

    /**
     * 提交审核
     * @param addDto
     */
    void submitAudit(ModelAnalysisArticleWorkshopStatusAddDto addDto);

    /**
     * 批量审核
     * @param addDto
     */
    void batchAudit(ModelAnalysisArticleWorkshopStatusAddDto addDto);


    /**
     * 配套工价创建，提交工价
     */
    boolean submitCropWage(ModelAnalysisArticleWorkshopStatusPutVo putVo);

    /**
     * 配套工价创建，拆单推送
     */
    boolean splitArticleNoPush(ModelAnalysisArticleWorkshopStatusAddDto addDto);


    /**
     * 工段工价导入
     */
    void importWagesExcel(MultipartFile file);

    /**
     * 工段工价预览
     */
    JSONObject workshopPricePreview(ModelAnalysisArticleWorkshopStatusQueryDto queryDto);


    /**
     * 工段工价导出
     */
    void exportWagesExcel(ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response);

    /**
     * 导出工价预览
     */
    void exportWagesPreview(ModelAnalysisArticleWorkshopStatusQueryVo queryVo, HttpServletResponse response);

    /**
     * 反审核
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2025/06/13 14:06:10
     */
    void deApproveConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto);

    /**
     * 批量反审核
     *
     * @param addDto 添加dto
     * @author lifuhao
     * @date 2025/06/13 14:06:12
     */
    void batchDeApproveConfirm(ModelAnalysisArticleWorkshopStatusAddDto addDto);
}
