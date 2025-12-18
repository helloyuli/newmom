package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelDispatchHangerAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchHangerModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchHangerQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchHangerViewDto;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.cnatii.mom.product.entity.ModelDispatchHanger;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-车缝派工 服务类
 * </p>
 *
 * @author LiYang
 * @since 2024-06-12
 */
public interface ModelDispatchHangerBiz extends IService<ModelDispatchHanger> {

    /**
     * 新增款式信息-车缝派工信息
     *
     * @param addModelDispatchHangerDto 新增款式信息-车缝派工信息
     * @return 新增款式信息-车缝派工信息
     */
    Boolean add(ModelDispatchHangerAddDto addModelDispatchHangerDto);


    /**
     * 批量新增款式信息-车缝派工信息
     *
     * @param addModelDispatchHangerDtoList 批量新增款式信息-车缝派工信息
     * @return 批量新增款式信息-车缝派工信息
     */
    Boolean batchAdd(List<ModelDispatchHangerAddDto> addModelDispatchHangerDtoList);


    /**
     * 更新款式信息-车缝派工信息
     *
     * @param modifyModelDispatchHangerDto 更新款式信息-车缝派工信息
     * @return 更新款式信息-车缝派工信息
     */
    Boolean update(ModelDispatchHangerModifyDto modifyModelDispatchHangerDto);


    /**
     * 删除款式信息-车缝派工信息
     *
     * @param id 款式信息-车缝派工Id
     * @return 删除款式信息-车缝派工信息
     */
    Boolean delete(String id);


    /**
     * 根据款式信息-车缝派工ID查询款式信息-车缝派工信息
     *
     * @param id 款式信息-车缝派工ID
     * @return 根据款式信息-车缝派工ID查询款式信息-车缝派工信息
     */
    ModelDispatchHanger queryById(String id);


    /**
     * 根据条件查询款式信息-车缝派工 信息
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工 信息
     */
    ModelDispatchHanger queryByModel(ModelDispatchHangerQueryDto queryModelDispatchHangerDto);


    /**
     * 查询款式信息-车缝派工列表（不分页）
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工列表
     */
    List<ModelDispatchHanger> queryList(ModelDispatchHangerQueryDto queryModelDispatchHangerDto);


    /**
     * 分页查询款式信息-车缝派工列表
     *
     * @param queryModelDispatchHangerDto 查询款式信息-车缝派工dto
     * @return 款式信息-车缝派工列表
     */
    PageInfo<ModelDispatchHangerViewDto> queryModelDispatchHangerPage(ModelDispatchHangerQueryDto queryModelDispatchHangerDto);

    List<ModelDispatchHanger> groupByArticleNo();

    void batchDeleteBy(String articleNo, String lineId);


    /**
     * 查询已派工的记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelDispatchHangerViewDto }>
     */
    List<ModelDispatchHangerViewDto> queryArticleList(ModelDispatchHangerQueryDto queryDto);
}
