package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.hanger.entity.Carrier;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 吊挂衣架信息 Dao 接口
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Mapper
public interface CarrierDao extends BaseMapper<Carrier> {
    /**
     * 通过站位查询在途在轨衣架
     * @param stationId 站位id
     * @return 衣架列表
     */
    List<Carrier> queryStationCarrier(@Param("stationId") String stationId);

    void updateCarrierUpdateTime(@Param("id") String id, @Param("updateTime") String updateTime);
}
