package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.StationOrbitAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StationOrbitModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StationOrbitQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StationOrbitViewDto;
import com.cnatii.mom.hanger.entity.StationOrbit;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂站位轨道配置 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-12-12
 */
public interface StationOrbitBiz extends IService<StationOrbit> {

    /**
     * 新增吊挂站位轨道配置信息
     *
     * @param addStationOrbitDto 新增吊挂站位轨道配置信息
     * @return 新增吊挂站位轨道配置信息
     */
    Boolean add(StationOrbitAddDto addStationOrbitDto);


    /**
     * 批量新增吊挂站位轨道配置信息
     *
     * @param addStationOrbitDtoList 批量新增吊挂站位轨道配置信息
     * @return 批量新增吊挂站位轨道配置信息
     */
    Boolean batchAdd(List<StationOrbitAddDto> addStationOrbitDtoList);


    /**
     * 更新吊挂站位轨道配置信息
     *
     * @param modifyStationOrbitDto 更新吊挂站位轨道配置信息
     * @return 更新吊挂站位轨道配置信息
     */
    Boolean update(StationOrbitModifyDto modifyStationOrbitDto);


    /**
     * 删除吊挂站位轨道配置信息
     *
     * @param id 吊挂站位轨道配置Id
     * @return 删除吊挂站位轨道配置信息
     */
    Boolean delete(String id);

    /**
     * 根据吊挂站位ID删除吊
     *
     * @param stationId
     * @return
     */
    Boolean deleteByStationId(String stationId);


    /**
     * 根据吊挂站位轨道配置ID查询吊挂站位轨道配置信息
     *
     * @param id 吊挂站位轨道配置ID
     * @return 根据吊挂站位轨道配置ID查询吊挂站位轨道配置信息
     */
    StationOrbit queryById(String id);


    /**
     * 根据条件查询吊挂站位轨道配置 信息
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置 信息
     */
    StationOrbit queryByModel(StationOrbitQueryDto queryStationOrbitDto);


    /**
     * 查询吊挂站位轨道配置列表（不分页）
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置列表
     */
    List<StationOrbit> queryList(StationOrbitQueryDto queryStationOrbitDto);


    /**
     * 分页查询吊挂站位轨道配置列表
     *
     * @param queryStationOrbitDto 查询吊挂站位轨道配置dto
     * @return 吊挂站位轨道配置列表
     */
    PageInfo<StationOrbitViewDto> queryStationOrbitPage(StationOrbitQueryDto queryStationOrbitDto);

    /**
     * 更新吊挂站位轨道配置信息
     *
     * @param inOrbitCode
     * @param fullStatus
     * @return
     */
    Integer stationOrbitUpHandfullstatus(String inOrbitCode, String fullStatus);

    /**
     * 更新吊挂站位轨道配置信息
     *
     * @param inOrbitId
     * @param fullStatus
     * @return
     */
    Integer stationOrbitUpHandLoadstatus(String inOrbitId, String fullStatus);

    /**
     * 查询轨道在轨道内的载重
     *
     * @param inOrbitCode
     * @param updateTime
     * @return
     */
    Integer queryOrbitOntrckVolm(String inOrbitCode, String updateTime);

    /**
     * 查询轨道在轨道内的在途载重
     *
     * @param inOrbitCode
     * @param updateTime
     * @return
     */
    Integer queryOrbitOntransitVolm(String inOrbitCode, String updateTime);

    /**
     * 更新轨道在轨道内的载重
     *
     * @param orbitId
     */
    void updateCarrierCountIn(String orbitId);
}
