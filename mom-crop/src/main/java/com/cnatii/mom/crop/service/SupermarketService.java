package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.CropSupermarketAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketViewDto;
import com.cnatii.mom.crop.entity.Supermarket;
import com.cnatii.mom.crop.vo.output.*;
import com.cnatii.mom.crop.vo.query.SupermarketQueryVo;
import com.cnatii.mom.crop.vo.query.SupermarketStockQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 裁片超市 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-26
 */
public interface SupermarketService {
    /**
     * 批量新增信息
     *
     * @param addDtos 批量新增信息
     * @return 批量新增信息
     */
    List<SupermarketMsgGetVo> batchAdd(List<CropSupermarketAddDto> addDtos);

    /**
     * 批量更新信息
     *
     * @param modifyDtos 批量更新信息
     * @return 批量更新信息
     */
    List<SupermarketMsgGetVo> batchUpdate(List<CropSupermarketModifyDto> modifyDtos);

    /**
     * 裁片超市批量移库
     *
     * @param modifyDtos
     * @return
     */
    Boolean batchMove(List<CropSupermarketModifyDto> modifyDtos);

    RestResult<String> getInLibPartInfo(String instructFormPrintId);

    List<CropSupermarketViewDto> queryList(CropSupermarketQueryDto querySupermarketDto);

    /**
     * 裁片超市扫码校验是否已扫或者已出库
     * @param cropSupermarketAddDto
     * @return
     */
    String check(CropSupermarketAddDto cropSupermarketAddDto);

    /**
     * 裁片超市出入库分页接口
     * @param queryDto
     * @return
     */
    PageInfo<CropSupermarketViewDto> queryInOutPushPage(CropSupermarketQueryDto queryDto);

    /**
     * 裁片超市出入库列表接口
     * @param queryDto
     * @return
     */
    List<CropSupermarketViewDto> queryInOutPushList(CropSupermarketQueryDto queryDto);

    /**
     * 批量新增裁片超市
     * @param cropSupermarketAddDtos
     * @return
     */
    Boolean batchAddStore(List<CropSupermarketAddDto> cropSupermarketAddDtos);

    /**
     * 删除裁片库存
     * @param cropSupermarketQueryDto
     * @return
     */
    Boolean deleteByModel(CropSupermarketQueryDto cropSupermarketQueryDto);

    /**
     * 裁片超市分页查询接口
     * @param querySupermarketDto
     * @return
     */
    PageInfo<CropSupermarketViewDto> querySupermarketPage(CropSupermarketQueryDto querySupermarketDto);

    /**
     * 查询裁片信息明细根据裁片车
     * @param supermarketQueryDto
     * @return
     */
    List<SupermarketMatingDeliverGetVo> querySupermarketByCar(CropSupermarketQueryDto supermarketQueryDto);

    /**
     * 裁片布种入库数汇总
     * @param queryDto
     * @return
     */
    List<SupermarketGetVo> queryInOutPushPartCodeSummary(CropSupermarketQueryDto queryDto);

    /**
     * 查询裁片信息明细根据菲票扫码
     * @param supermarketQueryDto
     * @return
     */
    List<SupermarketMatingDeliverGetVo> querySupermarketByPrint(CropSupermarketQueryDto supermarketQueryDto);


    /**
     * 查询库存明细根据裁片库存呢
     * @param querySupermarketVo
     * @return
     */
    PageInfo<CropSupermarketViewDto> queryPageByStock(SupermarketQueryVo querySupermarketVo);

    /**
     *  裁片出入库三级报表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link SupermarketGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushThreeLevelReport(CropSupermarketQueryDto queryDto);

    /**
     * 裁片出入库二级报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushTwoLevelReport(CropSupermarketQueryDto queryDto);

    /**
     * @param queryDto
     * @return {@link PageInfo }<{@link SupermarketInOutGetVo }>
     */
    PageInfo<SupermarketInOutGetVo> queryInOutPushTopLevelReport(CropSupermarketQueryDto queryDto);

    /**
     *  裁片出库
     *
     * @param modifyDtoList 修改参数
     */
    void batchOutStock(List<CropSupermarketModifyDto> modifyDtoList);

    /**
     *  校验裁片是否入库
     *
     * @param viewDtoList 列表
     * @return {@link String }
     */
    String checkWarehouse(List<CropSupermarketViewDto> viewDtoList);
}
