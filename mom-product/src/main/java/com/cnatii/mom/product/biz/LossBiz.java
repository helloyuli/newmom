package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.Loss;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LossAddDto;
import com.cnatii.mom.common.product.dto.modify.LossModifyDto;
import com.cnatii.mom.common.product.dto.query.LossQueryDto;
import com.cnatii.mom.common.product.dto.view.LossViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-08
 */
public interface LossBiz extends IService<Loss> {

    /**
     * 新增信息
     *
     * @param addLossDto 新增信息
     * @return 新增信息
     */
    Boolean add(LossAddDto addLossDto);


    /**
     * 批量新增信息
     *
     * @param addLossDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<LossAddDto> addLossDtoList);


    /**
     * 更新信息
     *
     * @param modifyLossDto 更新信息
     * @return 更新信息
     */
    Boolean update(LossModifyDto modifyLossDto);

    /**
     * 批量更新信息
     *
     * @param lossPutVoList 更新信息
     * @return 更新信息
     */
    Boolean batchUpdate(List<LossModifyDto> lossPutVoList);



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
    Loss queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryLossDto 查询dto
     * @return 信息
     */
    Loss queryByModel(LossQueryDto queryLossDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryLossDto 查询dto
     * @return 列表
     */
    List<Loss> queryList(LossQueryDto queryLossDto);


    /**
     * 分页查询列表
     *
     * @param queryLossDto 查询dto
     * @return 列表
     */
    PageInfo<LossViewDto> queryLossPage(LossQueryDto queryLossDto);

    /**
     * 批量删除
     *
     * @param deleteloss
     */
    Boolean batchDelete(List<Loss> deleteloss);
}
