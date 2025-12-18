package com.cnatii.mom.account.dao;

import com.cnatii.mom.account.entity.Tenant;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 租户表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Mapper
public interface TenantDao extends BaseMapper<Tenant> {

        }
