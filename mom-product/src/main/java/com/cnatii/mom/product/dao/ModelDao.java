package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.entity.Model;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 款式基础信息 Dao 接口
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Mapper
public interface ModelDao extends BaseMapper<Model> {

    List<ModelViewDto> selectOrderStatisticList(@Param(Constants.WRAPPER) QueryWrapper<Model> modelQueryWrapper);

    List<ModelViewDto> statisticsPage(@Param(Constants.WRAPPER)  QueryWrapper<Model> queryWrapper);

    @Select("select max(reproduce_times) from " +
            "product_model where model_code=#{modelCode} " +
            "and stage_dictionary_detail_code=#{stageDictionaryDetailCode}")
    Integer queryMaxReproduceTimes(@Param("modelCode") String modelCode, @Param("stageDictionaryDetailCode") String stageDictionaryDetailCode);





}
