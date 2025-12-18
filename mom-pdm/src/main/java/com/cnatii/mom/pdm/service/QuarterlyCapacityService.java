package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.QuarterlyCapacityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.QuarterlyCapacityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.QuarterlyCapacityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.QuarterlyCapacityViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 开发季度产能表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-10-17
 */
public interface QuarterlyCapacityService {

    /**
     *  新增开发季度产能表
     *
     * @param addDto 新增参数
     * @return {@link Boolean }
     */
    Boolean add(QuarterlyCapacityAddDto addDto);

    /**
     *  修改开发季度产能表
     *
     * @param modifyDto 修改参数
     * @return {@link Boolean }
     */
    Boolean update(QuarterlyCapacityModifyDto modifyDto);

    /**
     *  导入开发季度产能表
     *
     * @param file excel文件
     * @return {@link Boolean }
     */
    Boolean importExcel(MultipartFile file);
}
