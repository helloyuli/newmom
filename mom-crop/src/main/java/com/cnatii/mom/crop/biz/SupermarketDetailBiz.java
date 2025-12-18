package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁片超市详情 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
public interface SupermarketDetailBiz extends IService<SupermarketDetail> {

    /**
     * 新增裁片超市详情信息
     *
     * @param addSupermarketDetailDto 新增裁片超市详情信息
     * @return 新增裁片超市详情信息
     */
    Boolean add(CropSupermarketDetailAddDto addSupermarketDetailDto);


    /**
     * 批量新增裁片超市详情信息
     *
     * @param addSupermarketDetailDtoList 批量新增裁片超市详情信息
     * @return 批量新增裁片超市详情信息
     */
    Boolean batchAdd(List<CropSupermarketDetailAddDto> addSupermarketDetailDtoList);


    /**
     * 更新裁片超市详情信息
     *
     * @param modifySupermarketDetailDto 更新裁片超市详情信息
     * @return 更新裁片超市详情信息
     */
    Boolean update(CropSupermarketDetailModifyDto modifySupermarketDetailDto);


    /**
     * 删除裁片超市详情信息
     *
     * @param id 裁片超市详情Id
     * @return 删除裁片超市详情信息
     */
    Boolean delete(String id);


    /**
     * 根据裁片超市详情ID查询裁片超市详情信息
     *
     * @param id 裁片超市详情ID
     * @return 根据裁片超市详情ID查询裁片超市详情信息
     */
    SupermarketDetail queryById(String id);


    /**
     * 根据条件查询裁片超市详情 信息
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情 信息
     */
    SupermarketDetail queryByModel(CropSupermarketDetailQueryDto querySupermarketDetailDto);


    /**
     * 查询裁片超市详情列表（不分页）
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情列表
     */
    List<SupermarketDetail> queryList(CropSupermarketDetailQueryDto querySupermarketDetailDto);


    /**
     * 分页查询裁片超市详情列表
     *
     * @param querySupermarketDetailDto 查询裁片超市详情dto
     * @return 裁片超市详情列表
     */
    PageInfo<CropSupermarketDetailViewDto> querySupermarketDetailPage(CropSupermarketDetailQueryDto querySupermarketDetailDto);

    /**
     * 查询不分页列表
     * @param querySupermarketDetailDto
     * @return
     */
    List<CropSupermarketDetailViewDto> selectListComb(CropSupermarketDetailQueryDto querySupermarketDetailDto);
}
