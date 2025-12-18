package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumAlreadyViewDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import com.cnatii.mom.product.entity.MarkerPropBedNum;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表 Dao 接口
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Mapper
public interface MarkerPropBedNumDao extends BaseMapper<MarkerPropBedNum> {

    List<MarkerPropBedNumViewDto> selectBedNum(@Param("productInstructCropId") String productInstructCropId,@Param("batchId") String batchId, @Param("oldArticleNo") String oldArticleNo, @Param("partCode") String partCode, @Param("selectPartCode") String selectPartCode);

    List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmount(String styleId);


    List<MarkerPropBedNumAlreadyViewDto> selectAlreadyMeasureAmountByInstructCropId(String productInstructCropId);

}
