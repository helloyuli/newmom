package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.hanger.dto.query.OverhaulFlawQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulFlawViewDto;
import com.cnatii.mom.hanger.entity.OverhaulFlaw;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 检修疵点记录表 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Mapper
public interface OverhaulFlawDao extends BaseMapper<OverhaulFlaw> {
    /**
     * 根据产线和创建时间查询疵点记录表
     *
     * @param overhaulFlawQueryDto
     * @return
     */
    List<OverhaulFlawViewDto> getOverhaulFlawByLineIdAndCreateTime(OverhaulFlawQueryDto overhaulFlawQueryDto);


}
