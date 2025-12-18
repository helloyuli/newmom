package com.cnatii.mom.data.dao;

import com.cnatii.mom.data.entity.Topic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 业务板块库 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper
public interface TopicDao extends BaseMapper<Topic> {

        }
