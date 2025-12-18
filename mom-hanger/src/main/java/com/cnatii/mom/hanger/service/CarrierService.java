package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerNgCarrierViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerStationCarrierViewDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.entity.Station;
import com.cnatii.mom.hanger.vo.output.CarrierGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 吊挂衣架信息 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
public interface CarrierService {
    /**
     * 新增吊挂衣架信息信息
     *
     * @param addCarrierDto 新增吊挂衣架信息信息
     * @return 新增吊挂衣架信息信息
     */
    String add(HangerCarrierAddDto addCarrierDto);

    /**
     * 查询吊挂衣架信息
     *
     * @param queryCarrierDto 查询吊挂衣架信息
     * @return 查询吊挂衣架信息结果
     */
    PageInfo<HangerCarrierViewDto> queryPage(HangerCarrierQueryDto queryCarrierDto);

    /**
     * 清除衣架信息
     * @param carrierCode
     * @return
     */
    Boolean removeCarrierSingleFlow(String carrierCode);

    /**
     * 清除鸟勾衣架信息
     * @param carrierCode
     * @return
     */
    Boolean storageRemoveCarrierSingleFlow(String carrierCode);

    /**
     * 清楚衣架在轨信息
     *
     * @param carrier
     * @param nextStationId
     * @return
     */
    Boolean removeCarrierOrbit(Carrier carrier, String nextStationId, String nextOrbitCode);
    
    /**
     * 清除衣架在轨信息
     *
     * @param carrierId
     * @param nextSortNum
     * @return
     */
    Boolean upCarrierOprn(String carrierId, Integer nextSortNum);

    /**
     * 根据id查询衣架信息
     *
     * @param id
     * @return
     */
    CarrierGetVo queryById(String id);

    /**
     * 查询站位在途在轨吊挂衣架信息
     *
     * @param queryCarrierDto 查询吊挂衣架信息
     * @return 查询吊挂衣架信息结果
     */
    PageInfo<HangerCarrierViewDto> queryRouteInorbitCarrierPage(HangerCarrierQueryDto queryCarrierDto);

    /**
     * 更新吊挂衣架信息信息
     *
     * @param carrier
     * @param station
     */
    void updateCarrierDo(Carrier carrier, Station station);

    /**
     * 更新下一站
     *
     * @param carrierId
     * @param nextProcessCode
     * @return
     */
    Boolean updateNextProcessCode(String carrierId, String nextProcessCode);


    /**
     * 解锁吊挂衣架信息
     *
     * @param modifyDto
     * @return
     */
    Boolean unlockCarrier(HangerCarrierModifyDto modifyDto);
}
