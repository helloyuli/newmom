package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.crop.entity.Supermarket;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 裁片超市 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
@Mapper
public interface SupermarketDao extends BaseMapper<Supermarket> {

}
