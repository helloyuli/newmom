package com.cnatii.mom.hanger.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂衣架信息 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
public interface CarrierBiz extends IService<Carrier> {

    /**
     * 新增吊挂衣架信息信息
     *
     * @param addCarrierDto 新增吊挂衣架信息信息
     * @return 新增吊挂衣架信息信息
     */
    String add(HangerCarrierAddDto addCarrierDto);


    /**
     * 批量新增吊挂衣架信息信息
     *
     * @param addCarrierDtoList 批量新增吊挂衣架信息信息
     * @return 批量新增吊挂衣架信息信息
     */
    Boolean batchAdd(List<HangerCarrierAddDto> addCarrierDtoList);


    /**
     * 更新吊挂衣架信息信息
     *
     * @param modifyCarrierDto 更新吊挂衣架信息信息
     * @return 更新吊挂衣架信息信息
     */
    Boolean update(HangerCarrierModifyDto modifyCarrierDto);

    void updateTime(HangerCarrierModifyDto modifyCarrierDto);


    /**
     * 删除吊挂衣架信息信息
     *
     * @param id 吊挂衣架信息Id
     * @return 删除吊挂衣架信息信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂衣架信息ID查询吊挂衣架信息信息
     *
     * @param id 吊挂衣架信息ID
     * @return 根据吊挂衣架信息ID查询吊挂衣架信息信息
     */
    Carrier queryById(String id);


    /**
     * 根据条件查询吊挂衣架信息 信息
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息 信息
     */
    Carrier queryByModel(HangerCarrierQueryDto queryCarrierDto);


    /**
     * 查询吊挂衣架信息列表（不分页）
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息列表
     */
    List<Carrier> queryList(HangerCarrierQueryDto queryCarrierDto);


    /**
     * 分页查询吊挂衣架信息列表
     *
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 吊挂衣架信息列表
     */
    PageInfo<HangerCarrierViewDto> queryCarrierPage(HangerCarrierQueryDto queryCarrierDto);

    /**
     * 通过站位查询在途在轨衣架
     * @param queryCarrierDto 查询吊挂衣架信息dto
     * @return 衣架列表
     */
    PageInfo<HangerCarrierViewDto> queryStationCarrier(HangerCarrierQueryDto queryCarrierDto);

    /**
     * 鸟勾存储站衣架库存管理信息列表
     * @param queryCarrierDto
     */
    List<Carrier> queryInventoryModelList(HangerCarrierQueryDto queryCarrierDto);
}
