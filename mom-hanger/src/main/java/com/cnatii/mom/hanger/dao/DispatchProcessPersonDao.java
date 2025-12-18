package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 派工工序员工表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Mapper
public interface DispatchProcessPersonDao extends BaseMapper<DispatchProcessPerson> {

    /**
     * 查询工序下分配的员工名单列表
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link DispatchProcessPersonViewDto }>
     */
    List<DispatchProcessPersonViewDto> queryProcessExistsPersonList(@Param(Constants.WRAPPER) Wrapper<DispatchProcessPerson> queryWrapper);
}
