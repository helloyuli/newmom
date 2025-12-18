package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.product.entity.ModelAnalysisProcess;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Mapper
public interface ModelAnalysisProcessDao extends BaseMapper<ModelAnalysisProcess> {

    /**
     * 查询列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelAnalysisProcessViewDto }>
     */
    List<ModelAnalysisProcessViewDto> querySimpleList(@Param(Constants.WRAPPER) Wrapper<ModelAnalysisProcess> queryWrapper);
}
