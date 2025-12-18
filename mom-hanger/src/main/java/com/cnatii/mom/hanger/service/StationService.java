package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HangerStationAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerStationModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerStationQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationViewDto;
import com.cnatii.mom.hanger.entity.Station;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 吊挂站位管理 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-23
 */
public interface StationService {

    /**
     * 新增吊挂站位
     * @param addDto 新增dto
     * @return 处理结果
     */
    Boolean add(HangerStationAddDto addDto);

    /**
     * 修改吊挂站位
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    Boolean update(HangerStationModifyDto modifyDto);

    /**
     * 按照条件查询站位列表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    PageInfo<HangerStationViewDto> queryStationPage(HangerStationQueryDto queryDto);

    /**
     * 吊挂工位机登录成功回写当前用户信息
     *
     * @param stationId 站位ID
     * @param currentUserId 用户ID
     * @param currentUserName 用户名称
     * @return
     */
    Boolean backStationCurrentUser(String stationId, String currentUserId, String currentUserName, String currentWorkNo, String presentNum);

    /**
     * 吊挂工位机登出成功消除用户信息
     *
     * @param stationId 站位ID
     * @return
     */
    Boolean removeStationCurrentUser(String stationId);

    /**
     * 查询吊挂站位管理列表（不分页）
     *
     * @param queryStationDto 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    List<HangerStationViewDto> queryList(HangerStationQueryDto queryStationDto);

    /**
     * 查询吊挂站位管理列表
     *
     * @param lineId 查询吊挂站位管理vo
     * @return 吊挂站位管理列表
     */
    List<Station> queryListByLine(String lineId);

    /**
     * 根据ID查下衣架信息
     *
     * @param id
     * @return
     */
    HangerStationViewDto queryById(String id);

    /**
     * 删除吊挂站位管理
     *
     * @param id 吊挂站位管理Id
     * @return 删除结果
     */
    Boolean delete(String id);

    /**
     * 清楚吊挂站位登录信息
     *
     * @param stationCode
     */
    void clearStationCurrentUser(String stationCode);



    /**
     * 查询鸟勾库区容量信息
     *
     * @param queryStationDto 查询鸟勾库区容量Dto
     * @return 查询结果
     */
    PageInfo<HangerStationViewDto> queryStationCapacityPage(HangerStationQueryDto queryStationDto);

    /**
     * 鸟勾库区容量 导出
     *
     * @param queryStationDto
     * @param response
     */
    void exportReport(HangerStationQueryDto queryStationDto, HttpServletResponse response);

    /**
     *  导出吊挂站位管理列表
     *
     * @param queryStationDto 查询
     * @param response 回答
     */
    void exportStation(HangerStationQueryDto queryStationDto, HttpServletResponse response);
}
