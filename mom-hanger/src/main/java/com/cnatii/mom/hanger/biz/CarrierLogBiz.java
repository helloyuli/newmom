package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.common.hanger.dto.add.CarrierLogAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierLogModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierLogViewDto;
import com.cnatii.mom.hanger.entity.CarrierLog;
import com.baomidou.mybatisplus.extension.service.IService;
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
public interface CarrierLogBiz extends IService<CarrierLog> {

    /**
     * 新增吊挂衣架流水表信息信息
     *
     * @param addCarrierLogDto 新增吊挂衣架流水表信息信息
     * @return 新增吊挂衣架流水表信息信息
     */
    String add(CarrierLogAddDto addCarrierLogDto);


    /**
     * 批量新增吊挂衣架流水表信息信息
     *
     * @param addCarrierLogDtoList 批量新增吊挂衣架流水表信息信息
     * @return 批量新增吊挂衣架流水表信息信息
     */
    Boolean batchAdd(List<CarrierLogAddDto> addCarrierLogDtoList);


    /**
     * 更新吊挂衣架流水表信息信息
     *
     * @param modifyCarrierLogDto 更新吊挂衣架流水表信息信息
     * @return 更新吊挂衣架流水表信息信息
     */
    Boolean update(CarrierLogModifyDto modifyCarrierLogDto);


    /**
     * 删除吊挂衣架流水表信息信息
     *
     * @param id 吊挂衣架流水表信息Id
     * @return 删除吊挂衣架流水表信息信息
     */
    Boolean delete(String id);


    /**
     * 根据吊挂衣架流水表信息ID查询吊挂衣架流水表信息信息
     *
     * @param id 吊挂衣架流水表信息ID
     * @return 根据吊挂衣架流水表信息ID查询吊挂衣架流水表信息信息
     */
    CarrierLog queryById(String id);


    /**
     * 根据条件查询吊挂衣架流水表信息 信息
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息 信息
     */
    CarrierLog queryByModel(CarrierLogQueryDto queryCarrierLogDto);


    /**
     * 查询吊挂衣架流水表信息列表（不分页）
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息列表
     */
    List<CarrierLog> queryList(CarrierLogQueryDto queryCarrierLogDto);


    /**
     * 分页查询吊挂衣架流水表信息列表
     *
     * @param queryCarrierLogDto 查询吊挂衣架流水表信息dto
     * @return 吊挂衣架流水表信息列表
     */
    PageInfo<CarrierLogViewDto> queryCarrierLogPage(CarrierLogQueryDto queryCarrierLogDto);

    /**
     * 根据衣架号和单件流ID为空条件查询最新的一条衣架日志记录
     * {
     *    衣架上裁时新增的衣架日志记录表中拿不到单件流信息,
     *    必须绑定之后进行回写逻辑
     * }
     *
     * @param carrierCode
     * @return
     */
    CarrierLog queryLatestByCarrierCode(String carrierCode);
}
