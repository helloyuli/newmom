package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.BundlePriceMaintain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.BundlePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.modify.BundlePriceMaintainModifyDto;
import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import com.cnatii.mom.common.report.dto.view.BundlePriceMaintainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 车捆条单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface BundlePriceMaintainBiz extends IService<BundlePriceMaintain> {

        /**
         * 新增车捆条单价维护表信息
         *
         * @param addBundlePriceMaintainDto 新增车捆条单价维护表信息
         * @return 新增车捆条单价维护表信息
         */
        Boolean add(BundlePriceMaintainAddDto addBundlePriceMaintainDto);


        /**
         * 批量新增车捆条单价维护表信息
         *
         * @param addBundlePriceMaintainDtoList 批量新增车捆条单价维护表信息
         * @return 批量新增车捆条单价维护表信息
         */
        Boolean batchAdd(List<BundlePriceMaintainAddDto> addBundlePriceMaintainDtoList);


        /**
         * 更新车捆条单价维护表信息
         *
         * @param modifyBundlePriceMaintainDto 更新车捆条单价维护表信息
         * @return 更新车捆条单价维护表信息
         */
        Boolean update(BundlePriceMaintainModifyDto modifyBundlePriceMaintainDto);


        /**
         * 删除车捆条单价维护表信息
         *
         * @param id 车捆条单价维护表Id
         * @return 删除车捆条单价维护表信息
         */
        Boolean delete(String id);


        /**
         * 根据车捆条单价维护表ID查询车捆条单价维护表信息
         *
         * @param id 车捆条单价维护表ID
         * @return 根据车捆条单价维护表ID查询车捆条单价维护表信息
         */
    BundlePriceMaintain queryById(String id);


        /**
         * 根据条件查询车捆条单价维护表 信息
         *
         * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
         * @return 车捆条单价维护表 信息
         */
    BundlePriceMaintain queryByModel(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto);


        /**
         * 查询车捆条单价维护表列表（不分页）
         *
         * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
         * @return 车捆条单价维护表列表
         */
        List<BundlePriceMaintain> queryList(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto);


        /**
         * 分页查询车捆条单价维护表列表
         *
         * @param queryBundlePriceMaintainDto 查询车捆条单价维护表dto
         * @return 车捆条单价维护表列表
         */
        PageInfo<BundlePriceMaintainViewDto> queryBundlePriceMaintainPage(BundlePriceMaintainQueryDto queryBundlePriceMaintainDto);

        }
