package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪指令床次表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-04
 */
public interface BedDetailService {


    /**
     * 分页查询
     *
     * @param queryBedDetailDto 查询床详细信息dto
     * @return {@link PageInfo}<{@link BedDetailViewDto}>
     */
    PageInfo<BedDetailViewDto> queryPage(BedDetailQueryDto queryBedDetailDto);


    /**
     * 通过主键查询
     *
     * @param id id
     * @return {@link BedDetailViewDto}
     */
    BedDetailViewDto queryById(String id);


    /**
     * 裁剪开始
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean cropStart(BedDetailModifyDto modifyDto);
    /**
     * 裁剪结束
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean cropEnd(BedDetailModifyDto modifyDto);

    /**
     * 查询裁剪报工新列表
     * @param queryBedDetailDto
     * @return
     */
    PageInfo<BedDetailViewDto> queryCropNewPage(BedDetailQueryDto queryBedDetailDto);

    ObjectNode queryCropPopUpPrompt(BedDetailQueryDto bedDetailQueryDto);

    List<BedDetailViewDto> queryCropNewList(BedDetailQueryDto queryBedDetailDto);
}
