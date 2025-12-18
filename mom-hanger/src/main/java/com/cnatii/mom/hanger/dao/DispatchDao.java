package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.hanger.entity.Dispatch;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 派工主表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper
public interface DispatchDao extends BaseMapper<Dispatch> {

    /**
     * 查询报工列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link DispatchViewDto }>
     */
    List<DispatchViewDto> queryReportList(@Param(Constants.WRAPPER) Wrapper<Dispatch> queryWrapper);
}
