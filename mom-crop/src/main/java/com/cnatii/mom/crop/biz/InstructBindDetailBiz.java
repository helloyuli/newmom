package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailViewDto;
import com.cnatii.mom.crop.entity.InstructBindDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.util.Map;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-11
 */
public interface InstructBindDetailBiz extends IService<InstructBindDetail> {

    /**
     * 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailDto 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean add(InstructBindDetailAddDto addInstructBindDetailDto);


    /**
     * 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailDtoList 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 批量新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Map<Integer, List<InstructBindDetail>> batchAdd(List<InstructBindDetailAddDto> addInstructBindDetailDtoList);
    Boolean batchAddDto(List<InstructBindDetailAddDto> addInstructBindDetailDtoList);


    /**
     * 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param modifyInstructBindDetailDto 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 更新裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean update(InstructBindDetailModifyDto modifyInstructBindDetailDto);


    /**
     * 删除裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param id 裁剪拉布菲票B布种绑定,尺码对应顺序号Id
     * @return 删除裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean delete(String id);


    /**
     * 根据裁剪拉布菲票B布种绑定,尺码对应顺序号ID查询裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param id 裁剪拉布菲票B布种绑定,尺码对应顺序号ID
     * @return 根据裁剪拉布菲票B布种绑定, 尺码对应顺序号ID查询裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    InstructBindDetail queryById(String id);


    /**
     * 根据条件查询裁剪拉布菲票B布种绑定,尺码对应顺序号 信息
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号 信息
     */
    InstructBindDetail queryByModel(InstructBindDetailQueryDto queryInstructBindDetailDto);


    /**
     * 查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表（不分页）
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    List<InstructBindDetail> queryList(InstructBindDetailQueryDto queryInstructBindDetailDto);


    /**
     * 分页查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表
     *
     * @param queryInstructBindDetailDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    PageInfo<InstructBindDetailViewDto> queryInstructBindDetailPage(InstructBindDetailQueryDto queryInstructBindDetailDto);

}
