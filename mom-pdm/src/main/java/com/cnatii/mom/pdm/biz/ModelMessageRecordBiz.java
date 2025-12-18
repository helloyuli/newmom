package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式消息记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelMessageRecordBiz extends IService<ModelMessageRecord> {

    /**
     * 新增款式消息记录表信息
     *
     * @param addModelMessageRecordDto 新增款式消息记录表信息
     * @return 新增款式消息记录表信息
     */
    ModelMessageRecord add(ModelMessageRecordAddDto addModelMessageRecordDto);


    /**
     * 批量新增款式消息记录表信息
     *
     * @param addModelMessageRecordDtoList 批量新增款式消息记录表信息
     * @return 批量新增款式消息记录表信息
     */
    Boolean batchAdd(List<ModelMessageRecordAddDto> addModelMessageRecordDtoList);


    /**
     * 更新款式消息记录表信息
     *
     * @param modifyModelMessageRecordDto 更新款式消息记录表信息
     * @return 更新款式消息记录表信息
     */
    Boolean update(ModelMessageRecordModifyDto modifyModelMessageRecordDto);


    /**
     * 删除款式消息记录表信息
     *
     * @param id 款式消息记录表Id
     * @return 删除款式消息记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式消息记录表ID查询款式消息记录表信息
     *
     * @param id 款式消息记录表ID
     * @return 根据款式消息记录表ID查询款式消息记录表信息
     */
    ModelMessageRecord queryById(String id);


    /**
     * 根据条件查询款式消息记录表 信息
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表 信息
     */
    ModelMessageRecord queryByModel(ModelMessageRecordQueryDto queryModelMessageRecordDto);


    /**
     * 查询款式消息记录表列表（不分页）
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表列表
     */
    List<ModelMessageRecord> queryList(ModelMessageRecordQueryDto queryModelMessageRecordDto);


    /**
     * 分页查询款式消息记录表列表
     *
     * @param queryModelMessageRecordDto 查询款式消息记录表dto
     * @return 款式消息记录表列表
     */
    PageInfo<ModelMessageRecordViewDto> queryModelMessageRecordPage(ModelMessageRecordQueryDto queryModelMessageRecordDto);

}
