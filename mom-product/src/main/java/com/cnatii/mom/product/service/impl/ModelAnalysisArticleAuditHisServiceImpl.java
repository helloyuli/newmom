package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.product.AnalysisArticleHisActionType;
import com.cnatii.mom.common.enums.product.AnalysisArticleHisType;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleAuditHisViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisArticleAuditHisBiz;
import com.cnatii.mom.product.service.ModelAnalysisArticleAuditHisService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 工价审核记录表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-25
 */
@Service
public class ModelAnalysisArticleAuditHisServiceImpl implements ModelAnalysisArticleAuditHisService {


    @Resource
    private ModelAnalysisArticleAuditHisBiz biz;

    /**
     * 分页查询审核日志
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelAnalysisArticleAuditHisViewDto }>
     */
    @Override
    public PageInfo<ModelAnalysisArticleAuditHisViewDto> queryPage(ModelAnalysisArticleAuditHisQueryDto queryDto) {

        PageInfo<ModelAnalysisArticleAuditHisViewDto> pageInfo = biz.queryModelAnalysisArticleAuditHisPage(queryDto);
        if (pageInfo == null) {
            return null;
        }
        initListResult(pageInfo.getList());
        return pageInfo;
    }


    /**
     * 初始化历史查询列表
     *
     * @param list 列表
     */
    private void initListResult(List<ModelAnalysisArticleAuditHisViewDto> list){
        if (CollUtil.isNotEmpty(list)) {
            for (ModelAnalysisArticleAuditHisViewDto viewDto : list) {
                viewDto.setTypeName(AnalysisArticleHisType.getNameByCode(viewDto.getType()));
                viewDto.setActionTypeName(AnalysisArticleHisActionType.getNameByCode(viewDto.getActionType()));
            }
        }
    }
}
