package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskProocessViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 款式打样任务流程配置表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper
public interface ModelSamplingTaskProocessDao extends BaseMapper<ModelSamplingTaskProocess> {

    List<ModelSamplingTaskProocess> queryMySamplingTaskPage(ModelSamplingTaskProocessQueryDto build);

    /**
     * 查询任务和流程分页(特殊处理字段)
     *
     * @param queryWrapper
     * @return
     */
    List<ModelSamplingTaskProocess> queryTaskAndProocessPage(@Param(Constants.WRAPPER) Wrapper<ModelSamplingTaskProocess> queryWrapper);

    /**
     * 流程节点和开发订单联查
     *
     * @param queryWrapper 条件
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     */
    List<ModelSamplingTaskProocessViewDto> queryTaskAndOrderGroupPage(@Param(Constants.WRAPPER) QueryWrapper<ModelSamplingTaskProocess> queryWrapper);

    /**
     *  查询任务和流程分页(特殊处理字段)
     *
     * @param queryWrapper 条件
     * @return {@link List }<{@link ModelSamplingTaskProocessViewDto }>
     */
    List<ModelSamplingTaskProocessViewDto> queryArticleNoTaskAndProcessPage(@Param(Constants.WRAPPER) QueryWrapper<ModelSamplingTaskProocess> queryWrapper);

    List<ModelSamplingTaskProocessViewDto> queryTaskLeftProcessList(@Param(Constants.WRAPPER) Wrapper<ModelSamplingTaskProocess> queryWrapper);
}
