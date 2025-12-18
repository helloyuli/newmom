package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 开发订单货号表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
@Mapper
public interface ModelDevelopOrderGroupDao extends BaseMapper<ModelDevelopOrderGroup> {

    /**
     * 查询任务和分组页面
     *
     * @param queryWrapper 查询条件
     * @return 结果集
     */
    List<ModelDevelopOrderGroup> queryTaskAndGroupPage(@Param(Constants.WRAPPER) QueryWrapper<ModelDevelopOrderGroup> queryWrapper);
}
