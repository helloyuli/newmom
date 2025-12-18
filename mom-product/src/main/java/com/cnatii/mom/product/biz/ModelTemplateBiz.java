package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateReportQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.cnatii.mom.product.entity.ModelTemplate;
import com.cnatii.mom.product.vo.output.ModelTemplateReportGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 模板管理主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateBiz extends IService<ModelTemplate> {

    /**
     * 新增模板管理主表信息
     *
     * @param addModelTemplateDto 新增模板管理主表信息
     * @return 新增模板管理主表信息
     */
    String add(ModelTemplateAddDto addModelTemplateDto);


    /**
     * 批量新增模板管理主表信息
     *
     * @param addModelTemplateDtoList 批量新增模板管理主表信息
     * @return 批量新增模板管理主表信息
     */
    Boolean batchAdd(List<ModelTemplateAddDto> addModelTemplateDtoList);


    /**
     * 更新模板管理主表信息
     *
     * @param modifyModelTemplateDto 更新模板管理主表信息
     * @return 更新模板管理主表信息
     */
    Boolean update(ModelTemplateModifyDto modifyModelTemplateDto);


    /**
     * 删除模板管理主表信息
     *
     * @param id 模板管理主表Id
     * @return 删除模板管理主表信息
     */
    Boolean delete(String id);


    /**
     * 根据模板管理主表ID查询模板管理主表信息
     *
     * @param id 模板管理主表ID
     * @return 根据模板管理主表ID查询模板管理主表信息
     */
    ModelTemplate queryById(String id);


    /**
     * 根据条件查询模板管理主表 信息
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表 信息
     */
    ModelTemplate queryByModel(ModelTemplateQueryDto queryModelTemplateDto);


    /**
     * 查询模板管理主表列表（不分页）
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表列表
     */
    List<ModelTemplate> queryList(ModelTemplateQueryDto queryModelTemplateDto);


    /**
     * 分页查询模板管理主表列表
     *
     * @param queryModelTemplateDto 查询模板管理主表dto
     * @return 模板管理主表列表
     */
    PageInfo<ModelTemplateViewDto> queryModelTemplatePage(ModelTemplateQueryDto queryModelTemplateDto);

    /**
     * 查询模板管理主表列表
     *
     * @param queryDto 查询模板管理主表dto
     * @return 模板管理主表列表
     */
    List<ModelTemplateReportGetVo> queryTemplateReport(ModelTemplateReportQueryDto queryDto);
}
