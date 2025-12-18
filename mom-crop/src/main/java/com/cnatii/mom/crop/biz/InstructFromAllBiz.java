package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFromAll;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFromAllModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪指令任务表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
public interface InstructFromAllBiz extends IService<InstructFromAll> {

        /**
         * 新增裁剪指令任务表信息
         *
         * @param addInstructFromAllDto 新增裁剪指令任务表信息
         * @return 新增裁剪指令任务表信息
         */
        InstructFromAll add(InstructFromAllAddDto addInstructFromAllDto);


        /**
         * 批量新增裁剪指令任务表信息
         *
         * @param addInstructFromAllDtoList 批量新增裁剪指令任务表信息
         * @return 批量新增裁剪指令任务表信息
         */
        Boolean batchAdd(List<InstructFromAllAddDto> addInstructFromAllDtoList);


        /**
         * 更新裁剪指令任务表信息
         *
         * @param modifyInstructFromAllDto 更新裁剪指令任务表信息
         * @return 更新裁剪指令任务表信息
         */
        Boolean update(InstructFromAllModifyDto modifyInstructFromAllDto);


        /**
         * 删除裁剪指令任务表信息
         *
         * @param id 裁剪指令任务表Id
         * @return 删除裁剪指令任务表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪指令任务表ID查询裁剪指令任务表信息
         *
         * @param id 裁剪指令任务表ID
         * @return 根据裁剪指令任务表ID查询裁剪指令任务表信息
         */
    InstructFromAll queryById(String id);


        /**
         * 根据条件查询裁剪指令任务表 信息
         *
         * @param queryInstructFromAllDto 查询裁剪指令任务表dto
         * @return 裁剪指令任务表 信息
         */
    InstructFromAll queryByModel(InstructFromAllQueryDto queryInstructFromAllDto);


        /**
         * 查询裁剪指令任务表列表（不分页）
         *
         * @param queryInstructFromAllDto 查询裁剪指令任务表dto
         * @return 裁剪指令任务表列表
         */
        List<InstructFromAll> queryList(InstructFromAllQueryDto queryInstructFromAllDto);


        /**
         * 分页查询裁剪指令任务表列表
         *
         * @param queryInstructFromAllDto 查询裁剪指令任务表dto
         * @return 裁剪指令任务表列表
         */
        PageInfo<InstructFromAllViewDto> queryInstructFromAllPage(InstructFromAllQueryDto queryInstructFromAllDto);

        }
