package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataStyleClassifyAddDto;
import com.cnatii.mom.common.data.dto.modify.DataStyleClassifyModifyDto;
import com.cnatii.mom.common.data.dto.query.DataStyleClassifyQueryDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.data.entity.StyleClassify;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式分类 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface StyleClassifyBiz extends IService<StyleClassify> {

    /**
     * 新增款式分类信息
     *
     * @param addStyleClassifyDto 新增款式分类信息
     * @return 新增款式分类信息
     */
    String add(DataStyleClassifyAddDto addStyleClassifyDto);


    /**
     * 批量新增款式分类信息
     *
     * @param addStyleClassifyDtoList 批量新增款式分类信息
     * @return 批量新增款式分类信息
     */
    Boolean batchAdd(List<DataStyleClassifyAddDto> addStyleClassifyDtoList);


    /**
     * 更新款式分类信息
     *
     * @param modifyStyleClassifyDto 更新款式分类信息
     * @return 更新款式分类信息
     */
    Boolean update(DataStyleClassifyModifyDto modifyStyleClassifyDto);


    /**
     * 删除款式分类信息
     *
     * @param id 款式分类Id
     * @return 删除款式分类信息
     */
    Boolean delete(String id);


    /**
     * 根据款式分类ID查询款式分类信息
     *
     * @param id 款式分类ID
     * @return 根据款式分类ID查询款式分类信息
     */
    StyleClassify queryById(String id);


    /**
     * 根据条件查询款式分类 信息
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类 信息
     */
    StyleClassify queryByModel(DataStyleClassifyQueryDto queryStyleClassifyDto);


    /**
     * 查询款式分类列表（不分页）
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类列表
     */
    List<StyleClassify> queryList(DataStyleClassifyQueryDto queryStyleClassifyDto);


    /**
     * 分页查询款式分类列表
     *
     * @param queryStyleClassifyDto 查询款式分类dto
     * @return 款式分类列表
     */
    PageInfo<DataStyleClassifyViewDto> queryStyleClassifyPage(DataStyleClassifyQueryDto queryStyleClassifyDto);

}
