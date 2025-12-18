package com.cnatii.mom.pdm.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.cnatii.mom.pdm.entity.DevelopProblemItem;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 开发问题汇总明细表 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Mapper
public interface DevelopProblemItemDao extends BaseMapper<DevelopProblemItem> {

    List<DevelopProblemItemViewDto> queryItemList(@Param(Constants.WRAPPER) QueryWrapper<DevelopProblemItem> developProblemItemQueryWrapper);
}
