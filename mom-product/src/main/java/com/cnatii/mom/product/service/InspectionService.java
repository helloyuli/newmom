package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.InspectionAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 巡检管理主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
public interface InspectionService {

    /**
     * 添加
     *
     * @param inspectionAddDto 检查添加数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/12 21:31:04
     */
    Boolean add(InspectionAddDto inspectionAddDto);

    /**
     * 查询检查页面
     *
     * @param queryInspectionDto 查询检验数据
     * @return {@link PageInfo }<{@link InspectionViewDto }>
     * @author lifuhao
     * @date 2024/09/12 21:31:02
     */
    PageInfo<InspectionViewDto> queryInspectionPage(InspectionQueryDto queryInspectionDto);

    /**
     * 更新
     *
     * @param inspectionModifyDto 检查修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 10:09:56
     */
    Boolean update(InspectionModifyDto inspectionModifyDto);
}
