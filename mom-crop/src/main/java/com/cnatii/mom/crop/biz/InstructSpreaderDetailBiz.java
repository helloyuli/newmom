package com.cnatii.mom.crop.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailViewDto;
import com.cnatii.mom.crop.entity.InstructSpreaderDetail;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 拉布记录详情 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-21
 */
public interface InstructSpreaderDetailBiz extends IService<InstructSpreaderDetail> {

    /**
     * 新增拉布记录详情信息
     *
     * @param addInstructSpreaderDetailDto 新增拉布记录详情信息
     * @return 新增拉布记录详情信息
     */
    Boolean add(InstructSpreaderDetailAddDto addInstructSpreaderDetailDto);


    /**
     * 批量新增拉布记录详情信息
     *
     * @param addInstructSpreaderDetailDtoList 批量新增拉布记录详情信息
     * @return 批量新增拉布记录详情信息
     */
    Boolean batchAdd(List<InstructSpreaderDetailAddDto> addInstructSpreaderDetailDtoList);


    /**
     * 更新拉布记录详情信息
     *
     * @param modifyInstructSpreaderDetailDto 更新拉布记录详情信息
     * @return 更新拉布记录详情信息
     */
    Boolean update(InstructSpreaderDetailModifyDto modifyInstructSpreaderDetailDto);


    /**
     * 删除拉布记录详情信息
     *
     * @param id 拉布记录详情Id
     * @return 删除拉布记录详情信息
     */
    Boolean delete(String id);


    /**
     * 根据拉布记录详情ID查询拉布记录详情信息
     *
     * @param id 拉布记录详情ID
     * @return 根据拉布记录详情ID查询拉布记录详情信息
     */
    InstructSpreaderDetail queryById(String id);


    /**
     * 根据条件查询拉布记录详情 信息
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情 信息
     */
    InstructSpreaderDetail queryByModel(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto);


    /**
     * 查询拉布记录详情列表（不分页）
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情列表
     */
    List<InstructSpreaderDetail> queryList(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto);


    /**
     * 分页查询拉布记录详情列表
     *
     * @param queryInstructSpreaderDetailDto 查询拉布记录详情dto
     * @return 拉布记录详情列表
     */
    PageInfo<InstructSpreaderDetailViewDto> queryInstructSpreaderDetailPage(InstructSpreaderDetailQueryDto queryInstructSpreaderDetailDto);

}
