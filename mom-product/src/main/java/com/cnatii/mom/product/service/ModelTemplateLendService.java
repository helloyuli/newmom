package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ModelTemplateAddDto;

/**
 * <p>
 * 模板管理出借记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateLendService {


    /**
     * 领用模板
     *
     * @param addDto 添加dto
     */
    void receive(ModelTemplateAddDto addDto);

    /**
     * 归还模板
     *
     * @param addDto 添加dto
     */
    void taReturnTemplate(ModelTemplateAddDto addDto);
}
