package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.ProcessRouteAddDto;
import com.cnatii.mom.common.product.dto.query.ProcessRouteQueryDto;
import com.cnatii.mom.common.product.dto.view.ProcessRouteViewDto;
import com.cnatii.mom.product.vo.input.ProcessRoutePostVo;
import com.cnatii.mom.product.vo.query.ProcessRouteQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工艺路线表 服务类
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
public interface ProcessRouteService {

    /**
     * 根据款式和货号查询工艺路线表详情
     *
     * @param routeQueryDto 查询参数
     * @author dsj
     * @date 2025/06/12
     */
    List<ProcessRouteViewDto> queryDetailsByTypeAndArticle(ProcessRouteQueryDto routeQueryDto);


    /**
     *  批量生成工艺路线
     *
     * @param param 添加参数
     * @return {@link Boolean }
     */
    Boolean batchAddOrUpdate(String param);

    /**
     * 新增or更新单个工艺路线
     *
     * @param processRouteAddDto 新增dto
     * @return {@link Boolean }
     */
    Boolean addOrUpdate(ProcessRouteAddDto processRouteAddDto);

    /**
     * 批量删除工艺路线表
     *
     * @param ids 工艺路线表ID列表
     * @author dsj
     * @date 2025/06/12
     */
    Boolean batchDelete(List<String> ids);


    /**
     * 批量excel模板导入
     *
     * @param file 文件
     * @author dsj
     * @date 2025/06/12
     */
    Boolean importExcel(MultipartFile file, String modelId);

    /**
     * 通过EXCEL表格批量导出工艺路线表
     *
     * @param file 文件
     */
    Boolean batchImportExcel(MultipartFile file);

    /**
     * 推送款式工艺图
     *
     * @param queryProcessRouteDto 查询dto
     * @return {@link Boolean }
     */
    Boolean pushProcessRout(ProcessRouteQueryDto queryProcessRouteDto);

    /**
     *  根据控制码查询下拉选项
     *
     * @param queryDto 查询参数
     * @return {@link ObjectNode }
     */
    ObjectNode optionsControlCode(ProcessRouteQueryDto queryDto);

    /**
     * 删除工艺路线表
     *
     * @param id 主键
     * @return {@link Boolean }
     */
    Boolean delete(String id);
}
