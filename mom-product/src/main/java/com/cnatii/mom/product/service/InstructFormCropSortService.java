package com.cnatii.mom.product.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.InstructFormCropSortAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropSortModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.vo.input.MergeVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiInstructFormSortBiweeklyExportVo;
import com.cnatii.mom.product.vo.output.ColorMeasureList;
import com.cnatii.mom.product.vo.output.InstructFormCropSortTaskVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 工作指令单裁剪顺序信息表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface InstructFormCropSortService {


    /**
     * 合并元素
     *
     * @param instructFormId
     * @param indexList
     * @return
     */
    public Boolean merge(String instructFormId, List<InstructFormCropSortAddDto> indexList);


    /**
     * 合并元素
     *
     *
     * @param mergeVo
     * @return
     */
    public Boolean mergeTask(MergeVo mergeVo);

    /**
     * 拆分元素
     *
     * @param instructFormId
     * @param indexList
     * @return
     */
    public Boolean split(String instructFormId, List<InstructFormCropSortAddDto> indexList);


    /**
     * 根据款式主键获取该款式下最大顺序号
     * @param modelId
     * @return
     */
    Long  queryModelMaxNexNumber(String modelId);


    /**
     * 根据款式id 查询颜色,尺码集合
     * @param modelId
     * @return
     */
    ColorMeasureList queryColorMeasureByModelId(String modelId);


    /**
     * 查询款式下顺序号
     * @param queryInstructFormCropSortDto
     * @return
     */
    InstructFormCropSortTaskVo queryByInstructFormId(InstructFormCropSortQueryDto queryInstructFormCropSortDto);


    /**
     * 根据条件导出顺序号
     * @param response
     * @param queryInstructFormCropSortDto
     */
    public void exportXls(HttpServletResponse response, InstructFormCropSortQueryDto queryInstructFormCropSortDto);

    /**
     * 双周计划查询顺序号
     * @param queryDto
     * @return
     */
    List<InstructFormCropSortViewDto> querySortList(InstructFormCropSortQueryDto queryDto);


    /**
     * 双周计划查询顺序号
     * @param queryDto
     * @return
     */
    PageInfo<InstructFormCropSortViewDto> queryInstructFormCropSortPage(InstructFormCropSortQueryDto queryDto);


    /**
     * 双周计划查询顺序号 不分页
     * @param queryDto
     * @return
     */
    List<InstructFormCropSortViewDto> queryList(InstructFormCropSortQueryDto queryDto);

    /**
     * 编辑顺序号-数量
     * @param sortModifyDto
     * @return
     */
    Boolean editSortNum(InstructFormCropSortModifyDto sortModifyDto);


    /**
     * 检查编辑排序编号
     *
     * @param sortModifyDto 排序修改数据
     * @return {@link String }
     */
    String checkEditSortNum(InstructFormCropSortModifyDto sortModifyDto);

    /**
     * 双周计划导出顺序号
     * @param response
     * @param cropSortQueryDto
     */
    void biweePlanExportXls(HttpServletResponse response, InstructFormCropSortQueryDto cropSortQueryDto);

    /**
     * 双周计划导入顺序号
     * @param file
     * @return
     */
    RestResult<List<EasyPoiInstructFormSortBiweeklyExportVo>> biweePlanImportSort(MultipartFile file, String productInstructFormId);

    /**
     * 根据条件查询顺序号列表
     * @param objectNode
     * @return
     */
    Object querySerialNumberList(ObjectNode objectNode);


    /**
     * 查询尺码列表
     *
     * @param objectNode 对象节点
     * @return {@link Object }
     */
    Object queryMeasureList(ObjectNode objectNode);

    /**
     * 置顶排序
     * @param idList
     * @return
     */
    Boolean biweePlanToppingSort(List<String> idList);

    /**
     * 拖拽排序
     * @param idList
     * @return
     */
    Boolean biweePlanDragSort(List<String> idList);

    /**
     * 基础数据尺码查询
     * @param queryInstructFormCropSortDto
     * @return
     */
    List<ObjectNode> dataSizeQuery(InstructFormCropSortQueryDto queryInstructFormCropSortDto);

    /**
     * 双周计划尺码排序
     * @param param
     * @return
     */
    Boolean biweeSizePlanDragSort(String param);

    /**
     * 款式颜色货号查询
     * @param queryInstructFormCropSortDto
     * @return
     */
    List<ObjectNode> modelColorQuery(InstructFormCropSortQueryDto queryInstructFormCropSortDto);

    /**
     * 颜色拖拽排序
     * @param param
     * @return
     */
    Boolean biweeColorPlanDragSort(String param);

    /**
     * 查询-双周多选顺序号指定排序
     * @param param
     * @return
     */
    List<InstructFormCropSortViewDto> biweeQueryAppointSort(String param);


    /**
     * 保存-双周顺序号指定排序
     * @param param
     * @return
     */
    Boolean biweeSaveAppointSort(String param);


    /**
     * 设置生成培训样菲票
     * @param param
     * @return
     */
    Boolean generateTrainPrint(String param);

    /**
     * 异步设置生成培训样菲票
     * @param param
     */
    void asyncGenerateTrainPrint(String param);

    /**
     * 查询tab切换工作指令单序号排序
     *
     * @param param
     * @return
     */
    List<JSONObject> queryTabSort(String param);

    /**
     * 查询培训样菲票数据
     * @param param
     * @return
     */
    List<JSONObject> queryTrainPrint(String param);


    /**
     *  查询顺序号下拉
     *
     * @param id 主键
     * @return {@link List }<{@link JSONObject }>
     */
    List<JSONObject> optionsSortNum(String id);
}
