package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.product.entity.ModelAnalysis;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工 Dao 接口
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
@Mapper
public interface ModelDispatchHangerDao extends BaseMapper<ModelDispatchHanger> {

    /**
     * 查询已派工的记录
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    List<ModelDispatchHangerViewDto> queryArticleList(@Param(Constants.WRAPPER) Wrapper<ModelDispatchHanger> queryWrapper);
}
