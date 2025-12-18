package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskUserMatchingQueryDto;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 打版任务用户匹配表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-11-10
 */
public interface ModelSamplingTaskUserMatchingService {

    RestResult<String> importExcel(MultipartFile file);

    /**
     * 根据条件筛选进行匹配纸样师
     * @param queryModelSamplingTaskUserMatchingVo
     * @return
     */
    Boolean match(ModelSamplingTaskUserMatchingQueryDto queryModelSamplingTaskUserMatchingVo);

}
