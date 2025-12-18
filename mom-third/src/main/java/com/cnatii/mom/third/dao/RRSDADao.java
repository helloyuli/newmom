package com.cnatii.mom.third.dao;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.third.dto.wage.ThirdUserSyncDto;
import com.cnatii.mom.third.entity.RRSDA;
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
public interface RRSDADao extends BaseMapper<RRSDA> {
    List<ThirdUserSyncDto> getPersonByUser(@Param("dayNum") Integer dayNum);
}
