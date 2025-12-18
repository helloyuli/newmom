package com.cnatii.mom.third.dao.zzmes;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomSampleDetailDto;
import com.cnatii.mom.third.entity.zzmes.DevBomSampleDetailEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-23
 */
@Mapper
@InterceptorIgnore(tenantLine = "true")
public interface DevBomSampleDetailDao extends BaseMapper<DevBomSampleDetailEntity> {
    /**
     * 获取BOM
     */
    List<ThirdZZMesDevBomSampleDetailDto> getBomSampleDetailByBomId(@Param("bomIdList") List<Long> bomIdList);

}
