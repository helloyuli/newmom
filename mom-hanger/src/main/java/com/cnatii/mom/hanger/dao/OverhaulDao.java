package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.entity.Overhaul;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 吊挂检修表 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Mapper
public interface OverhaulDao extends BaseMapper<Overhaul> {

    /**
     * 关联查询吊挂检修表信息
     *
     * @param overhaulQueryVo
     * @return
     */
    List<OverhaulViewDto> queryOverhaul(OverhaulQueryDto overhaulQueryVo);


    /**
     * 按天查询维修次数
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    List<OverhaulViewDto> queryRepairNumByDay(@Param(Constants.WRAPPER) Wrapper<Overhaul> queryWrapper);


    /**
     * 查询单流计数
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    OverhaulViewDto querySingleFlowCount(@Param(Constants.WRAPPER) Wrapper<Overhaul> queryWrapper);


    /**
     * 按产线主键查询单个流
     *
     * @param queryWrapper 查询包装器
     * @return {@link List }<{@link OverhaulViewDto }>
     */
    List<OverhaulViewDto> querySingleFlowByLineId(@Param(Constants.WRAPPER) Wrapper<Overhaul> queryWrapper);

}
