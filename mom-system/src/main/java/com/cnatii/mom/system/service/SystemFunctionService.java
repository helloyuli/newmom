package com.cnatii.mom.system.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-16
 */
public interface SystemFunctionService {
    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);
    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);
}
