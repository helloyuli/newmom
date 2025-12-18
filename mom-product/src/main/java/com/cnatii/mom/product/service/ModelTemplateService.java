package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateBatchAuditDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateReportQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.vo.output.ModelTemplateReportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 模板管理主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateService {
    /**
     * 页查询模板管理主表列表
     * @param queryModelTemplateDto
     * @return
     */
    PageInfo<ModelTemplateViewDto> queryModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto);

    /**
     * 新增处理
     * @param modelTemplateAddDto
     * @return
     */
    void create(ModelTemplateAddDto modelTemplateAddDto);

    /**
     * 查询领用详情
     *
     * @param id 身份证件
     * @return {@link ModelTemplateViewDto }
     */
    ModelTemplateViewDto queryLendDetailById(String id, Integer lendType);


    /**
     * 模板报表
     *
     * @param queryDto 查询vo
     * @return {@link PageInfo }<{@link ModelTemplateViewDto }>
     */
    PageInfo<ModelTemplateViewDto> queryReportPage(ModelTemplateQueryDto queryDto);


    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateViewDto> queryReportList(ModelTemplateQueryDto queryDto);

    /**
     * 模板申请编辑
     *
     * @param modifyDto 查询vo
     * @return {@link ModelTemplateModifyDto }
     */
    Boolean update(ModelTemplateModifyDto modifyDto);


    /**
     * 通过主键查询对应数据
     *
     * @param id 身份证件
     * @return {@link ModelTemplateViewDto }
     */
    ModelTemplateViewDto queryById(String id);

    /**
     * 设计/制版完成
     *
     * @param addDto 添加dto
     */
    void finishDesignerOrPlateMarking(ModelTemplateAddDto addDto);


    /**
     * 查询模板数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateViewDto> selectJobCount(ModelTemplateQueryDto queryDto);


    /**
     * 查询模板回收数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateViewDto> selectReceiveCount(ModelTemplateQueryDto queryDto);


    /**
     * 查询制版申请数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateViewDto> selectPlateApplyCount(ModelTemplateQueryDto queryDto);

    
    List<ModelTemplateViewDto> selectTaPlateApplyCount(ModelTemplateQueryDto queryDto);

    /**
     * 查询制版任务数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateViewDto> selectPlateJobCount(ModelTemplateQueryDto queryDto);

    /**
     * 通过主键查询对应数据
     * @param id 身份证件
     * @return {@link ModelTemplateViewDto }
     */
    ModelTemplateViewDto viewById(String id);


    /**
     * 导出模板报表
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportReportExcel(ModelTemplateQueryDto queryDto, HttpServletResponse response);

    /**
     * 删除模板申请主表
     *
     * @param id ID
     * @return {@link Boolean }
     */
    Boolean delete(String id);

    // ==================== 审核相关方法 ====================


    /**
     * 批量模板申请提交审核
     * 根据计划完成时间自动判断审核流程类型
     *
     * @param templateIds 模板ID列表
     * @return 批量提交结果
     */
    Map<String, Object> batchSubmitAudit(List<String> templateIds);

    /**
     * 模板批量审核
     *
     * @param batchAuditDto 批量审核信息
     * @return 批量审核结果
     */
    Boolean batchAuditTemplate(ModelTemplateBatchAuditDto batchAuditDto);

    /**
     * 查询审核进度
     *
     * @param templateId 模板ID
     * @return 审核进度列表
     */
    List<JSONObject> queryAuditProgress(String templateId);

    /**
     * 查询分页结果
     */
    PageInfo<ModelTemplateViewDto> queryTaModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto);

    /**
     * 模板反审核
     * 将审核通过的模板重置为待审核状态，并清空审核相关信息
     *
     * @param templateId 模板ID
     */
    void counterAudit(String templateId);

    /**
     * 模板报表查询
     *
     * @param queryVo 查询参数
     * @return 模板报表列表
     */
    List<ModelTemplateReportGetVo> queryMonthReportList(@Valid ModelTemplateReportQueryDto queryVo);

}
