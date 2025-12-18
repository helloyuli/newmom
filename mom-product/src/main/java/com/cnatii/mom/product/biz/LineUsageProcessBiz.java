package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.LineUsageProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageProcessViewDto;
import com.cnatii.mom.product.entity.LineUsageProcess;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 线用量工序表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
public interface LineUsageProcessBiz extends IService<LineUsageProcess> {

    /**
     * 新增线用量工序表信息
     *
     * @param addLineUsageProcessDto 新增线用量工序表信息
     * @return 新增线用量工序表信息
     */
    Boolean add(LineUsageProcessAddDto addLineUsageProcessDto);


    /**
     * 批量新增线用量工序表信息
     *
     * @param addLineUsageProcessDtoList 批量新增线用量工序表信息
     * @return 批量新增线用量工序表信息
     */
    Boolean batchAdd(List<LineUsageProcessAddDto> addLineUsageProcessDtoList);


    /**
     * 更新线用量工序表信息
     *
     * @param modifyLineUsageProcessDto 更新线用量工序表信息
     * @return 更新线用量工序表信息
     */
    Boolean update(LineUsageProcessModifyDto modifyLineUsageProcessDto);


    /**
     * 删除线用量工序表信息
     *
     * @param id 线用量工序表Id
     * @return 删除线用量工序表信息
     */
    Boolean delete(String id);


    /**
     * 根据线用量工序表ID查询线用量工序表信息
     *
     * @param id 线用量工序表ID
     * @return 根据线用量工序表ID查询线用量工序表信息
     */
    LineUsageProcess queryById(String id);


    /**
     * 根据条件查询线用量工序表 信息
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表 信息
     */
    LineUsageProcess queryByModel(LineUsageProcessQueryDto queryLineUsageProcessDto);


    /**
     * 查询线用量工序表列表（不分页）
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表列表
     */
    List<LineUsageProcess> queryList(LineUsageProcessQueryDto queryLineUsageProcessDto);


    /**
     * 分页查询线用量工序表列表
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表列表
     */
    PageInfo<LineUsageProcessViewDto> queryLineUsageProcessPage(LineUsageProcessQueryDto queryLineUsageProcessDto);

}
