package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.MatingStatisticPartOperate;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.MatingStatisticPartOperateAddDto;
import com.cnatii.mom.common.report.dto.modify.MatingStatisticPartOperateModifyDto;
import com.cnatii.mom.common.report.dto.query.MatingStatisticPartOperateQueryDto;
import com.cnatii.mom.common.report.dto.view.MatingStatisticPartOperateViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工记录配套裁片参与表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
public interface MatingStatisticPartOperateBiz extends IService<MatingStatisticPartOperate> {

    /**
     * 新增报工记录配套裁片参与表信息
     *
     * @param addMatingStatisticPartOperateDto 新增报工记录配套裁片参与表信息
     * @return 新增报工记录配套裁片参与表信息
     */
    Boolean add(MatingStatisticPartOperateAddDto addMatingStatisticPartOperateDto);


    /**
     * 批量新增报工记录配套裁片参与表信息
     *
     * @param addMatingStatisticPartOperateDtoList 批量新增报工记录配套裁片参与表信息
     * @return 批量新增报工记录配套裁片参与表信息
     */
    Boolean batchAdd(List<MatingStatisticPartOperateAddDto> addMatingStatisticPartOperateDtoList);


    /**
     * 更新报工记录配套裁片参与表信息
     *
     * @param modifyMatingStatisticPartOperateDto 更新报工记录配套裁片参与表信息
     * @return 更新报工记录配套裁片参与表信息
     */
    Boolean update(MatingStatisticPartOperateModifyDto modifyMatingStatisticPartOperateDto);


    /**
     * 删除报工记录配套裁片参与表信息
     *
     * @param id 报工记录配套裁片参与表Id
     * @return 删除报工记录配套裁片参与表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工记录配套裁片参与表ID查询报工记录配套裁片参与表信息
     *
     * @param id 报工记录配套裁片参与表ID
     * @return 根据报工记录配套裁片参与表ID查询报工记录配套裁片参与表信息
     */
    MatingStatisticPartOperate queryById(String id);


    /**
     * 根据条件查询报工记录配套裁片参与表 信息
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表 信息
     */
    MatingStatisticPartOperate queryByModel(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto);


    /**
     * 查询报工记录配套裁片参与表列表（不分页）
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表列表
     */
    List<MatingStatisticPartOperate> queryList(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto);


    /**
     * 分页查询报工记录配套裁片参与表列表
     *
     * @param queryMatingStatisticPartOperateDto 查询报工记录配套裁片参与表dto
     * @return 报工记录配套裁片参与表列表
     */
    PageInfo<MatingStatisticPartOperateViewDto> queryMatingStatisticPartOperatePage(MatingStatisticPartOperateQueryDto queryMatingStatisticPartOperateDto);

}
