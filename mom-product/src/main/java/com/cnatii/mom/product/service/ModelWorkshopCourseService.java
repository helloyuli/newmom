package com.cnatii.mom.product.service;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
public interface ModelWorkshopCourseService {
    /**
     * 据modelId-查询-加工方案模板
     * @param modelId 款式id
     * @return 返回列表
     */
    Object courseTemplateByModelId(String modelId);
}
