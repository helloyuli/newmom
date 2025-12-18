package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SampleClothingFlowLog;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingFlowLogAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingFlowLogModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingFlowLogQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingFlowLogViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 样衣流向日志 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
public interface SampleClothingFlowLogBiz extends IService<SampleClothingFlowLog> {

    /**
     * 新增样衣流向日志信息
     *
     * @param addSampleClothingFlowLogDto 新增样衣流向日志信息
     * @return 新增样衣流向日志信息
     */
    Boolean add(SampleClothingFlowLogAddDto addSampleClothingFlowLogDto);


    /**
     * 批量新增样衣流向日志信息
     *
     * @param addSampleClothingFlowLogDtoList 批量新增样衣流向日志信息
     * @return 批量新增样衣流向日志信息
     */
    Boolean batchAdd(List<SampleClothingFlowLogAddDto> addSampleClothingFlowLogDtoList);


    /**
     * 更新样衣流向日志信息
     *
     * @param modifySampleClothingFlowLogDto 更新样衣流向日志信息
     * @return 更新样衣流向日志信息
     */
    Boolean update(SampleClothingFlowLogModifyDto modifySampleClothingFlowLogDto);


    /**
     * 删除样衣流向日志信息
     *
     * @param id 样衣流向日志Id
     * @return 删除样衣流向日志信息
     */
    Boolean delete(String id);


    /**
     * 根据样衣流向日志ID查询样衣流向日志信息
     *
     * @param id 样衣流向日志ID
     * @return 根据样衣流向日志ID查询样衣流向日志信息
     */
    SampleClothingFlowLog queryById(String id);


    /**
     * 根据条件查询样衣流向日志 信息
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志 信息
     */
    SampleClothingFlowLog queryByModel(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto);


    /**
     * 查询样衣流向日志列表（不分页）
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志列表
     */
    List<SampleClothingFlowLog> queryList(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto);


    /**
     * 分页查询样衣流向日志列表
     *
     * @param querySampleClothingFlowLogDto 查询样衣流向日志dto
     * @return 样衣流向日志列表
     */
    PageInfo<SampleClothingFlowLogViewDto> querySampleClothingFlowLogPage(SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto);

}
