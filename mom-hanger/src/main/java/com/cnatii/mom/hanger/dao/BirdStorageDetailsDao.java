package com.cnatii.mom.hanger.dao;

import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别) Dao 接口
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Mapper
public interface BirdStorageDetailsDao extends BaseMapper<BirdStorageDetails> {

}
