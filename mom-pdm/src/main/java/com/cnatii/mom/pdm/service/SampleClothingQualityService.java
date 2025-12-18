package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingQualityViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 样衣品质分析 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
public interface SampleClothingQualityService {

    /**
     * 新增样衣品质分析
     * @param addDto
     * @return
     */
    Boolean add(SampleClothingQualityAddDto addDto);

    /**
     * 更新样衣品质分析
     * @param modifyDto
     * @return
     */
    Boolean update(SampleClothingQualityModifyDto modifyDto);
}
