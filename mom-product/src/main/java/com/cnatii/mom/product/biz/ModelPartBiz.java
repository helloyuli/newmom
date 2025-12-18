package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.entity.ModelPart;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelPartBiz extends IService<ModelPart> {

    /**
     * 新增款式基础信息-部位表信息
     *
     * @param addModelPartDto 新增款式基础信息-部位表信息
     * @return 新增款式基础信息-部位表信息
     */
    String add(ModelPartAddDto addModelPartDto);


    /**
     * 批量新增款式基础信息-部位表信息
     *
     * @param addModelPartDtoList 批量新增款式基础信息-部位表信息
     * @return 批量新增款式基础信息-部位表信息
     */
    Boolean batchAdd(List<ModelPartAddDto> addModelPartDtoList);


    /**
     * 更新款式基础信息-部位表信息
     *
     * @param modifyModelPartDto 更新款式基础信息-部位表信息
     * @return 更新款式基础信息-部位表信息
     */
    Boolean update(ModelPartModifyDto modifyModelPartDto);


    /**
     * 删除款式基础信息-部位表信息
     *
     * @param id 款式基础信息-部位表Id
     * @return 删除款式基础信息-部位表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式基础信息-部位表ID查询款式基础信息-部位表信息
     *
     * @param id 款式基础信息-部位表ID
     * @return 根据款式基础信息-部位表ID查询款式基础信息-部位表信息
     */
    ModelPart queryById(String id);


    /**
     * 根据条件查询款式基础信息-部位表 信息
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表 信息
     */
    ModelPart queryByModel(ModelPartQueryDto queryModelPartDto);


    /**
     * 查询款式基础信息-部位表列表（不分页）
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表列表
     */
    List<ModelPart> queryList(ModelPartQueryDto queryModelPartDto);


    /**
     * 分页查询款式基础信息-部位表列表
     *
     * @param queryModelPartDto 查询款式基础信息-部位表dto
     * @return 款式基础信息-部位表列表
     */
    PageInfo<ModelPartViewDto> queryModelPartPage(ModelPartQueryDto queryModelPartDto);

}
