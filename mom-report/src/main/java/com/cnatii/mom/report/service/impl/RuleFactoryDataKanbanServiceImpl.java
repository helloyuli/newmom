package com.cnatii.mom.report.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.enums.report.RuleBrandCompleteType;
import com.cnatii.mom.common.enums.report.RuleFactoryDataKanbanEnum;
import com.cnatii.mom.common.enums.report.RuleRegionTypeEnum;
import com.cnatii.mom.common.report.dto.add.RuleBrandCompleteMonitorAddDto;
import com.cnatii.mom.common.report.dto.add.RuleBrandOrderMonitorAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleBrandOrderMonitorModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandCompleteMonitorQueryDto;
import com.cnatii.mom.common.report.dto.query.RuleBrandOrderMonitorQueryDto;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.report.biz.RuleBrandCompleteMonitorBiz;
import com.cnatii.mom.report.biz.RuleBrandOrderMonitorBiz;
import com.cnatii.mom.report.biz.RuleFactoryDataKanbanBiz;
import com.cnatii.mom.report.entity.RuleBrandCompleteMonitor;
import com.cnatii.mom.report.entity.RuleBrandOrderMonitor;
import com.cnatii.mom.report.entity.RuleFactoryDataKanban;
import com.cnatii.mom.report.service.RuleFactoryDataKanbanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

