package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PreAttendeeTemplate;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PreAttendeeTemplateAddDto;
import com.cnatii.mom.common.product.dto.modify.PreAttendeeTemplateModifyDto;
import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员模板表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreAttendeeTemplateBiz extends IService<PreAttendeeTemplate> {

    /**
     * 新增产前会议-参会人员模板表信息
     *
     * @param addPreAttendeeTemplateDto 新增产前会议-参会人员模板表信息
     * @return 新增产前会议-参会人员模板表信息
     */
    Boolean add(PreAttendeeTemplateAddDto addPreAttendeeTemplateDto);


    /**
     * 批量新增产前会议-参会人员模板表信息
     *
     * @param addPreAttendeeTemplateDtoList 批量新增产前会议-参会人员模板表信息
     * @return 批量新增产前会议-参会人员模板表信息
     */
    Boolean batchAdd(List<PreAttendeeTemplateAddDto> addPreAttendeeTemplateDtoList);


    /**
     * 更新产前会议-参会人员模板表信息
     *
     * @param modifyPreAttendeeTemplateDto 更新产前会议-参会人员模板表信息
     * @return 更新产前会议-参会人员模板表信息
     */
    Boolean update(PreAttendeeTemplateModifyDto modifyPreAttendeeTemplateDto);


    /**
     * 删除产前会议-参会人员模板表信息
     *
     * @param id 产前会议-参会人员模板表Id
     * @return 删除产前会议-参会人员模板表信息
     */
    Boolean delete(String id);


    /**
     * 根据产前会议-参会人员模板表ID查询产前会议-参会人员模板表信息
     *
     * @param id 产前会议-参会人员模板表ID
     * @return 根据产前会议-参会人员模板表ID查询产前会议-参会人员模板表信息
     */
    PreAttendeeTemplate queryById(String id);


    /**
     * 根据条件查询产前会议-参会人员模板表 信息
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表 信息
     */
    PreAttendeeTemplate queryByModel(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto);


    /**
     * 查询产前会议-参会人员模板表列表（不分页）
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表列表
     */
    List<PreAttendeeTemplate> queryList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto);


    /**
     * 分页查询产前会议-参会人员模板表列表
     *
     * @param queryPreAttendeeTemplateDto 查询产前会议-参会人员模板表dto
     * @return 产前会议-参会人员模板表列表
     */
    PageInfo<PreAttendeeTemplateViewDto> queryPreAttendeeTemplatePage(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto);

}
