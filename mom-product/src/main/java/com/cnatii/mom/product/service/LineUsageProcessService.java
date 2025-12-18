package com.cnatii.mom.product.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * <p>
 * 线用量工序表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
public interface LineUsageProcessService {

    /**
     * 导入线用量工序数据
     *
     * @param file        导入文件
     * @param lineUsageId 线用量主表ID
     * @return 导入结果
     */
    Map<String, Object> importValue(MultipartFile file, String lineUsageId);

    /**
     * 删除线用量工序数据
     *
     * @param lineUsageProcessId 线用量工序ID
     * @return 删除结果
     */
    Boolean delete(String lineUsageProcessId);
}
