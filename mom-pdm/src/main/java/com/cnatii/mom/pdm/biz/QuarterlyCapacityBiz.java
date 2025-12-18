package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.QuarterlyCapacity;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.QuarterlyCapacityViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发季度产能表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
public interface QuarterlyCapacityBiz extends IService<QuarterlyCapacity> {

    /**
     * 新增开发季度产能表信息
     *
     * @param addQuarterlyCapacityDto 新增开发季度产能表信息
     * @return 新增开发季度产能表信息
     */
    Boolean add(QuarterlyCapacityAddDto addQuarterlyCapacityDto);


    /**
     * 批量新增开发季度产能表信息
     *
     * @param addQuarterlyCapacityDtoList 批量新增开发季度产能表信息
     * @return 批量新增开发季度产能表信息
     */
    Boolean batchAdd(List<QuarterlyCapacityAddDto> addQuarterlyCapacityDtoList);


    /**
     * 更新开发季度产能表信息
     *
     * @param modifyQuarterlyCapacityDto 更新开发季度产能表信息
     * @return 更新开发季度产能表信息
     */
    Boolean update(QuarterlyCapacityModifyDto modifyQuarterlyCapacityDto);


    /**
     * 删除开发季度产能表信息
     *
     * @param id 开发季度产能表Id
     * @return 删除开发季度产能表信息
     */
    Boolean delete(String id);


    /**
     * 根据开发季度产能表ID查询开发季度产能表信息
     *
     * @param id 开发季度产能表ID
     * @return 根据开发季度产能表ID查询开发季度产能表信息
     */
    QuarterlyCapacity queryById(String id);


    /**
     * 根据条件查询开发季度产能表 信息
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表 信息
     */
    QuarterlyCapacity queryByModel(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto);


    /**
     * 查询开发季度产能表列表（不分页）
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表列表
     */
    List<QuarterlyCapacity> queryList(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto);


    /**
     * 分页查询开发季度产能表列表
     *
     * @param queryQuarterlyCapacityDto 查询开发季度产能表dto
     * @return 开发季度产能表列表
     */
    PageInfo<QuarterlyCapacityViewDto> queryQuarterlyCapacityPage(QuarterlyCapacityQueryDto queryQuarterlyCapacityDto);

}
