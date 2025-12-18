package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.CuttingPriceMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.CuttingPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.CuttingPriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.CuttingPriceMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface CuttingPriceMaintainBiz extends IService<CuttingPriceMaintain> {

        /**
         * 新增裁剪单价维护表信息
         *
         * @param addCuttingPriceMaintainDto 新增裁剪单价维护表信息
         * @return 新增裁剪单价维护表信息
         */
        Boolean add(CuttingPriceMaintainAddDto addCuttingPriceMaintainDto);


        /**
         * 批量新增裁剪单价维护表信息
         *
         * @param addCuttingPriceMaintainDtoList 批量新增裁剪单价维护表信息
         * @return 批量新增裁剪单价维护表信息
         */
        Boolean batchAdd(List<CuttingPriceMaintainAddDto> addCuttingPriceMaintainDtoList);


        /**
         * 更新裁剪单价维护表信息
         *
         * @param modifyCuttingPriceMaintainDto 更新裁剪单价维护表信息
         * @return 更新裁剪单价维护表信息
         */
        Boolean update(CuttingPriceMaintainModifyDto modifyCuttingPriceMaintainDto);


        /**
         * 删除裁剪单价维护表信息
         *
         * @param id 裁剪单价维护表Id
         * @return 删除裁剪单价维护表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪单价维护表ID查询裁剪单价维护表信息
         *
         * @param id 裁剪单价维护表ID
         * @return 根据裁剪单价维护表ID查询裁剪单价维护表信息
         */
    CuttingPriceMaintain queryById(String id);


        /**
         * 根据条件查询裁剪单价维护表 信息
         *
         * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
         * @return 裁剪单价维护表 信息
         */
    CuttingPriceMaintain queryByModel(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto);


        /**
         * 查询裁剪单价维护表列表（不分页）
         *
         * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
         * @return 裁剪单价维护表列表
         */
        List<CuttingPriceMaintain> queryList(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto);


        /**
         * 分页查询裁剪单价维护表列表
         *
         * @param queryCuttingPriceMaintainDto 查询裁剪单价维护表dto
         * @return 裁剪单价维护表列表
         */
        PageInfo<CuttingPriceMaintainViewDto> queryCuttingPriceMaintainPage(CuttingPriceMaintainQueryDto queryCuttingPriceMaintainDto);

        }
