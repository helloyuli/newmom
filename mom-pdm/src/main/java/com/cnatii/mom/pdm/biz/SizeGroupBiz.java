package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SizeGroup;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸库 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SizeGroupBiz extends IService<SizeGroup> {

    /**
     * 新增款式尺寸库信息
     *
     * @param addSizeGroupDto 新增款式尺寸库信息
     * @return 新增款式尺寸库信息
     */
    Boolean add(SizeGroupAddDto addSizeGroupDto);


    /**
     * 批量新增款式尺寸库信息
     *
     * @param addSizeGroupDtoList 批量新增款式尺寸库信息
     * @return 批量新增款式尺寸库信息
     */
    Boolean batchAdd(List<SizeGroupAddDto> addSizeGroupDtoList);


    /**
     * 更新款式尺寸库信息
     *
     * @param modifySizeGroupDto 更新款式尺寸库信息
     * @return 更新款式尺寸库信息
     */
    Boolean update(SizeGroupModifyDto modifySizeGroupDto);


    /**
     * 删除款式尺寸库信息
     *
     * @param id 款式尺寸库Id
     * @return 删除款式尺寸库信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸库ID查询款式尺寸库信息
     *
     * @param id 款式尺寸库ID
     * @return 根据款式尺寸库ID查询款式尺寸库信息
     */
    SizeGroup queryById(String id);


    /**
     * 根据条件查询款式尺寸库 信息
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库 信息
     */
    SizeGroup queryByModel(SizeGroupQueryDto querySizeGroupDto);


    /**
     * 查询款式尺寸库列表（不分页）
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库列表
     */
    List<SizeGroup> queryList(SizeGroupQueryDto querySizeGroupDto);


    /**
     * 分页查询款式尺寸库列表
     *
     * @param querySizeGroupDto 查询款式尺寸库dto
     * @return 款式尺寸库列表
     */
    PageInfo<SizeGroupViewDto> querySizeGroupPage(SizeGroupQueryDto querySizeGroupDto);

}
