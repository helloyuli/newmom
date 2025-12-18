package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelProcessLibAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelProcessLibModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelProcessLibQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelProcessLibViewDto;
import com.cnatii.mom.product.entity.ModelProcessLib;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-工序表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelProcessLibBiz extends IService<ModelProcessLib> {

    /**
     * 新增款式信息-工序表信息
     *
     * @param addModelProcessLibDto 新增款式信息-工序表信息
     * @return 新增款式信息-工序表信息
     */
    Boolean add(ModelProcessLibAddDto addModelProcessLibDto);


    /**
     * 批量新增款式信息-工序表信息
     *
     * @param addModelProcessLibDtoList 批量新增款式信息-工序表信息
     * @return 批量新增款式信息-工序表信息
     */
    Boolean batchAdd(List<ModelProcessLibAddDto> addModelProcessLibDtoList);


    /**
     * 更新款式信息-工序表信息
     *
     * @param modifyModelProcessLibDto 更新款式信息-工序表信息
     * @return 更新款式信息-工序表信息
     */
    Boolean update(ModelProcessLibModifyDto modifyModelProcessLibDto);


    /**
     * 删除款式信息-工序表信息
     *
     * @param id 款式信息-工序表Id
     * @return 删除款式信息-工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式信息-工序表ID查询款式信息-工序表信息
     *
     * @param id 款式信息-工序表ID
     * @return 根据款式信息-工序表ID查询款式信息-工序表信息
     */
    ModelProcessLib queryById(String id);


    /**
     * 根据条件查询款式信息-工序表 信息
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表 信息
     */
    ModelProcessLib queryByModel(ModelProcessLibQueryDto queryModelProcessLibDto);


    /**
     * 查询款式信息-工序表列表（不分页）
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表列表
     */
    List<ModelProcessLib> queryList(ModelProcessLibQueryDto queryModelProcessLibDto);


    /**
     * 分页查询款式信息-工序表列表
     *
     * @param queryModelProcessLibDto 查询款式信息-工序表dto
     * @return 款式信息-工序表列表
     */
    PageInfo<ModelProcessLibViewDto> queryModelProcessLibPage(ModelProcessLibQueryDto queryModelProcessLibDto);

    /**
     * 查询线外派工列表
     * @param modelId
     * @return
     */
    List<ModelProcessLib> dispatchList(String modelId, List<String> processLibIdList);
}
