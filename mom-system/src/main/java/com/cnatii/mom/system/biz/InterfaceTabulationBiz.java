package com.cnatii.mom.system.biz;

import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.system.dto.add.InterfaceTabulationAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 接口列表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-24
 */
public interface InterfaceTabulationBiz extends IService<InterfaceTabulation> {

    /**
     * 新增接口列表信息
     *
     * @param addInterfaceTabulationDto 新增接口列表信息
     * @return 新增接口列表信息
     */
    Boolean add(InterfaceTabulationAddDto addInterfaceTabulationDto);


    /**
     * 批量新增接口列表信息
     *
     * @param addInterfaceTabulationDtoList 批量新增接口列表信息
     * @return 批量新增接口列表信息
     */
    Boolean batchAdd(List<InterfaceTabulationAddDto> addInterfaceTabulationDtoList);


    /**
     * 更新接口列表信息
     *
     * @param modifyInterfaceTabulationDto 更新接口列表信息
     * @return 更新接口列表信息
     */
    Boolean update(InterfaceTabulationModifyDto modifyInterfaceTabulationDto);


    /**
     * 删除接口列表信息
     *
     * @param id 接口列表Id
     * @return 删除接口列表信息
     */
    Boolean delete(String id);


    /**
     * 根据接口列表ID查询接口列表信息
     *
     * @param id 接口列表ID
     * @return 根据接口列表ID查询接口列表信息
     */
    InterfaceTabulation queryById(String id);


    /**
     * 根据条件查询接口列表 信息
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表 信息
     */
    InterfaceTabulation queryByModel(InterfaceTabulationQueryDto queryInterfaceTabulationDto);


    /**
     * 查询接口列表列表（不分页）
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表列表
     */
    List<InterfaceTabulation> queryList(InterfaceTabulationQueryDto queryInterfaceTabulationDto);


    /**
     * 分页查询接口列表列表
     *
     * @param queryInterfaceTabulationDto 查询接口列表dto
     * @return 接口列表列表
     */
    PageInfo<InterfaceTabulationViewDto> queryInterfaceTabulationPage(InterfaceTabulationQueryDto queryInterfaceTabulationDto);

}
