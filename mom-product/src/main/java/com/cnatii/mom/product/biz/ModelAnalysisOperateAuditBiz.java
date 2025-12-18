package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisOperateAudit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisOperateAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisOperateAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisOperateAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisOperateAuditViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-04-15
 */
public interface ModelAnalysisOperateAuditBiz extends IService<ModelAnalysisOperateAudit> {

    /**
     * 新增信息
     *
     * @param addModelAnalysisOperateAuditDto 新增信息
     * @return 新增信息
     */
    Boolean add(ModelAnalysisOperateAuditAddDto addModelAnalysisOperateAuditDto);


    /**
     * 批量新增信息
     *
     * @param addModelAnalysisOperateAuditDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<ModelAnalysisOperateAuditAddDto> addModelAnalysisOperateAuditDtoList);


    /**
     * 更新信息
     *
     * @param modifyModelAnalysisOperateAuditDto 更新信息
     * @return 更新信息
     */
    Boolean update(ModelAnalysisOperateAuditModifyDto modifyModelAnalysisOperateAuditDto);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    ModelAnalysisOperateAudit queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 信息
     */
    ModelAnalysisOperateAudit queryByModel(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 列表
     */
    List<ModelAnalysisOperateAudit> queryList(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto);


    /**
     * 分页查询列表
     *
     * @param queryModelAnalysisOperateAuditDto 查询dto
     * @return 列表
     */
    PageInfo<ModelAnalysisOperateAuditViewDto> queryModelAnalysisOperateAuditPage(ModelAnalysisOperateAuditQueryDto queryModelAnalysisOperateAuditDto);

}
