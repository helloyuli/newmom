package com.cnatii.mom.third.dao;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.third.entity.WageRoutePrice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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
public interface WageRoutePriceDao extends BaseMapper<WageRoutePrice> {

    /**
     * 跟据货号更新数据
     */
    int updateOldDataByArticleNo(@Param("articleNo") String articleNo, @Param("updateDatetime") Long updateDatetime);
}
