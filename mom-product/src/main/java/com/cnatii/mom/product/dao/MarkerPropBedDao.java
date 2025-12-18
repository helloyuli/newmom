package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedViewDto;
import com.cnatii.mom.product.entity.MarkerPropBed;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 唛架床次表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface MarkerPropBedDao extends BaseMapper<MarkerPropBed> {

    List<MarkerPropBedViewDto> selectBed(@Param("productInstructCropId") String productInstructCropId,@Param("batchId") String batchId, @Param("oldArticleNo") String oldArticleNo, @Param("partCode") String partCode,@Param("selectPartCode") String selectPartCode);


    /**
     * 获取总数
     *
     * @param queryWrapper 查询条件
     * @return 总数
     */
    long totalCount(@Param(Constants.WRAPPER) QueryWrapper<MarkerPropBed> queryWrapper);

    /**
     * 获取所有床次
     *
     * @param queryWrapper 查询条件
     * @return 床次
     */
    List<Integer> allBedCode(@Param(Constants.WRAPPER) QueryWrapper<MarkerPropBed> queryWrapper);

    List<MarkerPropBed> getAllMarkerPropBed(@Param(Constants.WRAPPER)  QueryWrapper<MarkerPropBed> queryWrapper);

}
