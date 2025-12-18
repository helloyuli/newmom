package com.cnatii.mom.product.service;


import cn.hutool.json.JSONArray;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessModifyVo;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationModifyVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.ModelPartGetVo;
import com.cnatii.mom.product.vo.output.ModelWorkSchemeGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeAppQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 款式-加工方案 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
public interface ModelWorkSchemeService {





    /**
     * 返回模板:
     * <p>
     * 按照加工方案查询详情
     *
     * @param id
     * @return
     */
    ModelWorkSchemeViewDto queryNewWorkSchemeById(String id);

    /**
     * 返回表格标题:
     * <p>
     * 按照加工方案查询详情
     *
     * @param id
     * @return
     */
    DynamicTableTitleVo queryWorkSchemeTitleById(String id);

    /**
     * 保存加工方案
     *
     * @param schemeAddDto
     * @return
     */
    Boolean saveWorkScheme(ModelWorkSchemeAddDto schemeAddDto);

    /**
     * 修改加工方案
     *
     * @param modifyDto
     * @return
     */
    Boolean modifyWorkScheme(ModelWorkSchemeModifyDto modifyDto);

    /**
     * 删除对应款式加工方案
     *
     * @param workScheme
     * @return
     */
    Boolean deleteWorkScheme(String workScheme);

    /**
     * 0.3.4-生成-加工方案
     *
     * @param addDto 新增参数
     * @return
     */
    Boolean saveWorkSchemeAllocation(ModelWorkSchemeAddDto addDto);

    /**
     * 0.3.4-->裁片流转完善 --> 对应用户数据
     *
     * @param queryDto
     * @return
     */
    PageInfo<ModelWorkSchemeViewDto> queryUserAllocationPage(ModelWorkSchemeQueryDto queryDto);


    /**
     * 0.3.4 ---> 完善裁片流转，只查询自己被分配的流向及标题:
     *
     * @param id 加工方案主表id
     * @return
     */
    Object queryWorkSchemeAllocationByWorkSchemeId(String id);


    /**
     * 0.3.4 ---> 修改加工方-> 完善被分配裁片流转
     *
     * @param modifyObj
     * @return
     */
    Boolean modifySaveWorkSchemeAllocation(Object modifyObj);


    /**
     * 根据加工方案id查询款式bom信息
     *
     * @param objectNode
     * @return
     */
    Object queryModelBomMaterialCodeByWorkSchemeId(ObjectNode objectNode);

    /**
     * 加工方案流向导出
     *
     * @param schemeQueryDto
     * @param response
     */
    void exportWorkScheme(ModelWorkSchemeQueryDto schemeQueryDto, HttpServletResponse response);

    /**
     * @Description: 移动端加工方案设置工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    List<DataWorkshopViewDto> queryWorkSchemeWorkShopByParams(ModelWorkSchemeAppQueryVo queryVo);

    /**
     * @Description: 移动端加工方案设置裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    List<ModelPartGetVo> queryWorkSchemeAllocationByParams(ModelWorkSchemeAppQueryVo queryVo);

    /**
     * @Description: 移动端加工方案设置
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    String updateWorkSchemeAllocation(ModelWorkshopAllocationModifyVo modifyVo);

    /**
     * @Description: 移动端加工方案查询-工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    List<DataWorkshopViewDto> querySchemeWorkshop(ModelWorkSchemeAppQueryVo queryVo);

    /**
     * @Description: 移动端加工方案查询-裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    List<ModelWorkshopCourseViewDto> querySchemePart(ModelWorkSchemeAppQueryVo queryVo);

    /**
     * @Description: 加工方案预览裁片流向
     * @Author: sxm
     * @Date: 2024/3/27 13:54
     */
    ModelWorkSchemeViewDto previewWorkScheme(String id);

    List<ModelWorkSchemeGetVo> querySchemeModelCode(ModelWorkSchemeAppQueryVo queryVo);

    List<ModelPartGetVo> querySchemePartName(ModelWorkSchemeAppQueryVo queryVo);

    List<ModelGetVo> queryWorkSchemeSetModelCode(ModelWorkSchemeAppQueryVo queryVo);

    JSONArray queryWorkSchemeSetPartCode(ModelWorkSchemeAppQueryVo queryVo);

    List<ModelPartGetVo> queryWorkSchemeSetPartName(ModelWorkSchemeAppQueryVo queryVo);

    List<ModelAnalysisProcessGetVo> queryWorkSchemeAnalysisProcessList(ModelWorkSchemeAppQueryVo queryVo);

    Boolean updateWorkSchemeAnalysisProcess(ModelAnalysisProcessModifyVo modifyVo);

    /**
     * 查询款式关联的工段信息
     * @param schemeQueryDto
     * @return
     */
    Object querywWorkshopCodeList(ModelWorkSchemeQueryDto schemeQueryDto);

    /**
     * 查询工段关联的款式信息
     * @param schemeQueryDto 查询工段信息
     * @return
     */
    Object queryByWorkshopCodeList(ModelWorkSchemeQueryDto schemeQueryDto);

    /**
     * 复制加工方案
     * @param workSchemePostVo
     */
    void copyInformation(ModelWorkSchemePostVo workSchemePostVo);


    /**
     * 检查复制信息
     *
     * @param workSchemePostVo 工作计划岗位
     * @return {@link String }
     */
    String checkCopyInformation(ModelWorkSchemePostVo workSchemePostVo);

    /**
     * 完善裁片流向-查询分配审核
     * @param workSchemeId
     * @return
     */
    ObjectNode queryAllocationAuditByWorkSchemeId(String workSchemeId);

    /**
     * 分页查询加工方案
     * @param queryModelWorkSchemeDto
     * @return
     */
    PageInfo<ModelWorkSchemeViewDto> queryModelWorkSchemePage(ModelWorkSchemeQueryDto queryModelWorkSchemeDto);
}
