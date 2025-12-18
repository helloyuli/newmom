package com.cnatii.mom.hanger.service;


import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierReplaceQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 吊挂衣架更换表流水信息 服务类
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
public interface CarrierReplaceService {

    /**
     * 查询吊挂衣架更换流水信息
     *
     * @param queryCarrierReplaceDto 查询吊挂衣架更换流水查询框
     * @return 查询吊挂衣架更换流水信息列表
     */
    PageInfo<CarrierReplaceViewDto> queryPage(CarrierReplaceQueryDto queryCarrierReplaceDto);

    /**
     * 替换衣架
     * @param addCarrierReplaceDto 提交衣架数据
     * @return 成功
     */
    Boolean replaceCarrier(CarrierReplaceAddDto addCarrierReplaceDto);
}
