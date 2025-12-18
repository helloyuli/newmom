package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.OutsidePriceMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.OutsidePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.OutsidePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.OutsidePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.OutsidePriceMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线外工序单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface OutsidePriceMaintainBiz extends IService<OutsidePriceMaintain> {

        /**
         * 新增线外工序单价维护表信息
         *
         * @param addOutsidePriceMaintainDto 新增线外工序单价维护表信息
         * @return 新增线外工序单价维护表信息
         */
        Boolean add(OutsidePriceMaintainAddDto addOutsidePriceMaintainDto);


        /**
         * 批量新增线外工序单价维护表信息
         *
         * @param addOutsidePriceMaintainDtoList 批量新增线外工序单价维护表信息
         * @return 批量新增线外工序单价维护表信息
         */
        Boolean batchAdd(List<OutsidePriceMaintainAddDto> addOutsidePriceMaintainDtoList);


        /**
         * 更新线外工序单价维护表信息
         *
         * @param modifyOutsidePriceMaintainDto 更新线外工序单价维护表信息
         * @return 更新线外工序单价维护表信息
         */
        Boolean update(OutsidePriceMaintainModifyDto modifyOutsidePriceMaintainDto);


        /**
         * 删除线外工序单价维护表信息
         *
         * @param id 线外工序单价维护表Id
         * @return 删除线外工序单价维护表信息
         */
        Boolean delete(String id);


        /**
         * 根据线外工序单价维护表ID查询线外工序单价维护表信息
         *
         * @param id 线外工序单价维护表ID
         * @return 根据线外工序单价维护表ID查询线外工序单价维护表信息
         */
    OutsidePriceMaintain queryById(String id);


        /**
         * 根据条件查询线外工序单价维护表 信息
         *
         * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
         * @return 线外工序单价维护表 信息
         */
    OutsidePriceMaintain queryByModel(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto);


        /**
         * 查询线外工序单价维护表列表（不分页）
         *
         * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
         * @return 线外工序单价维护表列表
         */
        List<OutsidePriceMaintain> queryList(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto);


        /**
         * 分页查询线外工序单价维护表列表
         *
         * @param queryOutsidePriceMaintainDto 查询线外工序单价维护表dto
         * @return 线外工序单价维护表列表
         */
        PageInfo<OutsidePriceMaintainViewDto> queryOutsidePriceMaintainPage(OutsidePriceMaintainQueryDto queryOutsidePriceMaintainDto);

        }
