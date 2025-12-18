package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.BasicInfoConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 基础信息配置
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-07
 */
@Mapper
public interface BasicInfoConfigDao extends BaseMapper<BasicInfoConfig> {
    @Select("select *" +
            "from data_basic_info_config " +
            "where type='grid' and tenant_id=#{tenantId} and parent_id=#{parentId} and del_flag=0 " +
            "order by sort,id")
    List<BasicInfoConfig> queryListByParentId(@Param("tenantId") String tenantId, @Param("parentId") String parentId);

    @Select("select *" +
            "from data_basic_info_config " +
            "where type='grid' and tenant_id=#{tenantId} " +
            "and parent_id= (select id from data_basic_info_config where code=#{parentCode}  and type='tree' and tenant_id=#{tenantId} and del_flag=0) " +
            "and del_flag=0 " +
            "order by sort,id")
    List<BasicInfoConfig> queryListByParentCode(@Param("tenantId") String tenantId, @Param("parentCode") String parentCode);


}
