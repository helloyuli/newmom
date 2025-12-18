package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSizeGroupDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSizeGroupDetailBiz extends IService<ModelSizeGroupDetail> {

    /**
     * 新增款式尺寸详情表信息
     *
     * @param addModelSizeGroupDetailDto 新增款式尺寸详情表信息
     * @return 新增款式尺寸详情表信息
     */
    Boolean add(ModelSizeGroupDetailAddDto addModelSizeGroupDetailDto);


    /**
     * 批量新增款式尺寸详情表信息
     *
     * @param addModelSizeGroupDetailDtoList 批量新增款式尺寸详情表信息
     * @return 批量新增款式尺寸详情表信息
     */
    Boolean batchAdd(List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList);


    /**
     * 更新款式尺寸详情表信息
     *
     * @param modifyModelSizeGroupDetailDto 更新款式尺寸详情表信息
     * @return 更新款式尺寸详情表信息
     */
    Boolean update(ModelSizeGroupDetailModifyDto modifyModelSizeGroupDetailDto);


    /**
     * 删除款式尺寸详情表信息
     *
     * @param id 款式尺寸详情表Id
     * @return 删除款式尺寸详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸详情表ID查询款式尺寸详情表信息
     *
     * @param id 款式尺寸详情表ID
     * @return 根据款式尺寸详情表ID查询款式尺寸详情表信息
     */
    ModelSizeGroupDetail queryById(String id);


    /**
     * 根据条件查询款式尺寸详情表 信息
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表 信息
     */
    ModelSizeGroupDetail queryByModel(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto);


    /**
     * 查询款式尺寸详情表列表（不分页）
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表列表
     */
    List<ModelSizeGroupDetail> queryList(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto);


    /**
     * 分页查询款式尺寸详情表列表
     *
     * @param queryModelSizeGroupDetailDto 查询款式尺寸详情表dto
     * @return 款式尺寸详情表列表
     */
    PageInfo<ModelSizeGroupDetailViewDto> queryModelSizeGroupDetailPage(ModelSizeGroupDetailQueryDto queryModelSizeGroupDetailDto);

}
