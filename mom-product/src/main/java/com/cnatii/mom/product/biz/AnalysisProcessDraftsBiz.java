package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.AnalysisProcessDrafts;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.AnalysisProcessDraftsAddDto;
import com.cnatii.mom.common.product.dto.modify.AnalysisProcessDraftsModifyDto;
import com.cnatii.mom.common.product.dto.query.AnalysisProcessDraftsQueryDto;
import com.cnatii.mom.common.product.dto.view.AnalysisProcessDraftsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工序分析草稿箱表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-05-23
 */
public interface AnalysisProcessDraftsBiz extends IService<AnalysisProcessDrafts> {

        /**
         * 新增工序分析草稿箱表信息
         *
         * @param addAnalysisProcessDraftsDto 新增工序分析草稿箱表信息
         * @return 新增工序分析草稿箱表信息
         */
        Boolean add(AnalysisProcessDraftsAddDto addAnalysisProcessDraftsDto);


        /**
         * 批量新增工序分析草稿箱表信息
         *
         * @param addAnalysisProcessDraftsDtoList 批量新增工序分析草稿箱表信息
         * @return 批量新增工序分析草稿箱表信息
         */
        Boolean batchAdd(List<AnalysisProcessDraftsAddDto> addAnalysisProcessDraftsDtoList);


        /**
         * 更新工序分析草稿箱表信息
         *
         * @param modifyAnalysisProcessDraftsDto 更新工序分析草稿箱表信息
         * @return 更新工序分析草稿箱表信息
         */
        Boolean update(AnalysisProcessDraftsModifyDto modifyAnalysisProcessDraftsDto);


        /**
         * 删除工序分析草稿箱表信息
         *
         * @param id 工序分析草稿箱表Id
         * @return 删除工序分析草稿箱表信息
         */
        Boolean delete(String id);


        /**
         * 根据工序分析草稿箱表ID查询工序分析草稿箱表信息
         *
         * @param id 工序分析草稿箱表ID
         * @return 根据工序分析草稿箱表ID查询工序分析草稿箱表信息
         */
    AnalysisProcessDrafts queryById(String id);


        /**
         * 根据条件查询工序分析草稿箱表 信息
         *
         * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
         * @return 工序分析草稿箱表 信息
         */
    AnalysisProcessDrafts queryByModel(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto);


        /**
         * 查询工序分析草稿箱表列表（不分页）
         *
         * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
         * @return 工序分析草稿箱表列表
         */
        List<AnalysisProcessDrafts> queryList(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto);


        /**
         * 分页查询工序分析草稿箱表列表
         *
         * @param queryAnalysisProcessDraftsDto 查询工序分析草稿箱表dto
         * @return 工序分析草稿箱表列表
         */
        PageInfo<AnalysisProcessDraftsViewDto> queryAnalysisProcessDraftsPage(AnalysisProcessDraftsQueryDto queryAnalysisProcessDraftsDto);

        }
