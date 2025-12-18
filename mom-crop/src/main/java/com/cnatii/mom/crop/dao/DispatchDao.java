package com.cnatii.mom.crop.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.crop.entity.Dispatch;
import com.cnatii.mom.crop.vo.output.DispatchListSummaryVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 裁片收发 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@Mapper
public interface DispatchDao extends BaseMapper<Dispatch> {

    DispatchListSummaryVo queryListSummary(@Param(Constants.WRAPPER) QueryWrapper<Dispatch> buildFormQueryWrapper);


}
