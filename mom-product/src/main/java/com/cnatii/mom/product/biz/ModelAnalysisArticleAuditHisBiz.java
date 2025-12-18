package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelAnalysisArticleAuditHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisArticleAuditHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisArticleAuditHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工价审核记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
public interface ModelAnalysisArticleAuditHisBiz extends IService<ModelAnalysisArticleAuditHis> {

        /**
         * 新增工价审核记录表信息
         *
         * @param addModelAnalysisArticleAuditHisDto 新增工价审核记录表信息
         * @return 新增工价审核记录表信息
         */
        Boolean add(ModelAnalysisArticleAuditHisAddDto addModelAnalysisArticleAuditHisDto);


        /**
         * 批量新增工价审核记录表信息
         *
         * @param addModelAnalysisArticleAuditHisDtoList 批量新增工价审核记录表信息
         * @return 批量新增工价审核记录表信息
         */
        Boolean batchAdd(List<ModelAnalysisArticleAuditHisAddDto> addModelAnalysisArticleAuditHisDtoList);


        /**
         * 更新工价审核记录表信息
         *
         * @param modifyModelAnalysisArticleAuditHisDto 更新工价审核记录表信息
         * @return 更新工价审核记录表信息
         */
        Boolean update(ModelAnalysisArticleAuditHisModifyDto modifyModelAnalysisArticleAuditHisDto);


        /**
         * 删除工价审核记录表信息
         *
         * @param id 工价审核记录表Id
         * @return 删除工价审核记录表信息
         */
        Boolean delete(String id);


        /**
         * 根据工价审核记录表ID查询工价审核记录表信息
         *
         * @param id 工价审核记录表ID
         * @return 根据工价审核记录表ID查询工价审核记录表信息
         */
    ModelAnalysisArticleAuditHis queryById(String id);


        /**
         * 根据条件查询工价审核记录表 信息
         *
         * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
         * @return 工价审核记录表 信息
         */
    ModelAnalysisArticleAuditHis queryByModel(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto);


        /**
         * 查询工价审核记录表列表（不分页）
         *
         * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
         * @return 工价审核记录表列表
         */
        List<ModelAnalysisArticleAuditHis> queryList(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto);


        /**
         * 分页查询工价审核记录表列表
         *
         * @param queryModelAnalysisArticleAuditHisDto 查询工价审核记录表dto
         * @return 工价审核记录表列表
         */
        PageInfo<ModelAnalysisArticleAuditHisViewDto> queryModelAnalysisArticleAuditHisPage(ModelAnalysisArticleAuditHisQueryDto queryModelAnalysisArticleAuditHisDto);

        }
