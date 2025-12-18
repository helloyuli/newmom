package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.DataBrandAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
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

public interface BrandService {

    /**
     * 同步SAP品牌数据
     */
    void syncSap();

    /**
     * 通过主键删除品牌
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean delete(String id);

    /**
     * 查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link DataBrandViewDto}>
     */
    List<DataBrandViewDto> queryList(DataBrandQueryDto queryDto);


    /**
     * 分页查询品牌列表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link DataBrandViewDto}>
     */
    PageInfo<DataBrandViewDto> queryPage(DataBrandQueryDto queryDto);

    /**
     * 根据id查询品牌信息
     *
     * @param id 品牌id
     * @return 品牌详情
     */
    DataBrandViewDto queryById(String id);

    /**
     * 根据条件查询品牌信息
     *
     * @param queryDto 查询dto
     * @return 品牌详情
     */
    DataBrandViewDto queryByModel(DataBrandQueryDto queryDto);


    /**
     * 创建品牌
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean createBrand(DataBrandAddDto addDto);


    /**
     * 修改品牌
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean modifyBrand(DataBrandModifyDto modifyDto);
}
