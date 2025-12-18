package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.DoneLogAddDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.Rank;
import com.cnatii.mom.hanger.entity.Station;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂衣架流水表信息 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
public interface CarrierLogService {

    /**
     * 分页查询衣架流水日志信息
     *
     * @param queryCarrierLogDto
     * @return
     */
    PageInfo<CarrierLogViewDto> queryCarrierLogPage(CarrierLogQueryDto queryCarrierLogDto);

    /**
     * 异步更新衣架流水日志和对应的人机流转状态
     *
     * @param carrierCode
     * @param singleFlowCode
     * @param singleFlowId
     * @param rank
     */
    void asyncUpdateCarrierLog(String carrierCode, String singleFlowCode, String singleFlowId, Rank rank);

    /**
     * 添加衣架日志
     *
     * @param r                     衣架号
     * @param stationCode           站位编码
     * @param assignGoalStationCode 指定打战站位编码
     */
    void addCarrierLog(Carrier r, String stationCode, String assignGoalStationCode);

    /**
     * 更新衣架报工日志
     *
     * @param addDtoList 数据列表
     * @param r          衣架号
     */
    void updateCarrierLogDo(List<DoneLogAddDto> addDtoList, Carrier r);

    /**
     * 更新衣架出站日志
     *
     * @param carrierCode 衣架号
     * @param stationCode 站位编码
     * @param destination 目的站位
     */
    void updateCarrierLogOut(String carrierCode, String stationCode, Station destination);

    /**
     * 更新衣架流水日志
     *
     * @param addDtoList 数据列表
     */
    void updateCarrierLog(List<DoneLogAddDto> addDtoList);
}
