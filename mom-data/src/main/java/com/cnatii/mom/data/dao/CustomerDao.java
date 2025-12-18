package com.cnatii.mom.data.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.data.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 客商档案 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper
public interface CustomerDao extends BaseMapper<Customer> {

}
