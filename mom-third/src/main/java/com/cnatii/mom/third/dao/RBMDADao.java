package com.cnatii.mom.third.dao;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.third.entity.RBMDA;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * Dao 接口
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper
@InterceptorIgnore(tenantLine = "true")
public interface RBMDADao extends BaseMapper<RBMDA> {
    List<RBMDA> getDept(@Param("dayNum") Integer dayNum);
}
