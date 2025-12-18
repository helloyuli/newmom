package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.data.entity.Workshop;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工段表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
public interface WorkshopBiz extends IService<Workshop> {

    /**
     * 新增工段表信息
     *
     * @param addWorkshopDto 新增工段表信息
     * @return 新增工段表信息
     */
    Boolean add(DataWorkshopAddDto addWorkshopDto);


    /**
     * 批量新增工段表信息
     *
     * @param addWorkshopDtoList 批量新增工段表信息
     * @return 批量新增工段表信息
     */
    Boolean batchAdd(List<DataWorkshopAddDto> addWorkshopDtoList);


    /**
     * 更新工段表信息
     *
     * @param modifyWorkshopDto 更新工段表信息
     * @return 更新工段表信息
     */
    Boolean update(DataWorkshopModifyDto modifyWorkshopDto);


    /**
     * 删除工段表信息
     *
     * @param id 工段表Id
     * @return 删除工段表信息
     */
    Boolean delete(String id);


    /**
     * 根据工段表ID查询工段表信息
     *
     * @param id 工段表ID
     * @return 根据工段表ID查询工段表信息
     */
    Workshop queryById(String id);


    /**
     * 根据条件查询工段表 信息
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表 信息
     */
    Workshop queryByModel(DataWorkshopQueryDto queryWorkshopDto);


    /**
     * 查询工段表列表（不分页）
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表列表
     */
    List<Workshop> queryList(DataWorkshopQueryDto queryWorkshopDto);


    /**
     * 分页查询工段表列表
     *
     * @param queryWorkshopDto 查询工段表dto
     * @return 工段表列表
     */
    PageInfo<DataWorkshopViewDto> queryWorkshopPage(DataWorkshopQueryDto queryWorkshopDto);

}
