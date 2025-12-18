package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ProcessRoute;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.modify.ProcessRouteModifyDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 工艺路线表 服务类
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
public interface ProcessRouteBiz extends IService<ProcessRoute> {

    /**
     * 新增工艺路线表信息
     *
     * @param addProcessRouteDto 新增工艺路线表信息
     * @return 新增工艺路线表信息
     */
    Boolean add(ProcessRouteAddDto addProcessRouteDto);


    /**
     * 批量新增工艺路线表信息
     *
     * @param addProcessRouteDtoList 批量新增工艺路线表信息
     * @return 批量新增工艺路线表信息
     */
    Boolean batchAdd(List<ProcessRouteAddDto> addProcessRouteDtoList);


    /**
     * 更新工艺路线表信息
     *
     * @param modifyProcessRouteDto 更新工艺路线表信息
     * @return 更新工艺路线表信息
     */
    Boolean update(ProcessRouteModifyDto modifyProcessRouteDto);


    /**
     * 删除工艺路线表信息
     *
     * @param id 工艺路线表Id
     * @return 删除工艺路线表信息
     */
    Boolean delete(String id);


    /**
     * 根据工艺路线表ID查询工艺路线表信息
     *
     * @param id 工艺路线表ID
     * @return 根据工艺路线表ID查询工艺路线表信息
     */
    ProcessRoute queryById(String id);


    /**
     * 根据条件查询工艺路线表 信息
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表 信息
     */
    ProcessRoute queryByModel(ProcessRouteQueryDto queryProcessRouteDto);


    /**
     * 查询工艺路线表列表（不分页）
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表列表
     */
    List<ProcessRoute> queryList(ProcessRouteQueryDto queryProcessRouteDto);


    /**
     * 分页查询工艺路线表列表
     *
     * @param queryProcessRouteDto 查询工艺路线表dto
     * @return 工艺路线表列表
     */
    PageInfo<ProcessRouteViewDto> queryProcessRoutePage(ProcessRouteQueryDto queryProcessRouteDto);

}
