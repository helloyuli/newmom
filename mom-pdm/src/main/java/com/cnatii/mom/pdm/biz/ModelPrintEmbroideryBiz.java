package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPrintEmbroideryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式印绣花表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelPrintEmbroideryBiz extends IService<ModelPrintEmbroidery> {

    /**
     * 新增款式印绣花表信息
     *
     * @param addModelPrintEmbroideryDto 新增款式印绣花表信息
     * @return 新增款式印绣花表信息
     */
    Boolean add(ModelPrintEmbroideryAddDto addModelPrintEmbroideryDto);


    /**
     * 批量新增款式印绣花表信息
     *
     * @param addModelPrintEmbroideryDtoList 批量新增款式印绣花表信息
     * @return 批量新增款式印绣花表信息
     */
    Boolean batchAdd(List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList);

    /**
     * 批量更新款式印绣花表信息
     * @param modifyDtoList 更新款式印绣花表信息
     * @return
     */
    Boolean batchUpdate(List<ModelPrintEmbroideryModifyDto> modifyDtoList);


    /**
     * 更新款式印绣花表信息
     *
     * @param modifyModelPrintEmbroideryDto 更新款式印绣花表信息
     * @return 更新款式印绣花表信息
     */
    Boolean update(ModelPrintEmbroideryModifyDto modifyModelPrintEmbroideryDto);


    /**
     * 删除款式印绣花表信息
     *
     * @param id 款式印绣花表Id
     * @return 删除款式印绣花表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式印绣花表ID查询款式印绣花表信息
     *
     * @param id 款式印绣花表ID
     * @return 根据款式印绣花表ID查询款式印绣花表信息
     */
    ModelPrintEmbroidery queryById(String id);


    /**
     * 根据条件查询款式印绣花表 信息
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表 信息
     */
    ModelPrintEmbroidery queryByModel(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto);


    /**
     * 查询款式印绣花表列表（不分页）
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表列表
     */
    List<ModelPrintEmbroidery> queryList(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto);


    /**
     * 分页查询款式印绣花表列表
     *
     * @param queryModelPrintEmbroideryDto 查询款式印绣花表dto
     * @return 款式印绣花表列表
     */
    PageInfo<ModelPrintEmbroideryViewDto> queryModelPrintEmbroideryPage(ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto);

}
