package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.query.PreAttendeeTemplateQueryDto;
import com.cnatii.mom.common.product.dto.view.PreAttendeeTemplateViewDto;
import com.cnatii.mom.product.vo.input.PreAttendeeTemplateBtachVo;

import java.util.List;

/**
 * <p>
 * 产前会议-参会人员模板表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
public interface PreAttendeeTemplateService {

    /**
     * 生成产前会议-参会人员模板表
     * @param postPreAttendeeTemplateVo
     * @return
     */
    Boolean add(PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo);

    /**
     * 更新产前会议-参会人员模板表
     * @param postPreAttendeeTemplateVo
     * @return
     */
    Boolean update(PreAttendeeTemplateBtachVo postPreAttendeeTemplateVo);

    /**
     * 发起会议 选择参会人员下拉框查询
     * @param queryPreAttendeeTemplateDto
     * @return
     */
    List<PreAttendeeTemplateBtachVo> queryDropDownList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto);

    /**
     * 产前会议模板查询 列表
     *
     * @param queryPreAttendeeTemplateDto
     * @return
     */
    List<PreAttendeeTemplateViewDto> queryTemplateList(PreAttendeeTemplateQueryDto queryPreAttendeeTemplateDto);

    /**
     * 删除产前会议-参会人员模板表
     * @param id
     * @return
     */
    Boolean delete(String id);
}
