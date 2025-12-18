package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisViewDto;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式工序法分析表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Mapper
public interface ModelAnalysisDao extends BaseMapper<ModelAnalysis> {


    /**
     * 查询货号维度的款式工序分析数据
     *
     * @param queryWrapper 查询包装器
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    List<ModelAnalysisViewDto> queryArticleList(@Param(Constants.WRAPPER) Wrapper<ModelAnalysis> queryWrapper);


    /**
     * 工价创建分页查询
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelAnalysisViewDto }>
     */
    List<ModelAnalysisViewDto> queryPriceCreatePage(@Param(Constants.WRAPPER) Wrapper<ModelAnalysis> queryWrapper);

    /**
     * 查询作物价创建分页
     *
     * @param modelAnalysisQueryWrapper 查询包装器
     * @return {@link List}<{@link ModelAnalysisViewDto}>
     */
    List<ModelAnalysisViewDto> queryCropPriceCreatePage(@Param(Constants.WRAPPER) QueryWrapper<ModelAnalysis> modelAnalysisQueryWrapper);

    /**
     * 查询版本货号维度的款式工序分析数据
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelAnalysisViewDto }>
     */
    List<ModelAnalysisViewDto> queryVersionArticleList(@Param(Constants.WRAPPER) Wrapper<ModelAnalysis> queryWrapper);
}
