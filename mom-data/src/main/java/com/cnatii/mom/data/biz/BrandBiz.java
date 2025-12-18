package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.data.entity.Brand;
import com.cnatii.mom.data.vo.result.BrandResultDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 品牌表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface BrandBiz extends IService<Brand> {

    /**
     * 新增品牌表信息
     *
     * @param addBrandDto 新增品牌表信息
     * @return 新增品牌表信息
     */
    Boolean add(DataBrandAddDto addBrandDto);


    /**
     * 批量新增品牌表信息
     *
     * @param addBrandDtoList 批量新增品牌表信息
     * @return 批量新增品牌表信息
     */
    Boolean batchAdd(List<DataBrandAddDto> addBrandDtoList);


    /**
     * 更新品牌表信息
     *
     * @param modifyBrandDto 更新品牌表信息
     * @return 更新品牌表信息
     */
    Boolean update(DataBrandModifyDto modifyBrandDto);


    /**
     * 删除品牌表信息
     *
     * @param id 品牌表Id
     * @return 删除品牌表信息
     */
    Boolean delete(String id);


    /**
     * 根据品牌表ID查询品牌表信息
     *
     * @param id 品牌表ID
     * @return 根据品牌表ID查询品牌表信息
     */
    Brand queryById(String id);


    /**
     * 根据条件查询品牌表 信息
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表 信息
     */
    Brand queryByModel(DataBrandQueryDto queryBrandDto);


    /**
     * 查询品牌表列表（不分页）
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表列表
     */
    List<Brand> queryList(DataBrandQueryDto queryBrandDto);


    /**
     * 通过业务板块主键查询品牌列表
     *
     * @param businessPieceId 业务件id
     * @return {@link List}<{@link Brand}>
     */
    List<BrandResultDto> queryListByBusinessPieceIdList(List<String> businessPieceId);


    /**
     * 分页查询品牌表列表
     *
     * @param queryBrandDto 查询品牌表dto
     * @return 品牌表列表
     */
    PageInfo<DataBrandViewDto> queryBrandPage(DataBrandQueryDto queryBrandDto);

}
