package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.vo.output.SupermarketGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketInOutGetVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-24
 */
public interface SupermarketBiz extends IService<Supermarket> {

    /**
     * 新增信息
     *
     * @param addSupermarketDto 新增信息
     * @return 新增信息
     */
    Supermarket add(CropSupermarketAddDto addSupermarketDto);


    /**
     * 批量新增信息
     *
     * @param addSupermarketDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<CropSupermarketAddDto> addSupermarketDtoList);


    /**
     * 更新信息
     *
     * @param modifySupermarketDto 更新信息
     * @return 更新信息
     */
    Boolean update(CropSupermarketModifyDto modifySupermarketDto);

    /**
     * 批量更新信息
     *
     * @param modifyDtos 批量更新信息
     * @return 批量更新信息
     */
    Boolean batchUpdate(List<CropSupermarketModifyDto> modifyDtos);

    /**
     * 批量更新入库数量
     *
     * @param supermarkets 批量更新信息
     * @return 批量更新信息
     */
    Boolean batchUpdateIntNumber(List<Supermarket> supermarkets);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    Supermarket queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param querySupermarketDto 查询dto
     * @return 信息
     */
    Supermarket queryByModel(CropSupermarketQueryDto querySupermarketDto);


    /**
     * 查询列表（不分页）
     *
     * @param querySupermarketDto 查询dto
     * @return 列表
     */
    List<Supermarket> queryList(CropSupermarketQueryDto querySupermarketDto);


    /**
     * 分页查询列表
     *
     * @param querySupermarketDto 查询dto
     * @return 列表
     */
    PageInfo<CropSupermarketViewDto> querySupermarketPage(CropSupermarketQueryDto querySupermarketDto);

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link Supermarket }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushThreeLevelReportPage(CropSupermarketQueryDto queryDto);

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushTwoLevelReportPage(CropSupermarketQueryDto queryDto);

    /**
     *  查询入库出库报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushTopLevelReportPage(CropSupermarketQueryDto queryDto);
}
