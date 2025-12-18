package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.MatingDeliver;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingDeliverQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套交接表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
public interface MatingDeliverBiz extends IService<MatingDeliver> {

    /**
     * 新增配套交接表信息
     *
     * @param addMatingDeliverDto 新增配套交接表信息
     * @return 新增配套交接表信息
     */
    Boolean add(MatingDeliverAddDto addMatingDeliverDto);


    /**
     * 批量新增配套交接表信息
     *
     * @param addMatingDeliverDtoList 批量新增配套交接表信息
     * @return 批量新增配套交接表信息
     */
    Boolean batchAdd(List<MatingDeliverAddDto> addMatingDeliverDtoList);


    /**
     * 更新配套交接表信息
     *
     * @param modifyMatingDeliverDto 更新配套交接表信息
     * @return 更新配套交接表信息
     */
    Boolean update(MatingDeliverModifyDto modifyMatingDeliverDto);


    /**
     * 删除配套交接表信息
     *
     * @param id 配套交接表Id
     * @return 删除配套交接表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套交接表ID查询配套交接表信息
     *
     * @param id 配套交接表ID
     * @return 根据配套交接表ID查询配套交接表信息
     */
    MatingDeliver queryById(String id);


    /**
     * 根据条件查询配套交接表 信息
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表 信息
     */
    MatingDeliver queryByModel(MatingDeliverQueryDto queryMatingDeliverDto);


    /**
     * 查询配套交接表列表（不分页）
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表列表
     */
    List<MatingDeliver> queryList(MatingDeliverQueryDto queryMatingDeliverDto);


    /**
     * 分页查询配套交接表列表
     *
     * @param queryMatingDeliverDto 查询配套交接表dto
     * @return 配套交接表列表
     */
    PageInfo<MatingDeliverViewDto> queryMatingDeliverPage(MatingDeliverQueryDto queryMatingDeliverDto);

    /**
     * 查询数据统计
     * @param queryDto
     * @return
     */
    int totalCount(MatingDeliverQueryDto queryDto);
}
