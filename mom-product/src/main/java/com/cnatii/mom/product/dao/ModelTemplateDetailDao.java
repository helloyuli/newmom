package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.product.entity.ModelTemplateDetail;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 模板管理明细表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@Mapper
public interface ModelTemplateDetailDao extends BaseMapper<ModelTemplateDetail> {

    /**
     * 查询模板明细报表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link ModelTemplateDetailViewDto }>
     */
    List<ModelTemplateDetailViewDto> queryReportPage(@Param(Constants.WRAPPER) Wrapper<ModelTemplateDetail> queryWrapper);
}
