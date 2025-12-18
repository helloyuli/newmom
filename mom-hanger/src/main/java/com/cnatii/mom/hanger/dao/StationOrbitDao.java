package com.cnatii.mom.hanger.dao;

import com.cnatii.mom.hanger.entity.StationOrbit;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 吊挂站位轨道配置 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
@Mapper
public interface StationOrbitDao extends BaseMapper<StationOrbit> {
    /**
     * 查询衣架该站位在轨数
     *
     * @param stationId 工位id
     * @param updateTime 往前推天数
     * @return 总数
     */
    Integer queryOrbitOntrckVolm(@Param("inOrbitCode") String stationId, @Param("updateTime") String updateTime);
    
    /**
     * 查询衣架该站位在途数
     *
     * @param inOrbitCode 进轨编码
     * @param updateTime 往前推天数
     * @return 总数
     */
    Integer queryOrbitOntransitVolm(@Param("inOrbitCode") String inOrbitCode, @Param("updateTime") String updateTime);
    
	
    /**
     * 修改站位进轨暂停状态
     *
     * @param inOrbitCode 进轨编号
     * @param fullStatus 状态值
     * @return 领裁数量
     */
    Integer stationOrbitUpHandfullstatus(@Param("inOrbitCode") String inOrbitCode, @Param("fullStatus") String fullStatus);

    /**
     * 修改站位进轨硬满载状态
     *
     * @param inOrbitId 进轨ID
     * @param fullStatus 状态值
     * @return 领裁数量
     */
    Integer stationOrbitUpHandLoadstatus(@Param("inOrbitId") String inOrbitId, @Param("fullStatus") String fullStatus);

    /**
     * 修改站位进轨领裁数量
     *
     * @param id 进轨编号
     * @return 领裁数量
     */
    void updateCarrierCountIn(@Param("id") String id);
}
