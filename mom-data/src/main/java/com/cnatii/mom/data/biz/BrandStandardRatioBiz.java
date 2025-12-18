package com.cnatii.mom.data.biz;

import com.cnatii.mom.data.entity.BrandStandardRatio;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.BrandStandardRatioAddDto;
import com.cnatii.mom.common.data.dto.modify.BrandStandardRatioModifyDto;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
public interface BrandStandardRatioBiz extends IService<BrandStandardRatio> {

    /**
     * 新增品牌订单标准比例表信息
     *
     * @param addBrandStandardRatioDto 新增品牌订单标准比例表信息
     * @return 新增品牌订单标准比例表信息
     */
    Boolean add(BrandStandardRatioAddDto addBrandStandardRatioDto);


    /**
     * 批量新增品牌订单标准比例表信息
     *
     * @param addBrandStandardRatioDtoList 批量新增品牌订单标准比例表信息
     * @return 批量新增品牌订单标准比例表信息
     */
    Boolean batchAdd(List<BrandStandardRatioAddDto> addBrandStandardRatioDtoList);


    /**
     * 更新品牌订单标准比例表信息
     *
     * @param modifyBrandStandardRatioDto 更新品牌订单标准比例表信息
     * @return 更新品牌订单标准比例表信息
     */
    Boolean update(BrandStandardRatioModifyDto modifyBrandStandardRatioDto);


    /**
     * 删除品牌订单标准比例表信息
     *
     * @param id 品牌订单标准比例表Id
     * @return 删除品牌订单标准比例表信息
     */
    Boolean delete(String id);


    /**
     * 根据品牌订单标准比例表ID查询品牌订单标准比例表信息
     *
     * @param id 品牌订单标准比例表ID
     * @return 根据品牌订单标准比例表ID查询品牌订单标准比例表信息
     */
    BrandStandardRatio queryById(String id);


    /**
     * 根据条件查询品牌订单标准比例表 信息
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表 信息
     */
    BrandStandardRatio queryByModel(BrandStandardRatioQueryDto queryBrandStandardRatioDto);


    /**
     * 查询品牌订单标准比例表列表（不分页）
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表列表
     */
    List<BrandStandardRatio> queryList(BrandStandardRatioQueryDto queryBrandStandardRatioDto);


    /**
     * 分页查询品牌订单标准比例表列表
     *
     * @param queryBrandStandardRatioDto 查询品牌订单标准比例表dto
     * @return 品牌订单标准比例表列表
     */
    PageInfo<BrandStandardRatioViewDto> queryBrandStandardRatioPage(BrandStandardRatioQueryDto queryBrandStandardRatioDto);

}
