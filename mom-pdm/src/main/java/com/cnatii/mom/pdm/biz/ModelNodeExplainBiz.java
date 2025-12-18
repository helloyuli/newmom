package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelNodeExplainAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelNodeExplainModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelNodeExplainViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式节点说明 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelNodeExplainBiz extends IService<ModelNodeExplain> {

    /**
     * 新增款式节点说明信息
     *
     * @param addModelNodeExplainDto 新增款式节点说明信息
     * @return 新增款式节点说明信息
     */
    Boolean add(ModelNodeExplainAddDto addModelNodeExplainDto);


    /**
     * 批量新增款式节点说明信息
     *
     * @param addModelNodeExplainDtoList 批量新增款式节点说明信息
     * @return 批量新增款式节点说明信息
     */
    Boolean batchAdd(List<ModelNodeExplainAddDto> addModelNodeExplainDtoList);


    /**
     * 更新款式节点说明信息
     *
     * @param modifyModelNodeExplainDto 更新款式节点说明信息
     * @return 更新款式节点说明信息
     */
    Boolean update(ModelNodeExplainModifyDto modifyModelNodeExplainDto);


    /**
     * 删除款式节点说明信息
     *
     * @param id 款式节点说明Id
     * @return 删除款式节点说明信息
     */
    Boolean delete(String id);


    /**
     * 根据款式节点说明ID查询款式节点说明信息
     *
     * @param id 款式节点说明ID
     * @return 根据款式节点说明ID查询款式节点说明信息
     */
    ModelNodeExplain queryById(String id);


    /**
     * 根据条件查询款式节点说明 信息
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明 信息
     */
    ModelNodeExplain queryByModel(ModelNodeExplainQueryDto queryModelNodeExplainDto);


    /**
     * 查询款式节点说明列表（不分页）
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明列表
     */
    List<ModelNodeExplain> queryList(ModelNodeExplainQueryDto queryModelNodeExplainDto);


    /**
     * 分页查询款式节点说明列表
     *
     * @param queryModelNodeExplainDto 查询款式节点说明dto
     * @return 款式节点说明列表
     */
    PageInfo<ModelNodeExplainViewDto> queryModelNodeExplainPage(ModelNodeExplainQueryDto queryModelNodeExplainDto);

}
