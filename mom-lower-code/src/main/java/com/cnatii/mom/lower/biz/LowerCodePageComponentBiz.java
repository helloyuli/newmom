package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodePageComponentAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodePageComponentModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodePageComponentQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageComponentViewDto;
import com.cnatii.mom.lower.entity.CodePageComponent;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 页面组件表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
public interface LowerCodePageComponentBiz extends IService<CodePageComponent> {

    /**
     * 新增页面组件表信息
     *
     * @param addLowerCodePageComponentDto 新增页面组件表信息
     * @return 新增页面组件表信息
     */
    Boolean add(LowerCodePageComponentAddDto addLowerCodePageComponentDto);


    /**
     * 批量新增页面组件表信息
     *
     * @param addLowerCodePageComponentDtoList 批量新增页面组件表信息
     * @return 批量新增页面组件表信息
     */
    Boolean batchAdd(List<LowerCodePageComponentAddDto> addLowerCodePageComponentDtoList);


    /**
     * 更新页面组件表信息
     *
     * @param modifyLowerCodePageComponentDto 更新页面组件表信息
     * @return 更新页面组件表信息
     */
    Boolean update(LowerCodePageComponentModifyDto modifyLowerCodePageComponentDto);


    /**
     * 删除页面组件表信息
     *
     * @param id 页面组件表Id
     * @return 删除页面组件表信息
     */
    Boolean delete(Long id);


    /**
     * 根据页面组件表ID查询页面组件表信息
     *
     * @param id 页面组件表ID
     * @return 根据页面组件表ID查询页面组件表信息
     */
    CodePageComponent queryById(Long id);


    /**
     * 根据条件查询页面组件表 信息
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表 信息
     */
    CodePageComponent queryByModel(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto);


    /**
     * 查询页面组件表列表（不分页）
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表列表
     */
    List<CodePageComponent> queryList(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto);


    /**
     * 分页查询页面组件表列表
     *
     * @param queryLowerCodePageComponentDto 查询页面组件表dto
     * @return 页面组件表列表
     */
    PageInfo<LowerCodePageComponentViewDto> queryLowerCodePageComponentPage(LowerCodePageComponentQueryDto queryLowerCodePageComponentDto);

}
