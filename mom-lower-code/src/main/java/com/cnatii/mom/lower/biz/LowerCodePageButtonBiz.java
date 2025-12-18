package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageButtonAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageButtonModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageButtonQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.lower.entity.CodePageButton;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageButtonBiz extends IService<CodePageButton> {

    /**
     * 新增页面按钮表信息
     *
     * @param addLowerCodePageButtonDto 新增页面按钮表信息
     * @return 新增页面按钮表信息
     */
    Boolean add(LowerCodePageButtonAddDto addLowerCodePageButtonDto);


    /**
     * 批量新增页面按钮表信息
     *
     * @param addLowerCodePageButtonDtoList 批量新增页面按钮表信息
     * @return 批量新增页面按钮表信息
     */
    Boolean batchAdd(List<LowerCodePageButtonAddDto> addLowerCodePageButtonDtoList);


    /**
     * 更新页面按钮表信息
     *
     * @param modifyLowerCodePageButtonDto 更新页面按钮表信息
     * @return 更新页面按钮表信息
     */
    Boolean update(LowerCodePageButtonModifyDto modifyLowerCodePageButtonDto);


    /**
     * 删除页面按钮表信息
     *
     * @param id 页面按钮表Id
     * @return 删除页面按钮表信息
     */
    Boolean delete(Long id);


    /**
     * 根据页面按钮表ID查询页面按钮表信息
     *
     * @param id 页面按钮表ID
     * @return 根据页面按钮表ID查询页面按钮表信息
     */
    CodePageButton queryById(Long id);


    /**
     * 根据条件查询页面按钮表 信息
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表 信息
     */
    CodePageButton queryByModel(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto);


    /**
     * 查询页面按钮表列表（不分页）
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表列表
     */
    List<CodePageButton> queryList(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto);


    /**
     * 分页查询页面按钮表列表
     *
     * @param queryLowerCodePageButtonDto 查询页面按钮表dto
     * @return 页面按钮表列表
     */
    PageInfo<LowerCodePageButtonViewDto> queryLowerCodePageButtonPage(LowerCodePageButtonQueryDto queryLowerCodePageButtonDto);

}
