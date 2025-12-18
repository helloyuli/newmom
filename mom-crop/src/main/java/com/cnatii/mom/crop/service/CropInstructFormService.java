package com.cnatii.mom.crop.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.crop.vo.input.CropInfoPostVo;
import com.cnatii.mom.crop.vo.input.FabricObject;
import com.cnatii.mom.crop.vo.output.*;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * <p>
 * 裁剪任务单 服务类 (0.3优化 裁剪指令单功能改成裁剪任务单)
 * <p>
 * *******废弃: 裁剪指令单 服务类 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
public interface CropInstructFormService {
    /**
     * 配套统计-裁剪
     *
     * @param queryDto
     * @return
     */
    List<MatingStatisticViewDto> matingStatisticCJ(MatingStatisticQueryDto queryDto);

    /**
     * 根据条件查询
     *
     * @param cropInstructFormQueryDto
     * @return
     */
    PageInfo<CropInstructFormViewDto> queryListPageList(CropInstructFormQueryDto cropInstructFormQueryDto);

    List<CropInstructFormViewDto> queryList(CropInstructFormQueryDto cropInstructFormQueryDto);

/*
    */
/**
     * 裁剪任务 分配
     *
     * @param cropInstructFormPostVoList
     * @return
     *//*

    public boolean allocation(List<CropInstructFormAddDto> cropInstructFormPostVoList);
*/


    /**
     * 获取拉布机信息
     */
    public List<Column> queryDeviceList(String param);

    /**
     * 根据选择拉布机code 获取所在工厂
     *
     * @param code
     */
    public Column queryPartCodeDevice(String code);


    /**
     * 获取所有分配拉布机的裁剪任务单列表信息
     *
     * @return
     */
    public List<InstructSpreaderGetVo> queryListSpreader(CropInstructFormQueryDto cropInstructFormQueryDto);

    /**
     * 查询裁剪任务单列表---> 部分完成、已完成(查询拉布记录)
     *
     * @param cropInstructFormQueryDto
     * @return
     */
    PageInfo<InstructSpreaderGetVo> queryListRecordSpreaderPage(CropInstructFormQueryDto cropInstructFormQueryDto);


    /**
     * 获取所有季度，阶段，品名下拉状态，领料，裁剪下拉状态
     *
     * @return
     */
    public ColumnList listOptions();


    /**
     * 获取领料单明细
     *
     * @param instructFormId
     * @return
     */
    public PickingDetailViewVo queryFabricPickingDetail(String instructFormId);




    /**
     * 查询打印裁剪计划数据(按照指令单下面的任务查询)
     * @param cropInfoPostVo
     * @return
     */
    CropPlanTimesGetVo queryAllCropFromPrint(CropInfoPostVo cropInfoPostVo);


    /**
     * 修改裁剪时间
     *
     * @param cropInstructFormModifyDto 裁剪任务表单修改dto
     * @return {@link Boolean}
     */
    Boolean modifyCropTimes(CropInstructFormModifyDto cropInstructFormModifyDto);


    /**
     * 根据任务单id查询详情
     *
     * @param id
     * @return
     */
    CropInstructFormViewDto queryById(String id);

    void exportInstructForm(String productCropPlanId, HttpServletResponse response);

    /**
     * 处理领料信息
     *
     * @param fabricObject
     * @return
     */
    boolean addFabricPicking(FabricObject fabricObject);


 /**
  * 撤销分配裁剪任务
  * @param instructFormIdList
  * @return
  */
 Boolean revokeAllocation(List<String> instructFormIdList);

    /**
     * 撤销分配裁剪任务分配数据
     * @param formAllocationIdList
     * @return
     */
    Boolean revokeFormAllocation(List<String> formAllocationIdList);




    /**
     * 查询拉布裁剪报表
     * @param queryCropCropInstructFormDto
     * @return
     */
    PageInfo<ObjectNode> queryInstructFormReport(CropInstructFormQueryDto queryCropCropInstructFormDto,ObjectNode mergeNode);

    /**
     * 查询拉布裁剪报表(新)
     *
     * @param queryCropCropInstructFormDto
     * @param mergeNode
     * @param paging
     * @return
     */
    PageInfo<ObjectNode> queryInstructFormReportNew(CropInstructFormQueryDto queryCropCropInstructFormDto,ObjectNode mergeNode,Boolean paging);

    /**
     * 查询拉布裁剪报表详情数据
     * @param queryCropCropInstructFormDto
     * @return
     */
    List<JSONObject> queryInstructFormReportDetail(CropInstructFormQueryDto queryCropCropInstructFormDto);

    /**
     * 拉布裁剪报表->表头
     * @param queryCropCropInstructFormDto
     * @return
     */
    DynamicTableTitleVo queryInstructFormReportTableTitle(CropInstructFormQueryDto queryCropCropInstructFormDto);

    /**
     * 拉布裁剪报表导出
     *
     * @param queryCropCropInstructFormDto 拉布裁剪报表导出查询dto
     * @param response
     * @author lifuhao
     * @date 2024/11/04 17:09:01
     */
    void exportInstructReportForm(CropInstructFormQueryDto queryCropCropInstructFormDto,HttpServletResponse response);



    /**
     *  获取菲票打印补裁裁剪计划数据
     *
     * @param cropInfoPostVo 裁剪信息
     * @return {@link CropPlanTimesGetVo }
     */
    CropPlanTimesGetVo queryRestockPrint(CropInfoPostVo cropInfoPostVo);


    /**
     *  修改裁剪任务单为停止裁剪
     *
     * @param modifyDto 修改裁剪任务单dto
     * @return {@link Boolean }
     */
    Boolean updateCropInstructFormStop(CropInstructFormModifyDto modifyDto);

    /**
     *  修改裁剪任务单为继续裁剪
     *
     * @param modifyDto 修改裁剪任务单dto
     * @return {@link Boolean }
     */
    Boolean updateCropInstructFormResume(CropInstructFormModifyDto modifyDto);
}
