package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;

import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationCarrierViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.hanger.entity.Station;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂站位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface StationBiz extends IService<Station> {

    /**
     * 新增吊挂站位管理信息
     *
     * @param addStationDto 新增吊挂站位管理信息
     * @return 新增吊挂站位管理信息
     */
    String add(HangerStationAddDto addStationDto);


    /**
     * 批量新增吊挂站位管理信息
     *
     * @param addStationDtoList 批量新增吊挂站位管理信息
     * @return 批量新增吊挂站位管理信息
     */
    Boolean batchAdd(List<HangerStationAddDto> addStationDtoList);


    /**
     * 更新吊挂站位管理信息
     *
     * @param modifyStationDto 更新吊挂站位管理信息
     * @return 更新吊挂站位管理信息
     */
    Boolean update(HangerStationModifyDto modifyStationDto);


    /**
     * 删除吊挂站位管理信息
     *
     * @param id 吊挂站位管理Id
     * @return 删除吊挂站位管理信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂站位管理ID查询吊挂站位管理信息
     *
     * @param id 吊挂站位管理ID
     * @return 根据吊挂站位管理ID查询吊挂站位管理信息
     */
    Station queryById(String id);


    /**
     * 根据条件查询吊挂站位管理 信息
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理 信息
     */
    Station queryByModel(HangerStationQueryDto queryStationDto);


    /**
     * 查询吊挂站位管理列表（不分页）
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理列表
     */
    List<Station> queryList(HangerStationQueryDto queryStationDto);


    /**
     * 分页查询吊挂站位管理列表
     *
     * @param queryStationDto 查询吊挂站位管理dto
     * @return 吊挂站位管理列表
     */
    PageInfo<HangerStationViewDto> queryStationPage(HangerStationQueryDto queryStationDto);

    /**
     * 根据条件更新站位数据
     *
     * @param station
     * @return
     */
    Boolean updateByParam(Station station);

    Integer stationUpHandfullstatus(String stationCode, String fullStatus);
    
    Integer queryOntrckVolm(String stationId, String updateTime);
    Integer queryOntransitVolm(String stationId, String updateTime);
    
    Integer queryOntrckVolmNottime(String stationId);
    Integer queryOntransitVolmNottime(String stationId);

    void updateCarrierCountIn(String stationId);
}
