package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskBom;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskBomViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发订单打样物料数据 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
public interface ModelSamplingTaskBomBiz extends IService<ModelSamplingTaskBom> {

    /**
     * 新增开发订单打样物料数据信息
     *
     * @param addModelSamplingTaskBomDto 新增开发订单打样物料数据信息
     * @return 新增开发订单打样物料数据信息
     */
    Boolean add(ModelSamplingTaskBomAddDto addModelSamplingTaskBomDto);


    /**
     * 批量新增开发订单打样物料数据信息
     *
     * @param addModelSamplingTaskBomDtoList 批量新增开发订单打样物料数据信息
     * @return 批量新增开发订单打样物料数据信息
     */
    Boolean batchAdd(List<ModelSamplingTaskBomAddDto> addModelSamplingTaskBomDtoList);


    /**
     * 更新开发订单打样物料数据信息
     *
     * @param modifyModelSamplingTaskBomDto 更新开发订单打样物料数据信息
     * @return 更新开发订单打样物料数据信息
     */
    Boolean update(ModelSamplingTaskBomModifyDto modifyModelSamplingTaskBomDto);


    /**
     * 删除开发订单打样物料数据信息
     *
     * @param id 开发订单打样物料数据Id
     * @return 删除开发订单打样物料数据信息
     */
    Boolean delete(String id);


    /**
     * 根据开发订单打样物料数据ID查询开发订单打样物料数据信息
     *
     * @param id 开发订单打样物料数据ID
     * @return 根据开发订单打样物料数据ID查询开发订单打样物料数据信息
     */
    ModelSamplingTaskBom queryById(String id);


    /**
     * 根据条件查询开发订单打样物料数据 信息
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据 信息
     */
    ModelSamplingTaskBom queryByModel(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto);


    /**
     * 查询开发订单打样物料数据列表（不分页）
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    List<ModelSamplingTaskBom> queryList(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto);


    /**
     * 分页查询开发订单打样物料数据列表
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    PageInfo<ModelSamplingTaskBomViewDto> queryModelSamplingTaskBomPage(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto);


    /**
     * 查询开发订单打样物料数据列表（不分页）
     *
     * @param queryModelSamplingTaskBomDto 查询开发订单打样物料数据dto
     * @return 开发订单打样物料数据列表
     */
    List<ModelSamplingTaskBom> queryBomList(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto);

}
