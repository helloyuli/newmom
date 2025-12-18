package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.DispatchProcessPerson;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.DispatchProcessPersonAddDto;
import com.cnatii.mom.common.hanger.dto.modify.DispatchProcessPersonModifyDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessPersonQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessPersonViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 派工工序员工表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
public interface DispatchProcessPersonBiz extends IService<DispatchProcessPerson> {

    /**
     * 新增派工工序员工表信息
     *
     * @param addDispatchProcessPersonDto 新增派工工序员工表信息
     * @return 新增派工工序员工表信息
     */
    Boolean add(DispatchProcessPersonAddDto addDispatchProcessPersonDto);


    /**
     * 批量新增派工工序员工表信息
     *
     * @param addDispatchProcessPersonDtoList 批量新增派工工序员工表信息
     * @return 批量新增派工工序员工表信息
     */
    Boolean batchAdd(List<DispatchProcessPersonAddDto> addDispatchProcessPersonDtoList);


    /**
     * 更新派工工序员工表信息
     *
     * @param modifyDispatchProcessPersonDto 更新派工工序员工表信息
     * @return 更新派工工序员工表信息
     */
    Boolean update(DispatchProcessPersonModifyDto modifyDispatchProcessPersonDto);


    /**
     * 删除派工工序员工表信息
     *
     * @param id 派工工序员工表Id
     * @return 删除派工工序员工表信息
     */
    Boolean delete(String id);


    /**
     * 根据派工工序员工表ID查询派工工序员工表信息
     *
     * @param id 派工工序员工表ID
     * @return 根据派工工序员工表ID查询派工工序员工表信息
     */
    DispatchProcessPerson queryById(String id);


    /**
     * 根据条件查询派工工序员工表 信息
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表 信息
     */
    DispatchProcessPerson queryByModel(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto);


    /**
     * 查询派工工序员工表列表（不分页）
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表列表
     */
    List<DispatchProcessPerson> queryList(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto);


    /**
     * 分页查询派工工序员工表列表
     *
     * @param queryDispatchProcessPersonDto 查询派工工序员工表dto
     * @return 派工工序员工表列表
     */
    PageInfo<DispatchProcessPersonViewDto> queryDispatchProcessPersonPage(DispatchProcessPersonQueryDto queryDispatchProcessPersonDto);


    /**
     * 查询工序下分配的员工名单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchProcessPersonViewDto }>
     */
    List<DispatchProcessPersonViewDto> queryProcessExistsPersonList(DispatchProcessPersonQueryDto queryDto);
}
