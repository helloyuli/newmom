package com.cnatii.mom.product.service;


import cn.hutool.json.JSONArray;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工序分析草稿箱表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
public interface AnalysisProcessDraftsService {


    /**
     * 新增工序到草稿箱
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createProcess(AnalysisProcessDraftsAddDto addDto);


    /**
     * 更新工序
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean update(AnalysisProcessDraftsModifyDto modifyDto);

    /**
     * 更新工序名称
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateProcessName(AnalysisProcessDraftsModifyDto modifyDto);

    /**
     * 更新工序代码
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateProcessCode(AnalysisProcessDraftsModifyDto modifyDto);

    /**
     * 导入草稿箱
     *
     * @param file       文件
     * @param analysisId 分析id
     * @param articleNo  文章编号
     * @return {@link Boolean}
     */
    Boolean importDraftsExcel(MultipartFile file, String analysisId, String articleNo);


    /**
     * 将工序复制到草稿
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean copyProcessToDrafts(AnalysisProcessDraftsAddDto addDto);


    /**
     * 同步工序分析
     *
     * @param queryDto 查询dto
     * @return {@link Boolean}
     */
    Boolean syncAnalysis(AnalysisProcessDraftsQueryDto queryDto, Boolean syncFlag);


    /**
     * 草稿箱列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link AnalysisProcessDraftsViewDto}>
     */
    List<AnalysisProcessDraftsViewDto> queryList(AnalysisProcessDraftsQueryDto queryDto);


    /**
     * 查询
     *
     * @param queryDto 查询dto
     * @return {@link JSONArray }
     */
    JSONArray queryDraftsList(AnalysisProcessDraftsQueryDto queryDto);



    /**
     * 批量保存工序
     *
     * @param modelAnalysisAddDto 添加dto模型分析
     * @return {@link Boolean }
     */
    Boolean batchSaveDraftsProcess(ModelAnalysisAddDto modelAnalysisAddDto);


    /**
     * 计算工序的标准时间，工价等
     *
     * @param queryDto 查询dto
     * @return {@link AnalysisProcessDraftsViewDto }
     */
    AnalysisProcessDraftsViewDto computeDrafts(ModelAnalysisProcessQueryDto queryDto);


    /**
     * 工序维护查询(待确认)
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AnalysisProcessDraftsViewDto }>
     */
    List<AnalysisProcessDraftsViewDto> queryProcessDraftsList(AnalysisProcessDraftsQueryDto queryDto);

    /**
     * 确认
     *
     * @param addDto 添加dto
     */
    void processConfirm(AnalysisProcessDraftsAddDto addDto);

    /**
     * 批量导入草稿箱
     *
     * @param file 文件
     * @return {@link Boolean }
     */
    Boolean batchImportDraftsExcel(MultipartFile file);
}
