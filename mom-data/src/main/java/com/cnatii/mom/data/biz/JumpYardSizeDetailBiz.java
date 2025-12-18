package com.cnatii.mom.data.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.data.dto.modify.JumpYardSizeDetailModifyDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardSizeDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardSizeDetailViewDto;
import com.cnatii.mom.data.entity.JumpYardSizeDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码详情表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
public interface JumpYardSizeDetailBiz extends IService<JumpYardSizeDetail> {

    /**
     * 更新跳码配置基础码详情表信息
     *
     * @param modifyJumpYardSizeDetailDto 更新跳码配置基础码详情表信息
     * @return 更新跳码配置基础码详情表信息
     */
    Boolean update(JumpYardSizeDetailModifyDto modifyJumpYardSizeDetailDto);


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
    JumpYardSizeDetail queryById(String id);


    /**
     * 根据条件查询跳码配置基础码详情表 信息
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表 信息
     */
    JumpYardSizeDetail queryByModel(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto);


    /**
     * 查询跳码配置基础码详情表列表（不分页）
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    List<JumpYardSizeDetail> queryList(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto);


    /**
     * 分页查询跳码配置基础码详情表列表
     *
     * @param queryJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    PageInfo<DataJumpYardSizeDetailViewDto> queryJumpYardSizeDetailPage(DataJumpYardSizeDetailQueryDto queryJumpYardSizeDetailDto);

}
