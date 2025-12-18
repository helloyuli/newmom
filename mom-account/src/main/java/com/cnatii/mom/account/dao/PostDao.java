package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.account.entity.Post;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 岗位 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper
public interface PostDao extends BaseMapper<Post> {

}
