package com.cnatii.mom.hanger.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cnatii.mom.hanger.entity.Station;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 吊挂站位管理 Dao 接口
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
@Mapper
public interface StationDao extends BaseMapper<Station> {
	
    /**
     * 查询衣架该站位在轨数
     *
     * @param stationId 工位id
     * @param updateTime 往前推天数
     * @return 总数
     */
    Integer queryOntrckVolm(@Param("stationId") String stationId, @Param("updateTime") String updateTime);
    
    /**
     * 查询衣架该站位在途数
     *
     * @param stationId 工位id
     * @param updateTime 往前推天数
     * @return 总数
     */
    Integer queryOntransitVolm(@Param("stationId") String stationId, @Param("updateTime") String updateTime);

    /**
     * 查询鸟勾衣架该站位在轨数
     *
     * @param stationId 工位id
     * @return 总数
     */
    Integer queryOntrckVolmNottime(@Param("stationId") String stationId);

    /**
     * 查询鸟勾衣架该站位在途数
     *
     * @param stationId 工位id
     * @return 总数
     */
    Integer queryOntransitVolmNottime(@Param("stationId") String stationId);


    /**
     * 修改工位总计衣架数刷新
     * @param stationId  工位id
     * @param updateTime 往前推天数
     * @return 成功失败
     */
    Integer currvoumUpSum(@Param("stationId") String stationId, @Param("updateTime") String updateTime);


    /**
     * 修改工位硬满状态
     *
     * @param stationCode 站位编号
     * @param fullStatus 更新属性值
     * @return 成功失败
     */
    Integer stationUpHandfullstatus(@Param("stationCode") String stationCode, @Param("fullStatus") String fullStatus);

    void updateCarrierCountIn(@Param("id") String id);
}
