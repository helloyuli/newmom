package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * 裁片超市详情 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Mapper
public interface SupermarketDetailDao extends BaseMapper<SupermarketDetail> {
    /**
     * 组合自定义查询出入库明细
     *
     * @param queryDetailDto
     * @return
     */
    List<CropSupermarketDetailViewDto> selectListComb(CropSupermarketDetailQueryDto queryDetailDto);
}
