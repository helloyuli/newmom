package com.cnatii.mom.system.dao;

import com.cnatii.mom.system.entity.Message;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 消息通知表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2024-06-26
 */
@Mapper
public interface MessageDao extends BaseMapper<Message> {

        }
