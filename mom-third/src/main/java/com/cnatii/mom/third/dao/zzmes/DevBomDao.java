package com.cnatii.mom.third.dao.zzmes;

import com.baomidou.mybatisplus.annotation.InterceptorIgnore;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZPlanColorSizeDto;
import com.cnatii.mom.third.entity.zzmes.DevBomEntity;
import com.cnatii.mom.third.vo.input.ZZMesPlanOrderParam;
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
public interface DevBomDao extends BaseMapper<DevBomEntity> {
    /**
     * 获取BOM
     */
    List<ThirdZZMesDevBomDto> getBomInfoByUpdateTime(@Param("param") ZZMesPlanOrderParam param);

    /**
     * 获取BOMID
     */
    List<Long> getBomIdsByOrderId(@Param("orderIdList") List<Long> orderIdList);

    /**
     * 获取BOM
     */
    List<ThirdZZMesDevBomDto> getBomInfoById(@Param("bomIdList") List<Long> bomIdList);

    /**
     * 获取BOM
     */
    List<ThirdZZPlanColorSizeDto> getBomSizeByOrderId(@Param("orderIdList") List<Long> orderIdList);
}
