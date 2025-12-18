package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.LineMonthlyProductionAddDto;
import com.cnatii.mom.common.hanger.dto.modify.LineMonthlyProductionModifyDto;
import com.cnatii.mom.common.hanger.dto.query.LineMonthlyProductionQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineMonthlyProductionViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 吊挂产线月计划产值表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-20
 */
public interface LineMonthlyProductionService {

    /**
     * 吊挂产线月计划产值表查询页面 分页
     *
     * @param queryLineMonthlyProductionDto 查询生产线月度生产数据
     * @return {@link PageInfo }<{@link LineMonthlyProductionViewDto }>
     * @author lifuhao
     * @date 2025/03/21 09:03:33
     */
    PageInfo<LineMonthlyProductionViewDto> queryLineMonthlyProductionPage(LineMonthlyProductionQueryDto queryLineMonthlyProductionDto);

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/22 10:18:15
     */
    Boolean add(LineMonthlyProductionAddDto addDto);

    /**
     * 导入数据
     *
     * @param file 文件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/24 14:54:39
     */
    Boolean importValue(MultipartFile file);
}