/**
 * <p>
 * 工厂数据看板规则 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Service
@RequiredArgsConstructor
public class RuleFactoryDataKanbanServiceImpl implements RuleFactoryDataKanbanService {

    private final RuleFactoryDataKanbanBiz biz;
    private final RuleBrandOrderMonitorBiz ruleBrandOrderMonitorBiz;
    private final RuleBrandCompleteMonitorBiz ruleBrandCompleteMonitorBiz;

    private final DataBrandClient dataBrandClient;


    /**
     * 查询工厂数据看板规则
     * @return 返回结果
     */
    @Override
    public JSONArray queryRuleFactoryDataKanban() {

        //查询默认启动状态的数据
        List<RuleFactoryDataKanban> ruleFactoryDataKanbans = biz.queryList(RuleFactoryDataKanbanQueryDto.builder().showStatus(Boolean.TRUE).build());
        //按照区域类型分组
        Map<Integer, List<RuleFactoryDataKanban>> regionTypeGroup = ruleFactoryDataKanbans.stream().collect(Collectors.groupingBy(RuleFactoryDataKanban::getRegionType));

        //看板列表展示
        JSONArray returnKanbanRegionTypeArray = new JSONArray();

        //循环遍历 (区域分组、配置类型)
        regionTypeGroup.forEach((regionType, ruleFactoryDataKanbanList)-> {

            //大屏明细
            JSONObject kanbanRegionTypeJSON = new JSONObject();
            //看板区域数据
            kanbanRegionTypeJSON.put("regionType", regionType);
            kanbanRegionTypeJSON.put("regionTypeName", RuleRegionTypeEnum.getNameByCode(regionType));


            //看板区域规则列表
            JSONArray ruleFactoryDataKanbanArray = new JSONArray();
            //遍历看板规则数据
            ruleFactoryDataKanbanList.forEach(ruleFactoryDataKanban -> {

                JSONObject ruleFactoryDataKanbanJSON = new JSONObject();
                //看板名称
                ruleFactoryDataKanbanJSON.put("code", ruleFactoryDataKanban.getCode());
                ruleFactoryDataKanbanJSON.put("name", ruleFactoryDataKanban.getName());
                ruleFactoryDataKanbanJSON.put("id", ruleFactoryDataKanban.getId());
                ruleFactoryDataKanbanJSON.put("key", ruleFactoryDataKanban.getId());

                //根据配置查询对应的数据
                if (StrUtil.isNotBlank(ruleFactoryDataKanban.getTypeConfigure())){
                    //查询其他配置
                    //显示类型
                    ruleFactoryDataKanbanJSON.put("showType", ruleFactoryDataKanban.getShowType());
                    //显示配置
                    ruleFactoryDataKanbanJSON.put("typeConfigure", ruleFactoryDataKanban.getTypeConfigure());
                    //自定义数量
                    ruleFactoryDataKanbanJSON.put("customNumber", ruleFactoryDataKanban.getCustomNumber());

                }else {
                    //查询明细配置（季度品牌监控、季度品牌完成情况总览）
                    if (Integer.parseInt(ruleFactoryDataKanban.getCode()) == RuleFactoryDataKanbanEnum.QUARTER_BRAND_COMPLETE.getCode()){
                        //查询配置(季度品牌完成情况总览)
                        queryQuarterBrandComplete(ruleFactoryDataKanban, ruleFactoryDataKanbanJSON);

                    }else if (Integer.parseInt(ruleFactoryDataKanban.getCode()) == RuleFactoryDataKanbanEnum.QUARTER_BRAND_MONITOR.getCode()) {
                        //查询配置(季度品牌监控)
                        queryQuarterBrandMonitor(ruleFactoryDataKanban, ruleFactoryDataKanbanJSON);
                    }else if (Integer.parseInt(ruleFactoryDataKanban.getCode()) == RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode()) {
                        //季度选择
                        ruleFactoryDataKanbanJSON.put("quarterCode", ruleFactoryDataKanban.getQuarterCode());
                    }

                }
                //配置明细
                ruleFactoryDataKanbanArray.add(ruleFactoryDataKanbanJSON);
            });

            //区域列表数据
            kanbanRegionTypeJSON.put("ruleFactoryDataKanbanList", ruleFactoryDataKanbanArray);
            //返回数据
            returnKanbanRegionTypeArray.add(kanbanRegionTypeJSON);
        });
        return returnKanbanRegionTypeArray;
    }



    /**
     * 保存工厂数据看板规则
     * @param param json字符串
     * @return 返回结果
     */
    @Override
    public Boolean save(String param) {

        AtomicBoolean returnBoolean = new AtomicBoolean(true);
        //看板配置页面列表
        JSONArray returnKanbanRegionTypeArray = JSONArray.parseArray(param);
        for (int i = 0; i < returnKanbanRegionTypeArray.size(); i++) {
            //区域列表数据
            JSONObject kanbanRegionTypeJSON = returnKanbanRegionTypeArray.getJSONObject(i);
            JSONArray ruleFactoryDataKanbanList = kanbanRegionTypeJSON.getJSONArray("ruleFactoryDataKanbanList");

            //遍历配置明细数据
            for (int i1 = 0; i1 < ruleFactoryDataKanbanList.size(); i1++) {
                JSONObject ruleFactoryDataKanbanJSON = ruleFactoryDataKanbanList.getJSONObject(i1);
                //主键
                String ruleFactoryDataKanbanId = ruleFactoryDataKanbanJSON.getString("id");
                String key = ruleFactoryDataKanbanJSON.getString("key");
                //配置code
                String code = ruleFactoryDataKanbanJSON.getString("code");

                if (Integer.valueOf(code).equals(RuleFactoryDataKanbanEnum.QUARTER_BRAND_COMPLETE.getCode()) || Integer.valueOf(code).equals(RuleFactoryDataKanbanEnum.QUARTER_BRAND_MONITOR.getCode())){
                    //季度品牌总览、在线监控配置设置
                    //更新配置明细
                    if (Integer.parseInt(code) == RuleFactoryDataKanbanEnum.QUARTER_BRAND_COMPLETE.getCode()){
                        //保存配置数据（季度品牌完成情况总览）
                        saveOrUpdateQuarterBrandComplete(ruleFactoryDataKanbanJSON, ruleFactoryDataKanbanId);

                    }else if (Integer.parseInt(code) == RuleFactoryDataKanbanEnum.QUARTER_BRAND_MONITOR.getCode()) {
                        //保存配置数据（季度品牌监控）
                        saveOrUpdateQuarterBrandMonitor(ruleFactoryDataKanbanJSON, ruleFactoryDataKanbanId);
                    }
                }else {
                    //其他配置设置

                    //更新数据(防止customNumber 是null 用mybatis不能设置为空)
                    UpdateWrapper<RuleFactoryDataKanban> dataKanbanUpdateWrapper = new UpdateWrapper<>();
                    //显示类型
                    dataKanbanUpdateWrapper.set("show_type",ruleFactoryDataKanbanJSON.getString("showType"));
                    //自定义数量
                    dataKanbanUpdateWrapper.set("custom_number",ruleFactoryDataKanbanJSON.getString("customNumber"));

                    //如果是季度设置，将季度重新赋值设置
                    if (Integer.valueOf(code).equals(RuleFactoryDataKanbanEnum.QUARTER_CODE.getCode())){
                        dataKanbanUpdateWrapper.set("quarter_code",ruleFactoryDataKanbanJSON.getString("quarterCode"));
                    }

                    dataKanbanUpdateWrapper.eq("id",ruleFactoryDataKanbanId);
                    boolean update = biz.update(dataKanbanUpdateWrapper);
                    if (!update){
                        returnBoolean.set(false);
                    }
                }

            }
        }
        return returnBoolean.get();
    }



    /**
     * 查询配置(季度品牌监控)
     * @param ruleFactoryDataKanban
     * @param ruleFactoryDataKanbanJSON
     */
    private void queryQuarterBrandMonitor(RuleFactoryDataKanban ruleFactoryDataKanban, JSONObject ruleFactoryDataKanbanJSON) {
        //季度品牌监控
        List<RuleBrandOrderMonitor> ruleBrandOrderMonitors = ruleBrandOrderMonitorBiz.queryList(RuleBrandOrderMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanban.getId()).build());

        JSONArray ruleBrandOrderMonitorList = new JSONArray();

        if (CollUtil.isNotEmpty(ruleBrandOrderMonitors)){
            ruleBrandOrderMonitors.forEach(ruleBrandOrderMonitor -> {
                JSONObject brandJSON = new JSONObject();
                //品牌
                brandJSON.put("brandId", ruleBrandOrderMonitor.getBrandId());
                brandJSON.put("brandName", ruleBrandOrderMonitor.getBrandName());
                //接单数量
                brandJSON.put("continueNumber", ruleBrandOrderMonitor.getContinueNumber());
                //投入产量
                brandJSON.put("inputNumber", ruleBrandOrderMonitor.getInputNumber());
                //产出数量
                brandJSON.put("outputNumber", ruleBrandOrderMonitor.getOutputNumber());

                //自定义颜色
                brandJSON.put("color", ruleBrandOrderMonitor.getColor());
                ruleBrandOrderMonitorList.add(brandJSON);
            });
        }else {
            JSONObject brandJSON = new JSONObject();
            //品牌
            brandJSON.put("brandId", "模拟id");
            brandJSON.put("brandName", "模拟品牌");
            //接单数量
            brandJSON.put("continueNumber", 100);
            //投入产量
            brandJSON.put("inputNumber", 20);
            //产出数量
            brandJSON.put("outputNumber", 10);

            brandJSON.put("quarterCode",  null);

            //自定义颜色
            brandJSON.put("color", "#FFA600");
            ruleBrandOrderMonitorList.add(brandJSON);
        }

        //监控数据
        ruleFactoryDataKanbanJSON.put("ruleBrandOrderMonitorList", ruleBrandOrderMonitorList);
    }

    /**
     * 查询配置(季度品牌完成情况总览)
     * @param ruleFactoryDataKanban
     * @param ruleFactoryDataKanbanJSON
     */
    private void queryQuarterBrandComplete(RuleFactoryDataKanban ruleFactoryDataKanban, JSONObject ruleFactoryDataKanbanJSON) {
        //季度品牌完成情况总览
        List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors = ruleBrandCompleteMonitorBiz.queryList(RuleBrandCompleteMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanban.getId()).build());

        JSONArray brandArray = new JSONArray();

        //数据填充
        if (CollUtil.isNotEmpty(ruleBrandCompleteMonitors)){
            //季度品牌完成情况总览按品牌分组
            Map<String, List<RuleBrandCompleteMonitor>> brandIdGroup = ruleBrandCompleteMonitors.stream().collect(Collectors.groupingBy(RuleBrandCompleteMonitor::getBrandId));


            brandIdGroup.forEach((brandId, ruleBrandCompleteMonitorList) -> {

                JSONObject brandJSON = new JSONObject();
                brandJSON.put("brandId", brandId);
                brandJSON.put("key", brandId);
                brandJSON.put("brandName", ruleBrandCompleteMonitorList.get(0).getBrandName());
//                brandJSON.put("ruleBrandCompleteTypeArray", ruleBrandCompleteTypeArray);

                //配套枚举类型
//                JSONArray ruleBrandCompleteTypeArray =  new JSONArray();
                //按照不同类型分组 汇总类型(0-材料配套  1-裁剪完成  2-车缝完成) 分组
                Map<Integer, List<RuleBrandCompleteMonitor>> summaryCompleteTypeGroup = ruleBrandCompleteMonitorList.stream().collect(Collectors.groupingBy(RuleBrandCompleteMonitor::getSummaryCompleteType));
                for (RuleBrandCompleteType ruleBrandCompleteType : RuleBrandCompleteType.values()) {
                    List<RuleBrandCompleteMonitor> brandCompleteMonitors = summaryCompleteTypeGroup.get(ruleBrandCompleteType.getCode());
                    RuleBrandCompleteMonitor ruleBrandCompleteMonitor = brandCompleteMonitors.get(0);
                    //按照不同类型设置数量
                    brandJSON.put("showType"+ruleBrandCompleteType.getCode(), ruleBrandCompleteMonitor.getType());
                    brandJSON.put("customNumber"+ruleBrandCompleteType.getCode(), ruleBrandCompleteMonitor.getCustomNumber());
                }
                brandArray.add(brandJSON);
            });

        }else {
            JSONObject brandJSON = new JSONObject();
            brandJSON.put("brandId", "模拟id");
            brandJSON.put("key", "模拟id");
            brandJSON.put("brandName", "模拟品牌");
            //临时给模拟 数据给前端
            for (RuleBrandCompleteType ruleBrandCompleteType : RuleBrandCompleteType.values()) {
                //展示类型
                brandJSON.put("showType"+ruleBrandCompleteType.getCode(), 0);
                //自定义数量
                brandJSON.put("customNumber"+ruleBrandCompleteType.getCode(), null);
            }

            brandArray.add(brandJSON);



        }

        //季度品牌完成情况总览-返回数据
        ruleFactoryDataKanbanJSON.put("ruleBrandCompleteMonitorList", brandArray);
    }

    /**
     * 保存配置数据（季度品牌完成情况总览）
     * @param ruleFactoryDataKanbanJSON json对象
     * @param ruleFactoryDataKanbanId 规则id
     */
    private void saveOrUpdateQuarterBrandComplete(JSONObject ruleFactoryDataKanbanJSON, String ruleFactoryDataKanbanId) {
        JSONArray ruleBrandCompleteMonitorList = ruleFactoryDataKanbanJSON.getJSONArray("ruleBrandCompleteMonitorList");
        //季度品牌完成情况总览
        List<RuleBrandCompleteMonitor> ruleBrandCompleteMonitors = ruleBrandCompleteMonitorBiz.queryList(RuleBrandCompleteMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanbanId).build());

        //分组处理，后面判断是否是新增或者更新处理
        Map<String, List<RuleBrandCompleteMonitor>> brandIdGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(ruleBrandCompleteMonitors)){
            brandIdGroup.putAll(ruleBrandCompleteMonitors.stream().collect(Collectors.groupingBy(RuleBrandCompleteMonitor::getBrandId)));
        }

        //更新\新增数据
        if (CollUtil.isNotEmpty(ruleBrandCompleteMonitorList)){

            for (int i2 = 0; i2 < ruleBrandCompleteMonitorList.size(); i2++) {

                //配置明细
                JSONObject brandJSON = ruleBrandCompleteMonitorList.getJSONObject(i2);

                //品牌
                String brandId = brandJSON.getString("brandId");
                String brandName = brandJSON.getString("brandName");
                DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(brandId);
                if (dataBrandViewDto != null){
                    brandName = dataBrandViewDto.getBrandName();
                }
                //全部新增
                for (RuleBrandCompleteType brandCompleteType : RuleBrandCompleteType.values()) {
                    String showType = brandJSON.getString("showType" + brandCompleteType.getCode());
                    String customNumber = brandJSON.getString("customNumber" + brandCompleteType.getCode());
                    //新增
                    RuleBrandCompleteMonitor ruleBrandCompleteMonitorAddDto = RuleBrandCompleteMonitor.builder()
                            .ruleFactoryDataKanbanId(ruleFactoryDataKanbanId)
                            .brandId(brandId)
                            .brandName(brandName)
                            .summaryCompleteType(brandCompleteType.getCode())
                            .type(Integer.valueOf(showType))
                            .customNumber(Integer.valueOf(customNumber))
                            .build();
                    ruleBrandCompleteMonitorBiz.save(ruleBrandCompleteMonitorAddDto);
                }
            }
        }

        //删除全部历史数据
        if (CollUtil.isNotEmpty(brandIdGroup) && brandIdGroup.size() > 0){
            List<String> ruleBrandCompleteMonitorIdList = brandIdGroup.entrySet().stream().flatMap(map -> map.getValue().stream()).map(RuleBrandCompleteMonitor::getId).toList();
            ruleBrandCompleteMonitorBiz.removeBatchByIds(ruleBrandCompleteMonitorIdList);
        }
    }


    /**
     * 保存配置数据（季度品牌监控）
     * @param ruleFactoryDataKanbanJSON 监控配置数据
     * @param ruleFactoryDataKanbanId  规则id
     */
    private void saveOrUpdateQuarterBrandMonitor(JSONObject ruleFactoryDataKanbanJSON, String ruleFactoryDataKanbanId) {
        //季度品牌监控
        JSONArray ruleBrandOrderMonitorList = ruleFactoryDataKanbanJSON.getJSONArray("ruleBrandOrderMonitorList");

        List<String> delRuleBrandOrderMonitorIdList = new ArrayList<>();
        List<RuleBrandOrderMonitor> ruleBrandOrderMonitors = ruleBrandOrderMonitorBiz.queryList(RuleBrandOrderMonitorQueryDto.builder().ruleFactoryDataKanbanId(ruleFactoryDataKanbanId).build());
        if (CollUtil.isNotEmpty(ruleBrandOrderMonitors)){
            delRuleBrandOrderMonitorIdList.addAll(ruleBrandOrderMonitors.stream().map(RuleBrandOrderMonitor::getId).toList());
        }

        //新增编辑数据
        if (CollUtil.isNotEmpty(ruleBrandOrderMonitorList)){

            for (int i2 = 0; i2 < ruleBrandOrderMonitorList.size(); i2++) {
                JSONObject brandJSON = ruleBrandOrderMonitorList.getJSONObject(i2);

                String brandId = brandJSON.getString("brandId");
                String brandName = brandJSON.getString("brandName");
                DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(brandId);
                if (dataBrandViewDto != null){
                    brandName = dataBrandViewDto.getBrandName();
                }
                //更新
                String ruleBrandOrderMonitorId = brandJSON.getString("id");
                //接单数量
                Integer continueNumber = brandJSON.getInteger("continueNumber");
                //投入产量
                Integer inputNumber = brandJSON.getInteger("inputNumber");
                //产出数量
                Integer outputNumber = brandJSON.getInteger("outputNumber");

                //季度
                String quarterCode = brandJSON.getString("quarterCode");

                //产出数量
                String color = brandJSON.getString("color");

                if (brandJSON.containsKey("id")){
                    //更新季度品牌数据
                    UpdateWrapper<RuleBrandOrderMonitor> updateRuleBrandOrderMonitor = new UpdateWrapper<>();
                    updateRuleBrandOrderMonitor.set("continue_number", continueNumber);
                    updateRuleBrandOrderMonitor.set("input_number", inputNumber);
                    updateRuleBrandOrderMonitor.set("output_number", outputNumber);
                    updateRuleBrandOrderMonitor.set("brand_id", brandId);
                    updateRuleBrandOrderMonitor.set("brand_name", brandName);
                    updateRuleBrandOrderMonitor.set("color", color);
                    updateRuleBrandOrderMonitor.set("quarter_code", quarterCode);
                    updateRuleBrandOrderMonitor.eq("id",ruleBrandOrderMonitorId);

                    //更新数据
                    ruleBrandOrderMonitorBiz.update(updateRuleBrandOrderMonitor);

                    if (CollUtil.isNotEmpty(delRuleBrandOrderMonitorIdList) && delRuleBrandOrderMonitorIdList.size() > 0){
                        delRuleBrandOrderMonitorIdList.remove(ruleBrandOrderMonitorId);
                    }

                }else {
                    //新增季度品牌监控
                    RuleBrandOrderMonitor ruleBrandOrderMonitorAddDto = RuleBrandOrderMonitor.builder()
                            .brandId(brandId)
                            .brandName(brandName)
                            .continueNumber(continueNumber)
                            .inputNumber(inputNumber)
                            .outputNumber(outputNumber)
                            .ruleFactoryDataKanbanId(ruleFactoryDataKanbanId)
                            .color(color)
                            .build();

                    ruleBrandOrderMonitorBiz.save(ruleBrandOrderMonitorAddDto);
                }

            }

        }

        //删除历史数据
        if (CollUtil.isNotEmpty(delRuleBrandOrderMonitorIdList) && delRuleBrandOrderMonitorIdList.size() > 0){
            ruleBrandOrderMonitorBiz.removeBatchByIds(delRuleBrandOrderMonitorIdList);
        }
    }
}
