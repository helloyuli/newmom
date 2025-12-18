package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelTemplateDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelTemplateDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 模板管理明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateDetailBiz extends IService<ModelTemplateDetail> {

    /**
     * 新增模板管理明细表信息
     *
     * @param addModelTemplateDetailDto 新增模板管理明细表信息
     * @return 新增模板管理明细表信息
     */
    Boolean add(ModelTemplateDetailAddDto addModelTemplateDetailDto);


    /**
     * 批量新增模板管理明细表信息
     *
     * @param addModelTemplateDetailDtoList 批量新增模板管理明细表信息
     * @return 批量新增模板管理明细表信息
     */
    Boolean batchAdd(List<ModelTemplateDetailAddDto> addModelTemplateDetailDtoList);


    /**
     * 更新模板管理明细表信息
     *
     * @param modifyModelTemplateDetailDto 更新模板管理明细表信息
     * @return 更新模板管理明细表信息
     */
    Boolean update(ModelTemplateDetailModifyDto modifyModelTemplateDetailDto);


    /**
     * 删除模板管理明细表信息
     *
     * @param id 模板管理明细表Id
     * @return 删除模板管理明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据模板管理明细表ID查询模板管理明细表信息
     *
     * @param id 模板管理明细表ID
     * @return 根据模板管理明细表ID查询模板管理明细表信息
     */
    ModelTemplateDetail queryById(String id);


    /**
     * 根据条件查询模板管理明细表 信息
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表 信息
     */
    ModelTemplateDetail queryByModel(ModelTemplateDetailQueryDto queryModelTemplateDetailDto);


    /**
     * 查询模板管理明细表列表（不分页）
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    List<ModelTemplateDetail> queryList(ModelTemplateDetailQueryDto queryModelTemplateDetailDto);


    /**
     * 分页查询模板管理明细表列表
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    PageInfo<ModelTemplateDetailViewDto> queryModelTemplateDetailPage(ModelTemplateDetailQueryDto queryModelTemplateDetailDto);

    /**
     * 报表查询方法
     *
     * @param queryModelTemplateDetailDto 查询模板管理明细表dto
     * @return 模板管理明细表列表
     */
    PageInfo<ModelTemplateDetailViewDto> queryReportPage(ModelTemplateDetailQueryDto queryModelTemplateDetailDto);


    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateDetailViewDto }>
     */
    List<ModelTemplateDetailViewDto> queryReportList(ModelTemplateDetailQueryDto queryDto);

}
