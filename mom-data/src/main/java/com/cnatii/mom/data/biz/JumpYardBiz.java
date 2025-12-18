package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.data.entity.JumpYard;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置主表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
public interface JumpYardBiz extends IService<JumpYard> {

    /**
     * 新增跳码配置主表信息
     *
     * @param addJumpYardDto 新增跳码配置主表信息
     * @return 新增跳码配置主表信息
     */
    Boolean add(JumpYardAddDto addJumpYardDto);


    /**
     * 批量新增跳码配置主表信息
     *
     * @param addJumpYardDtoList 批量新增跳码配置主表信息
     * @return 批量新增跳码配置主表信息
     */
    Boolean batchAdd(List<JumpYardAddDto> addJumpYardDtoList);


    /**
     * 更新跳码配置主表信息
     *
     * @param modifyJumpYardDto 更新跳码配置主表信息
     * @return 更新跳码配置主表信息
     */
    Boolean update(JumpYardModifyDto modifyJumpYardDto);


    /**
     * 删除跳码配置主表信息
     *
     * @param id 跳码配置主表Id
     * @return 删除跳码配置主表信息
     */
    Boolean delete(String id);


    /**
     * 根据跳码配置主表ID查询跳码配置主表信息
     *
     * @param id 跳码配置主表ID
     * @return 根据跳码配置主表ID查询跳码配置主表信息
     */
    JumpYard queryById(String id);


    /**
     * 根据条件查询跳码配置主表 信息
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表 信息
     */
    JumpYard queryByModel(DataJumpYardQueryDto queryJumpYardDto);


    /**
     * 查询跳码配置主表列表（不分页）
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    List<JumpYard> queryList(DataJumpYardQueryDto queryJumpYardDto);


    /**
     * 分页查询跳码配置主表列表
     *
     * @param queryJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    PageInfo<DataJumpYardViewDto> queryJumpYardPage(DataJumpYardQueryDto queryJumpYardDto);

}
