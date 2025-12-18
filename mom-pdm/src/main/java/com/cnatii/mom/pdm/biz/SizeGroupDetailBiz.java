package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸库详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SizeGroupDetailBiz extends IService<SizeGroupDetail> {

    /**
     * 新增款式尺寸库详情表信息
     *
     * @param addSizeGroupDetailDto 新增款式尺寸库详情表信息
     * @return 新增款式尺寸库详情表信息
     */
    Boolean add(SizeGroupDetailAddDto addSizeGroupDetailDto);


    /**
     * 批量新增款式尺寸库详情表信息
     *
     * @param addSizeGroupDetailDtoList 批量新增款式尺寸库详情表信息
     * @return 批量新增款式尺寸库详情表信息
     */
    Boolean batchAdd(List<SizeGroupDetailAddDto> addSizeGroupDetailDtoList);


    /**
     * 更新款式尺寸库详情表信息
     *
     * @param modifySizeGroupDetailDto 更新款式尺寸库详情表信息
     * @return 更新款式尺寸库详情表信息
     */
    Boolean update(SizeGroupDetailModifyDto modifySizeGroupDetailDto);


    /**
     * 删除款式尺寸库详情表信息
     *
     * @param id 款式尺寸库详情表Id
     * @return 删除款式尺寸库详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸库详情表ID查询款式尺寸库详情表信息
     *
     * @param id 款式尺寸库详情表ID
     * @return 根据款式尺寸库详情表ID查询款式尺寸库详情表信息
     */
    SizeGroupDetail queryById(String id);


    /**
     * 根据条件查询款式尺寸库详情表 信息
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表 信息
     */
    SizeGroupDetail queryByModel(SizeGroupDetailQueryDto querySizeGroupDetailDto);


    /**
     * 查询款式尺寸库详情表列表（不分页）
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表列表
     */
    List<SizeGroupDetail> queryList(SizeGroupDetailQueryDto querySizeGroupDetailDto);


    /**
     * 分页查询款式尺寸库详情表列表
     *
     * @param querySizeGroupDetailDto 查询款式尺寸库详情表dto
     * @return 款式尺寸库详情表列表
     */
    PageInfo<SizeGroupDetailViewDto> querySizeGroupDetailPage(SizeGroupDetailQueryDto querySizeGroupDetailDto);


}
