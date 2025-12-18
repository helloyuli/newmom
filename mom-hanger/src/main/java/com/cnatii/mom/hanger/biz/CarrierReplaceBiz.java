package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.CarrierReplace;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierReplaceModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierReplaceQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂衣架更换表流水信息 服务类
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
public interface CarrierReplaceBiz extends IService<CarrierReplace> {

        /**
         * 新增吊挂衣架更换表流水信息信息
         *
         * @param addCarrierReplaceDto 新增吊挂衣架更换表流水信息信息
         * @return 新增吊挂衣架更换表流水信息信息
         */
        Boolean add(CarrierReplaceAddDto addCarrierReplaceDto);


        /**
         * 批量新增吊挂衣架更换表流水信息信息
         *
         * @param addCarrierReplaceDtoList 批量新增吊挂衣架更换表流水信息信息
         * @return 批量新增吊挂衣架更换表流水信息信息
         */
        Boolean batchAdd(List<CarrierReplaceAddDto> addCarrierReplaceDtoList);


        /**
         * 更新吊挂衣架更换表流水信息信息
         *
         * @param modifyCarrierReplaceDto 更新吊挂衣架更换表流水信息信息
         * @return 更新吊挂衣架更换表流水信息信息
         */
        Boolean update(CarrierReplaceModifyDto modifyCarrierReplaceDto);


        /**
         * 删除吊挂衣架更换表流水信息信息
         *
         * @param id 吊挂衣架更换表流水信息Id
         * @return 删除吊挂衣架更换表流水信息信息
         */
        Boolean delete(String id);


        /**
         * 根据吊挂衣架更换表流水信息ID查询吊挂衣架更换表流水信息信息
         *
         * @param id 吊挂衣架更换表流水信息ID
         * @return 根据吊挂衣架更换表流水信息ID查询吊挂衣架更换表流水信息信息
         */
    CarrierReplace queryById(String id);


        /**
         * 根据条件查询吊挂衣架更换表流水信息 信息
         *
         * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
         * @return 吊挂衣架更换表流水信息 信息
         */
    CarrierReplace queryByModel(CarrierReplaceQueryDto queryCarrierReplaceDto);


        /**
         * 查询吊挂衣架更换表流水信息列表（不分页）
         *
         * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
         * @return 吊挂衣架更换表流水信息列表
         */
        List<CarrierReplace> queryList(CarrierReplaceQueryDto queryCarrierReplaceDto);


        /**
         * 分页查询吊挂衣架更换表流水信息列表
         *
         * @param queryCarrierReplaceDto 查询吊挂衣架更换表流水信息dto
         * @return 吊挂衣架更换表流水信息列表
         */
        PageInfo<CarrierReplaceViewDto> queryCarrierReplacePage(CarrierReplaceQueryDto queryCarrierReplaceDto);

        }
