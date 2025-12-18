package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormClothBind;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormClothBindAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormClothBindModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormClothBindQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormClothBindViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
public interface InstructFormClothBindBiz extends IService<InstructFormClothBind> {

    /**
     * 新增菲票打印卷包绑定表信息
     *
     * @param addInstructFormClothBindDto 新增菲票打印卷包绑定表信息
     * @return 新增菲票打印卷包绑定表信息
     */
    Boolean add(InstructFormClothBindAddDto addInstructFormClothBindDto);


    /**
     * 批量新增菲票打印卷包绑定表信息
     *
     * @param addInstructFormClothBindDtoList 批量新增菲票打印卷包绑定表信息
     * @return 批量新增菲票打印卷包绑定表信息
     */
    Boolean batchAdd(List<InstructFormClothBindAddDto> addInstructFormClothBindDtoList);


    /**
     * 更新菲票打印卷包绑定表信息
     *
     * @param modifyInstructFormClothBindDto 更新菲票打印卷包绑定表信息
     * @return 更新菲票打印卷包绑定表信息
     */
    Boolean update(InstructFormClothBindModifyDto modifyInstructFormClothBindDto);


    /**
     * 删除菲票打印卷包绑定表信息
     *
     * @param id 菲票打印卷包绑定表Id
     * @return 删除菲票打印卷包绑定表信息
     */
    Boolean delete(String id);


    /**
     * 根据菲票打印卷包绑定表ID查询菲票打印卷包绑定表信息
     *
     * @param id 菲票打印卷包绑定表ID
     * @return 根据菲票打印卷包绑定表ID查询菲票打印卷包绑定表信息
     */
    InstructFormClothBind queryById(String id);


    /**
     * 根据条件查询菲票打印卷包绑定表 信息
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表 信息
     */
    InstructFormClothBind queryByModel(InstructFormClothBindQueryDto queryInstructFormClothBindDto);


    /**
     * 查询菲票打印卷包绑定表列表（不分页）
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表列表
     */
    List<InstructFormClothBind> queryList(InstructFormClothBindQueryDto queryInstructFormClothBindDto);


    /**
     * 分页查询菲票打印卷包绑定表列表
     *
     * @param queryInstructFormClothBindDto 查询菲票打印卷包绑定表dto
     * @return 菲票打印卷包绑定表列表
     */
    PageInfo<InstructFormClothBindViewDto> queryInstructFormClothBindPage(InstructFormClothBindQueryDto queryInstructFormClothBindDto);

}
