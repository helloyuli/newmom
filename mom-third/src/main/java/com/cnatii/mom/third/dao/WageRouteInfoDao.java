package com.cnatii.mom.third.dao;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.third.entity.WageRouteInfo;
import org.apache.ibatis.annotations.Mapper;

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
public interface WageRouteInfoDao extends BaseMapper<WageRouteInfo> {

}
