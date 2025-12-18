package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisArticleStatus;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 工价创建货号状态表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-06-11
 */
@Mapper
public interface ModelAnalysisArticleStatusDao extends BaseMapper<ModelAnalysisArticleStatus> {

    /**
     * 查询各个货号工价的列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelAnalysisArticleStatusViewDto }>
     */
    List<ModelAnalysisArticleStatusViewDto> queryArticleWagesList(@Param(Constants.WRAPPER) Wrapper<ModelAnalysisArticleStatus> queryWrapper);
}
