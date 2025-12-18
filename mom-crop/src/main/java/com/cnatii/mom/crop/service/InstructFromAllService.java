package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.crop.dto.add.AllocationCropBedAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFromAllModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪指令任务表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
public interface InstructFromAllService {

    /**
     * 分页查询裁剪指令单
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo}<{@link InstructFromAllViewDto}>
     */
    PageInfo<InstructFromAllViewDto> queryPage(InstructFromAllQueryDto queryDto);


    /**
     * 通过主键查询裁剪指令单
     *
     * @param id id
     * @return {@link InstructFromAllViewDto}
     */
    InstructFromAllViewDto queryById(String id);


    /**
     * 裁剪分配
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean allocationCropBed(AllocationCropBedAddDto addDto);
}
