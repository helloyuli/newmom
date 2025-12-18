package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.crop.dto.view.QualityTestProjectViewDto;
import com.cnatii.mom.crop.entity.QualityTestProject;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 检验项目 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Mapper
public interface QualityTestProjectDao extends BaseMapper<QualityTestProject> {

    /**
     * 根据类型代码查询质检信息列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link QualityTestProjectViewDto }>
     */
    List<QualityTestProjectViewDto> queryListByCode(@Param(Constants.WRAPPER) Wrapper<QualityTestProject> queryWrapper);
}
