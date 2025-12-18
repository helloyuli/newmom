package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.BedDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.BedDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.BedDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.BedDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.BedDetailViewDto;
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
public interface BedDetailBiz extends IService<BedDetail> {

        /**
         * 新增裁剪指令床次表信息
         *
         * @param addBedDetailDto 新增裁剪指令床次表信息
         * @return 新增裁剪指令床次表信息
         */
        Boolean add(BedDetailAddDto addBedDetailDto);


        /**
         * 批量新增裁剪指令床次表信息
         *
         * @param addBedDetailDtoList 批量新增裁剪指令床次表信息
         * @return 批量新增裁剪指令床次表信息
         */
        Boolean batchAdd(List<BedDetailAddDto> addBedDetailDtoList);


        /**
         * 更新裁剪指令床次表信息
         *
         * @param modifyBedDetailDto 更新裁剪指令床次表信息
         * @return 更新裁剪指令床次表信息
         */
        Boolean update(BedDetailModifyDto modifyBedDetailDto);


        /**
         * 删除裁剪指令床次表信息
         *
         * @param id 裁剪指令床次表Id
         * @return 删除裁剪指令床次表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪指令床次表ID查询裁剪指令床次表信息
         *
         * @param id 裁剪指令床次表ID
         * @return 根据裁剪指令床次表ID查询裁剪指令床次表信息
         */
    BedDetail queryById(String id);


        /**
         * 根据条件查询裁剪指令床次表 信息
         *
         * @param queryBedDetailDto 查询裁剪指令床次表dto
         * @return 裁剪指令床次表 信息
         */
    BedDetail queryByModel(BedDetailQueryDto queryBedDetailDto);


        /**
         * 查询裁剪指令床次表列表（不分页）
         *
         * @param queryBedDetailDto 查询裁剪指令床次表dto
         * @return 裁剪指令床次表列表
         */
        List<BedDetail> queryList(BedDetailQueryDto queryBedDetailDto);


        /**
         * 分页查询裁剪指令床次表列表
         *
         * @param queryBedDetailDto 查询裁剪指令床次表dto
         * @return 裁剪指令床次表列表
         */
        PageInfo<BedDetailViewDto> queryBedDetailPage(BedDetailQueryDto queryBedDetailDto);

        }
