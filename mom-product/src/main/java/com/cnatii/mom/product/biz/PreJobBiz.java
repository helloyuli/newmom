package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreJob;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreJobAddDto;
import com.cnatii.mom.common.product.dto.modify.PreJobModifyDto;
import com.cnatii.mom.common.product.dto.query.PreJobQueryDto;
import com.cnatii.mom.common.product.dto.view.PreJobViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前任务 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
public interface PreJobBiz extends IService<PreJob> {

    /**
     * 新增产前任务信息
     *
     * @param addPreJobDto 新增产前任务信息
     * @return 新增产前任务信息
     */
    Boolean add(PreJobAddDto addPreJobDto);


    /**
     * 批量新增产前任务信息
     *
     * @param addPreJobDtoList 批量新增产前任务信息
     * @return 批量新增产前任务信息
     */
    Boolean batchAdd(List<PreJobAddDto> addPreJobDtoList);


    /**
     * 更新产前任务信息
     *
     * @param modifyPreJobDto 更新产前任务信息
     * @return 更新产前任务信息
     */
    Boolean update(PreJobModifyDto modifyPreJobDto);


    /**
     * 删除产前任务信息
     *
     * @param id 产前任务Id
     * @return 删除产前任务信息
     */
    Boolean delete(String id);


    /**
     * 根据产前任务ID查询产前任务信息
     *
     * @param id 产前任务ID
     * @return 根据产前任务ID查询产前任务信息
     */
    PreJob queryById(String id);


    /**
     * 根据条件查询产前任务 信息
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务 信息
     */
    PreJob queryByModel(PreJobQueryDto queryPreJobDto);


    /**
     * 查询产前任务列表（不分页）
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    List<PreJob> queryList(PreJobQueryDto queryPreJobDto);


    /**
     * 分页查询产前任务列表
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    PageInfo<PreJobViewDto> queryPreJobPage(PreJobQueryDto queryPreJobDto);

    /**
     * 新增产前品检分页查询产前任务信息 (同安)
     * @param queryPreJobDto
     * @return
     */
    PageInfo<PreJobViewDto> queryAddInspectPage(PreJobQueryDto queryPreJobDto);

    /**
     * 查询最大业务流水号
     *
     * @param queryPreJobDto 查询产前任务dto
     * @return 产前任务列表
     */
    Integer queryMaxSerialNumber(PreJobQueryDto queryPreJobDto);

}
