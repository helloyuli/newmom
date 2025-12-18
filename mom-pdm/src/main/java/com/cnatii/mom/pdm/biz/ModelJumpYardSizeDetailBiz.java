package com.cnatii.mom.pdm.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeDetailAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeDetailModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeDetailQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSizeDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码详情表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
public interface ModelJumpYardSizeDetailBiz extends IService<ModelJumpYardSizeDetail> {

    /**
     * 新增跳码配置基础码详情表信息
     *
     * @param addModelJumpYardSizeDetailDto 新增跳码配置基础码详情表信息
     * @return 新增跳码配置基础码详情表信息
     */
    Boolean add(ModelJumpYardSizeDetailAddDto addModelJumpYardSizeDetailDto);


    /**
     * 批量新增跳码配置基础码详情表信息
     *
     * @param addModelJumpYardSizeDetailDtoList 批量新增跳码配置基础码详情表信息
     * @return 批量新增跳码配置基础码详情表信息
     */
    Boolean batchAdd(List<ModelJumpYardSizeDetailAddDto> addModelJumpYardSizeDetailDtoList);


    /**
     * 更新跳码配置基础码详情表信息
     *
     * @param modifyModelJumpYardSizeDetailDto 更新跳码配置基础码详情表信息
     * @return 更新跳码配置基础码详情表信息
     */
    Boolean update(ModelJumpYardSizeDetailModifyDto modifyModelJumpYardSizeDetailDto);


    /**
     * 删除跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表Id
     * @return 删除跳码配置基础码详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表ID
     * @return 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     */
    ModelJumpYardSizeDetail queryById(String id);


    /**
     * 根据条件查询跳码配置基础码详情表 信息
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表 信息
     */
    ModelJumpYardSizeDetail queryByModel(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto);


    /**
     * 查询跳码配置基础码详情表列表（不分页）
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    List<ModelJumpYardSizeDetail> queryList(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto);


    /**
     * 分页查询跳码配置基础码详情表列表
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    PageInfo<ModelJumpYardSizeDetailViewDto> queryModelJumpYardSizeDetailPage(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto);

}
