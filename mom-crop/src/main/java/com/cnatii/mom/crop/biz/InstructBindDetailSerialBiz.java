package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructBindDetailSerialAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailSerialModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailSerialQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailSerialViewDto;
import com.cnatii.mom.crop.entity.InstructBindDetailSerial;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
public interface InstructBindDetailSerialBiz extends IService<InstructBindDetailSerial> {

    /**
     * 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailSerialDto 新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean add(InstructBindDetailSerialAddDto addInstructBindDetailSerialDto);


    /**
     * 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param addInstructBindDetailSerialDtoList 批量新增裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 批量新增裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean batchAdd(List<InstructBindDetailSerialAddDto> addInstructBindDetailSerialDtoList);


    /**
     * 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     *
     * @param modifyInstructBindDetailSerialDto 更新裁剪拉布菲票B布种绑定,尺码对应顺序号信息
     * @return 更新裁剪拉布菲票B布种绑定, 尺码对应顺序号信息
     */
    Boolean update(InstructBindDetailSerialModifyDto modifyInstructBindDetailSerialDto);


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
    InstructBindDetailSerial queryById(String id);


    /**
     * 根据条件查询裁剪拉布菲票B布种绑定,尺码对应顺序号 信息
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号 信息
     */
    InstructBindDetailSerial queryByModel(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto);


    /**
     * 查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表（不分页）
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    List<InstructBindDetailSerial> queryList(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto);


    /**
     * 分页查询裁剪拉布菲票B布种绑定,尺码对应顺序号列表
     *
     * @param queryInstructBindDetailSerialDto 查询裁剪拉布菲票B布种绑定,尺码对应顺序号dto
     * @return 裁剪拉布菲票B布种绑定, 尺码对应顺序号列表
     */
    PageInfo<InstructBindDetailSerialViewDto> queryInstructBindDetailSerialPage(InstructBindDetailSerialQueryDto queryInstructBindDetailSerialDto);

}
