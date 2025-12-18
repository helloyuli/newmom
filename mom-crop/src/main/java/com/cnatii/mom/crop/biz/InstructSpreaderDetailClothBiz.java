package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructSpreaderDetailCloth;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructSpreaderDetailClothAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructSpreaderDetailClothModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructSpreaderDetailClothQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructSpreaderDetailClothViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 拉布记录卷包明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-25
 */
public interface InstructSpreaderDetailClothBiz extends IService<InstructSpreaderDetailCloth> {

    /**
     * 新增拉布记录卷包明细表信息
     *
     * @param addInstructSpreaderDetailClothDto 新增拉布记录卷包明细表信息
     * @return 新增拉布记录卷包明细表信息
     */
    Boolean add(InstructSpreaderDetailClothAddDto addInstructSpreaderDetailClothDto);


    /**
     * 批量新增拉布记录卷包明细表信息
     *
     * @param addInstructSpreaderDetailClothDtoList 批量新增拉布记录卷包明细表信息
     * @return 批量新增拉布记录卷包明细表信息
     */
    Boolean batchAdd(List<InstructSpreaderDetailClothAddDto> addInstructSpreaderDetailClothDtoList);


    /**
     * 更新拉布记录卷包明细表信息
     *
     * @param modifyInstructSpreaderDetailClothDto 更新拉布记录卷包明细表信息
     * @return 更新拉布记录卷包明细表信息
     */
    Boolean update(InstructSpreaderDetailClothModifyDto modifyInstructSpreaderDetailClothDto);


    /**
     * 删除拉布记录卷包明细表信息
     *
     * @param id 拉布记录卷包明细表Id
     * @return 删除拉布记录卷包明细表信息
     */
    Boolean delete(String id);


    /**
     * 根据拉布记录卷包明细表ID查询拉布记录卷包明细表信息
     *
     * @param id 拉布记录卷包明细表ID
     * @return 根据拉布记录卷包明细表ID查询拉布记录卷包明细表信息
     */
    InstructSpreaderDetailCloth queryById(String id);


    /**
     * 根据条件查询拉布记录卷包明细表 信息
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表 信息
     */
    InstructSpreaderDetailCloth queryByModel(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto);


    /**
     * 查询拉布记录卷包明细表列表（不分页）
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表列表
     */
    List<InstructSpreaderDetailCloth> queryList(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto);


    /**
     * 分页查询拉布记录卷包明细表列表
     *
     * @param queryInstructSpreaderDetailClothDto 查询拉布记录卷包明细表dto
     * @return 拉布记录卷包明细表列表
     */
    PageInfo<InstructSpreaderDetailClothViewDto> queryInstructSpreaderDetailClothPage(InstructSpreaderDetailClothQueryDto queryInstructSpreaderDetailClothDto);

}
