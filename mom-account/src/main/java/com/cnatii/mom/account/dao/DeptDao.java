package com.cnatii.mom.account.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.account.entity.Dept;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 部门表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper
public interface DeptDao extends BaseMapper<Dept> {

}
