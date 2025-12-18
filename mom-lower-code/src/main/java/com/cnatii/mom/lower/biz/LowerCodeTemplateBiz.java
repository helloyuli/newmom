package com.cnatii.mom.lower.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.lower.dto.add.LowerCodeTemplateAddDto;
import com.cnatii.mom.common.lower.dto.modify.LowerCodeTemplateModifyDto;
import com.cnatii.mom.common.lower.dto.query.LowerCodeTemplateQueryDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodeTemplateViewDto;
import com.cnatii.mom.lower.entity.CodeTemplate;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 导入模板表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
public interface LowerCodeTemplateBiz extends IService<CodeTemplate> {

    /**
     * 新增导入模板表信息
     *
     * @param addLowerCodeTemplateDto 新增导入模板表信息
     * @return 新增导入模板表信息
     */
    Boolean add(LowerCodeTemplateAddDto addLowerCodeTemplateDto);


    /**
     * 批量新增导入模板表信息
     *
     * @param addLowerCodeTemplateDtoList 批量新增导入模板表信息
     * @return 批量新增导入模板表信息
     */
    Boolean batchAdd(List<LowerCodeTemplateAddDto> addLowerCodeTemplateDtoList);


    /**
     * 更新导入模板表信息
     *
     * @param modifyLowerCodeTemplateDto 更新导入模板表信息
     * @return 更新导入模板表信息
     */
    Boolean update(LowerCodeTemplateModifyDto modifyLowerCodeTemplateDto);


    /**
     * 删除导入模板表信息
     *
     * @param id 导入模板表Id
     * @return 删除导入模板表信息
     */
    Boolean delete(Long id);


    /**
     * 根据导入模板表ID查询导入模板表信息
     *
     * @param id 导入模板表ID
     * @return 根据导入模板表ID查询导入模板表信息
     */
    CodeTemplate queryById(Long id);


    /**
     * 根据条件查询导入模板表 信息
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表 信息
     */
    CodeTemplate queryByModel(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto);


    /**
     * 查询导入模板表列表（不分页）
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表列表
     */
    List<CodeTemplate> queryList(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto);


    /**
     * 分页查询导入模板表列表
     *
     * @param queryLowerCodeTemplateDto 查询导入模板表dto
     * @return 导入模板表列表
     */
    PageInfo<LowerCodeTemplateViewDto> queryLowerCodeTemplatePage(LowerCodeTemplateQueryDto queryLowerCodeTemplateDto);

}
