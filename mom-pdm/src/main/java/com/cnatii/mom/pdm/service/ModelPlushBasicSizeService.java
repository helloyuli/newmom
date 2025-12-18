package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushBasicSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushBasicSizeViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式基码充绒量表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
public interface ModelPlushBasicSizeService {

    /**
     * 设置基码充绒量
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/06 09:45:17
     */
    Boolean setUpBasicSize(ModelPlushBasicSizeAddDto addDto);

    /**
     * 根据每平方厘米充绒量计算充绒量
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    Boolean calculateRibbon(String param);
}
