package com.cnatii.mom.product.service;

import com.alibaba.fastjson2.JSONArray;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanQueryDto;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 双周计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
public interface BiweeklyPlanService {

    /**
     * 模板:{
     *     "hangerLineCode": "AT01",
     *     "hangerLineId": "123456",
     *     "plantNumber  计划中件数": 20000,
     *     "plantEndTime   已排计划": "2023-01-10",
     *     "plantRefreshTime  计划更新时间": "2023-12-30",
     *     "plantTimeList  日期下面的数据": [
     *         {
     *             "numberSum  合计": 600,
     *             "plantTime  对应的时间()": "2024-01-01",
     *             "biweeklyPlanModelList  款式列表": [
     *                 {
     *                     "modelCode 款号": "35232762220",
     *                     "articleNo 货号": "35232762220-1",
     *                     "biweeklyPlanModelItemList 数据": [
     *                         {
     *                             "serialNumber 顺序号": "8",
     *                             "measures 尺码": "130",
     *                             "number 件数": 122
     *                         },
     *                         {
     *                             "serialNumber  顺序号": "9",
     *                             "measures  尺码": "140",
     *                             "number  件数": 252
     *                         }
     *                     ]
     *                 },
     *                 {
     *                     "款号": "3523276223333",
     *                     "数据": [
     *                         {
     *                             "顺序号": "8",
     *                             "尺码": "130",
     *                             "件数": 122
     *                         },
     *                         {
     *                             "顺序号": "9",
     *                             "尺码": "140",
     *                             "件数": 252
     *                         }
     *                     ]
     *                 }
     *             ]
     *         }
     *     ]
     * }
     *
     * 标准保存
     * {
     *     "hangerLineCode": "AT01",
     *     "hangerLineId": "1728676447760900098",
     *     "plantNumber": 20000,
     *     "plantEndTime": "2023-01-10",
     *     "plantRefreshTime": "2023-12-30",
     *     "plantTimeList": [
     *         {
     *             "numberSum": 226,
     *             "plantTime": "2024-01-16",
     *             "biweeklyPlanModelList": [
     *                 {
     *                     "modelId": "1745263267362189312",
     *                     "modelCode": "K12B424802F",
     *                     "biweeklyPlanModelItemList": [
     *                         {
     *                             "articleNo": "K12B424802FLK",
     *                             "colour": "浅轻卡其",
     *                             "serialNumber": 4,
     *                             "measures": "165",
     *                             "number": 216
     *                         },
     *                         {
     *                             "articleNo": "K12B424802FLK",
     *                             "colour": "浅轻卡其",
     *                             "serialNumber": 5,
     *                             "measures": "165",
     *                             "number": 10
     *                         }
     *                     ]
     *                 },
     *                 {
     *                     "modelId": "1743530394711031808",
     *                     "modelCode": "852427505",
     *                     "biweeklyPlanModelItemList": [
     *                         {
     *                             "articleNo": "852427505-3",
     *                             "colour": "基础黑",
     *                             "serialNumber": 4,
     *                             "measures": "165",
     *                             "number": 216
     *                         },
     *                         {
     *                             "articleNo": "852427505-3",
     *                             "colour": "基础黑",
     *                             "serialNumber": 5,
     *                             "measures": "165",
     *                             "number": 10
     *                         }
     *                     ]
     *                 }
     *             ]
     *         }
     *     ]
     * }

     *
     * 保存产线双周计划
     * @param objectNode
     * @return
     */
    String saveBiweeklyPlan(ObjectNode objectNode);

    /***
     * 查询双周计划最新列表
     * @param queryDto
     * @return
     */
    ArrayNode queryBiweeklyPlanList(BiweeklyPlanQueryDto queryDto);

    /**
     * 按照产线查询最新列表
     * @param queryDto
     * @return
     */
    PageInfo<ObjectNode> queryLineAllBiweeklyPlanPage(BiweeklyPlanQueryDto queryDto);


    /**
     * 按照产线查询双周计划详情
     * @param queryDto
     * @return
     */
    ObjectNode queryLineBiweeklyPlan(BiweeklyPlanQueryDto queryDto);

    /**
     * 根据产线id查询产线数据
     * @param hangerLineId
     * @return
     */
    ObjectNode queryLineByLineId(String hangerLineId);

    /**
     * 预排产 (将未排产的数据，预先排产到日期)
     * @param objectNode
     * @return
     */
    String beforehandScheduling(ObjectNode objectNode);

    /**
     * 双周计划主页预览
     * @param queryDto
     * @return
     */
    ObjectNode homepagePreview(BiweeklyPlanQueryDto queryDto);

    /**
     * 导出主页预览
     * @param queryDto
     * @param response
     */
    void exportPreview(BiweeklyPlanQueryDto queryDto, HttpServletResponse response);

    /**
     * 按照条件查询双周计划款信息
     * @param queryDto
     * @return
     */
    List<String> queryLineModelCode(BiweeklyPlanQueryDto queryDto);


    /**
     * 查询推送预警
     * @return
     */
    Boolean queryPushMessage(BiweeklyPlanQueryDto queryDto);

    JSONArray queryLineDeptLsit(String hangerLineId);

    String initializationOfInterface();

    ArrayNode queryBiweeklyPlanDeptList(BiweeklyPlanQueryDto queryDto);

    String restore();

    ObjectNode getRestoreData();

    ObjectNode homepagePreviewSnapShot(BiweeklyPlanQueryDto queryDto);

    void exportPreviewSnapShot(BiweeklyPlanQueryDto queryDto, HttpServletResponse response);
}
