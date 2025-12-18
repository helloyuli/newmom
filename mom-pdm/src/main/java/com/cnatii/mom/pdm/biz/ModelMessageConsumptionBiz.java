package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageConsumptionAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageConsumptionModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式消息消费表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
public interface ModelMessageConsumptionBiz extends IService<ModelMessageConsumption> {

    /**
     * 新增款式消息消费表信息
     *
     * @param addModelMessageConsumptionDto 新增款式消息消费表信息
     * @return 新增款式消息消费表信息
     */
    Boolean add(ModelMessageConsumptionAddDto addModelMessageConsumptionDto);


    /**
     * 批量新增款式消息消费表信息
     *
     * @param addModelMessageConsumptionDtoList 批量新增款式消息消费表信息
     * @return 批量新增款式消息消费表信息
     */
    Boolean batchAdd(List<ModelMessageConsumptionAddDto> addModelMessageConsumptionDtoList);


    /**
     * 更新款式消息消费表信息
     *
     * @param modifyModelMessageConsumptionDto 更新款式消息消费表信息
     * @return 更新款式消息消费表信息
     */
    Boolean update(ModelMessageConsumptionModifyDto modifyModelMessageConsumptionDto);


    /**
     * 删除款式消息消费表信息
     *
     * @param id 款式消息消费表Id
     * @return 删除款式消息消费表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式消息消费表ID查询款式消息消费表信息
     *
     * @param id 款式消息消费表ID
     * @return 根据款式消息消费表ID查询款式消息消费表信息
     */
    ModelMessageConsumption queryById(String id);


    /**
     * 根据条件查询款式消息消费表 信息
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表 信息
     */
    ModelMessageConsumption queryByModel(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto);


    /**
     * 查询款式消息消费表列表（不分页）
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表列表
     */
    List<ModelMessageConsumption> queryList(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto);


    /**
     * 分页查询款式消息消费表列表
     *
     * @param queryModelMessageConsumptionDto 查询款式消息消费表dto
     * @return 款式消息消费表列表
     */
    PageInfo<ModelMessageConsumptionViewDto> queryModelMessageConsumptionPage(ModelMessageConsumptionQueryDto queryModelMessageConsumptionDto);


    /**
     * 查询我消息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageConsumptionViewDto }>
     */
    List<ModelMessageConsumptionViewDto> queryMyMessageList(ModelMessageConsumptionQueryDto queryDto);

}
