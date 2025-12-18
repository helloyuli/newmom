package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodeModelAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeModelModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeModelQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeModelViewDto;
import com.cnatii.mom.lower.entity.CodeModel;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面模块表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodeModelBiz extends IService<CodeModel> {

    /**
     * 新增页面模块表信息
     *
     * @param addLowerCodeModelDto 新增页面模块表信息
     * @return 新增页面模块表信息
     */
    Boolean add(LowerCodeModelAddDto addLowerCodeModelDto);


    /**
     * 批量新增页面模块表信息
     *
     * @param addLowerCodeModelDtoList 批量新增页面模块表信息
     * @return 批量新增页面模块表信息
     */
    Boolean batchAdd(List<LowerCodeModelAddDto> addLowerCodeModelDtoList);


    /**
     * 更新页面模块表信息
     *
     * @param modifyLowerCodeModelDto 更新页面模块表信息
     * @return 更新页面模块表信息
     */
    Boolean update(LowerCodeModelModifyDto modifyLowerCodeModelDto);


    /**
     * 删除页面模块表信息
     *
     * @param id 页面模块表Id
     * @return 删除页面模块表信息
     */
    Boolean delete(String id);


    /**
     * 根据页面模块表ID查询页面模块表信息
     *
     * @param id 页面模块表ID
     * @return 根据页面模块表ID查询页面模块表信息
     */
    CodeModel queryById(String id);


    /**
     * 根据条件查询页面模块表 信息
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表 信息
     */
    CodeModel queryByModel(LowerCodeModelQueryDto queryLowerCodeModelDto);


    /**
     * 查询页面模块表列表（不分页）
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表列表
     */
    List<CodeModel> queryList(LowerCodeModelQueryDto queryLowerCodeModelDto);


    /**
     * 分页查询页面模块表列表
     *
     * @param queryLowerCodeModelDto 查询页面模块表dto
     * @return 页面模块表列表
     */
    PageInfo<LowerCodeModelViewDto> queryLowerCodeModelPage(LowerCodeModelQueryDto queryLowerCodeModelDto);

}
