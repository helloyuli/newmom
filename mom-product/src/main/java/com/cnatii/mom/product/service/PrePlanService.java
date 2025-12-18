package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.PrePlanAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanBomViewDto;
import com.cnatii.mom.common.product.dto.view.PrePlanViewDto;
import com.cnatii.mom.product.vo.output.PrePlanBomExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 产前计划 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
public interface PrePlanService {

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/15 15:04:55
     */
    Boolean add(PrePlanAddDto addDto);

    /**
     * 查询预计划页面
     *
     * @param queryPrePlanDto 查询预计划数据
     * @return {@link PageInfo }<{@link PrePlanViewDto }>
     * @author lifuhao
     * @date 2024/10/15 15:18:47
     */
    PageInfo<PrePlanViewDto> queryPrePlanPage(PrePlanQueryDto queryPrePlanDto);

    /**
     * 组合查询列表
     *
     * @param queryPrePlanDto 查询预计划数据
     * @return {@link List }<{@link PrePlanViewDto }>
     * @author lifuhao
     * @date 2024/10/15 18:48:26
     */
    PrePlanViewDto combinationQueryList(PrePlanQueryDto queryPrePlanDto);

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/16 09:05:45
     */
    Boolean addOrUpdatePrePlan(PrePlanModifyDto modifyDto);

    /**
     * 下发
     *
     * @param modifyDto 修改数据
     */
    void dispatch(PrePlanModifyDto modifyDto);

    /**
     * 产前计划计划进度图
     *
     * @param id 身份证件
     * @return {@link Object }
     * @author lifuhao
     * @date 2024/10/16 19:57:01
     */
    Object prePlanProgressChart(String id);

    /**
     * 删除
     *
     * @param id 身份证件
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/17 17:04:57
     */
    Boolean delete(String id);

    /**
     * 产前计划bom 导入excel
     *
     * @param file    文件
     * @param modelId
     * @return {@link RestResult }<{@link String }>
     * @author lifuhao
     * @date 2024/10/21 10:26:58
     */
    List<PrePlanBomViewDto> importExcel(MultipartFile file,String modelId);

    /**
     * 产前计划 同步bom
     *
     * @param modelId 型号id
     * @return {@link List }<{@link PrePlanBomViewDto }>
     * @author lifuhao
     * @date 2024/10/21 19:12:54
     */
    List<PrePlanBomViewDto> sysModelBom(String modelId);

    /**
     * 产前计划 导出bom
     *
     * @param prePlanBomExportVos  导出数据
     * @param response              响应
     * @author lifuhao
     * @date 2024/10/21 19:13:50
     */
    void prePlanModelBomExport(List<PrePlanBomExportVo> prePlanBomExportVos, HttpServletResponse response);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link PrePlanViewDto }>
     */
    List<PrePlanViewDto> queryList(PrePlanQueryDto queryDto);
}
