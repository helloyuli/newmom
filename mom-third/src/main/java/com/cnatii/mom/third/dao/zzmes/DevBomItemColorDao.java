package com.cnatii.mom.third.dao.zzmes;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.third.entity.zzmes.DevBomItemColorEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-23
 */
@Mapper
@InterceptorIgnore(tenantLine = "true")
public interface DevBomItemColorDao extends BaseMapper<DevBomItemColorEntity> {

}
