package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.MarkerPropArticleNoMerge;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropArticleNoMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropArticleNoMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropArticleNoMergeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架配比货号合并裁剪主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-11-11
 */
public interface MarkerPropArticleNoMergeBiz extends IService<MarkerPropArticleNoMerge> {

    /**
     * 新增唛架配比货号合并裁剪主表信息
     *
     * @param addMarkerPropArticleNoMergeDto 新增唛架配比货号合并裁剪主表信息
     * @return 新增唛架配比货号合并裁剪主表信息
     */
    Boolean add(MarkerPropArticleNoMergeAddDto addMarkerPropArticleNoMergeDto);


    /**
     * 批量新增唛架配比货号合并裁剪主表信息
     *
     * @param addMarkerPropArticleNoMergeDtoList 批量新增唛架配比货号合并裁剪主表信息
     * @return 批量新增唛架配比货号合并裁剪主表信息
     */
    Boolean batchAdd(List<MarkerPropArticleNoMergeAddDto> addMarkerPropArticleNoMergeDtoList);


    /**
     * 更新唛架配比货号合并裁剪主表信息
     *
     * @param modifyMarkerPropArticleNoMergeDto 更新唛架配比货号合并裁剪主表信息
     * @return 更新唛架配比货号合并裁剪主表信息
     */
    Boolean update(MarkerPropArticleNoMergeModifyDto modifyMarkerPropArticleNoMergeDto);


    /**
     * 删除唛架配比货号合并裁剪主表信息
     *
     * @param id 唛架配比货号合并裁剪主表Id
     * @return 删除唛架配比货号合并裁剪主表信息
     */
    Boolean delete(String id);


    /**
     * 根据唛架配比货号合并裁剪主表ID查询唛架配比货号合并裁剪主表信息
     *
     * @param id 唛架配比货号合并裁剪主表ID
     * @return 根据唛架配比货号合并裁剪主表ID查询唛架配比货号合并裁剪主表信息
     */
    MarkerPropArticleNoMerge queryById(String id);


    /**
     * 根据条件查询唛架配比货号合并裁剪主表 信息
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表 信息
     */
    MarkerPropArticleNoMerge queryByModel(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto);


    /**
     * 查询唛架配比货号合并裁剪主表列表（不分页）
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表列表
     */
    List<MarkerPropArticleNoMerge> queryList(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto);


    /**
     * 分页查询唛架配比货号合并裁剪主表列表
     *
     * @param queryMarkerPropArticleNoMergeDto 查询唛架配比货号合并裁剪主表dto
     * @return 唛架配比货号合并裁剪主表列表
     */
    PageInfo<MarkerPropArticleNoMergeViewDto> queryMarkerPropArticleNoMergePage(MarkerPropArticleNoMergeQueryDto queryMarkerPropArticleNoMergeDto);

}
