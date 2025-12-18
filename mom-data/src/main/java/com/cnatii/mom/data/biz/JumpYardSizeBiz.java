package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.add.JumpYardSizeAddDto;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeViewDto;
import com.cnatii.mom.data.entity.JumpYardSize;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
public interface JumpYardSizeBiz extends IService<JumpYardSize> {

    /**
     * 新增跳码配置基础码表信息
     *
     * @param addJumpYardSizeDto 新增跳码配置基础码表信息
     * @return 新增跳码配置基础码表信息
     */
    Boolean add(JumpYardSizeAddDto addJumpYardSizeDto);


    /**
     * 批量新增跳码配置基础码表信息
     *
     * @param addJumpYardSizeDtoList 批量新增跳码配置基础码表信息
     * @return 批量新增跳码配置基础码表信息
     */
    Boolean batchAdd(List<JumpYardSizeAddDto> addJumpYardSizeDtoList);


    /**
     * 更新跳码配置基础码表信息
     *
     * @param modifyJumpYardSizeDto 更新跳码配置基础码表信息
     * @return 更新跳码配置基础码表信息
     */
    Boolean update(JumpYardSizeModifyDto modifyJumpYardSizeDto);


    /**
     * 删除跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表Id
     * @return 删除跳码配置基础码表信息
     */
    Boolean delete(String id);


    /**
     * 根据跳码配置基础码表ID查询跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表ID
     * @return 根据跳码配置基础码表ID查询跳码配置基础码表信息
     */
    JumpYardSize queryById(String id);


    /**
     * 根据条件查询跳码配置基础码表 信息
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表 信息
     */
    JumpYardSize queryByModel(DataJumpYardSizeQueryDto queryJumpYardSizeDto);


    /**
     * 查询跳码配置基础码表列表（不分页）
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    List<JumpYardSize> queryList(DataJumpYardSizeQueryDto queryJumpYardSizeDto);


    /**
     * 分页查询跳码配置基础码表列表
     *
     * @param queryJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    PageInfo<DataJumpYardSizeViewDto> queryJumpYardSizePage(DataJumpYardSizeQueryDto queryJumpYardSizeDto);

}
