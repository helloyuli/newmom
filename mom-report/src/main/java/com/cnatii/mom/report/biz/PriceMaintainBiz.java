package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.PriceMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.PriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.PriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.PriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.PriceMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 验片单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface PriceMaintainBiz extends IService<PriceMaintain> {

        /**
         * 新增验片单价维护表信息
         *
         * @param addPriceMaintainDto 新增验片单价维护表信息
         * @return 新增验片单价维护表信息
         */
        Boolean add(PriceMaintainAddDto addPriceMaintainDto);


        /**
         * 批量新增验片单价维护表信息
         *
         * @param addPriceMaintainDtoList 批量新增验片单价维护表信息
         * @return 批量新增验片单价维护表信息
         */
        Boolean batchAdd(List<PriceMaintainAddDto> addPriceMaintainDtoList);


        /**
         * 更新验片单价维护表信息
         *
         * @param modifyPriceMaintainDto 更新验片单价维护表信息
         * @return 更新验片单价维护表信息
         */
        Boolean update(PriceMaintainModifyDto modifyPriceMaintainDto);


        /**
         * 删除验片单价维护表信息
         *
         * @param id 验片单价维护表Id
         * @return 删除验片单价维护表信息
         */
        Boolean delete(String id);


        /**
         * 根据验片单价维护表ID查询验片单价维护表信息
         *
         * @param id 验片单价维护表ID
         * @return 根据验片单价维护表ID查询验片单价维护表信息
         */
    PriceMaintain queryById(String id);


        /**
         * 根据条件查询验片单价维护表 信息
         *
         * @param queryPriceMaintainDto 查询验片单价维护表dto
         * @return 验片单价维护表 信息
         */
    PriceMaintain queryByModel(PriceMaintainQueryDto queryPriceMaintainDto);


        /**
         * 查询验片单价维护表列表（不分页）
         *
         * @param queryPriceMaintainDto 查询验片单价维护表dto
         * @return 验片单价维护表列表
         */
        List<PriceMaintain> queryList(PriceMaintainQueryDto queryPriceMaintainDto);


        /**
         * 分页查询验片单价维护表列表
         *
         * @param queryPriceMaintainDto 查询验片单价维护表dto
         * @return 验片单价维护表列表
         */
        PageInfo<PriceMaintainViewDto> queryPriceMaintainPage(PriceMaintainQueryDto queryPriceMaintainDto);

        }
