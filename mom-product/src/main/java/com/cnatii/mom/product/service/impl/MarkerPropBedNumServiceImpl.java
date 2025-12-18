package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.NumberUtils;
import com.cnatii.mom.common.crop.client.InstructFormBedClient;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.product.InstructCropWorkshopType;
import com.cnatii.mom.common.enums.product.ProductInstructCropStatus;
import com.cnatii.mom.common.product.dto.add.MarkerPropArticleNoMergeAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBedModifyDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.MarkerPropBedNumService;
import com.cnatii.mom.product.service.MarkerPropService;
import com.cnatii.mom.product.service.ModelBomService;
import com.cnatii.mom.product.vo.input.MarkerPropBedBunSaveSuitVo;
import com.cnatii.mom.product.vo.input.MarkerPropBedSplitPutVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedNumTableQueryVo;
import com.cnatii.mom.product.vo.query.MarkerPropBedQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架配比床次尺码数量表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */

@RequiredArgsConstructor
@Service
@Slf4j
public class MarkerPropBedNumServiceImpl implements MarkerPropBedNumService {

    private final MarkerPropBedNumBiz markerPropBedNumBiz;
    private final MarkerPropBedBiz markerPropBedBiz;
    private final MarkerPropBiz markerPropBiz;
    private final DataSizeClient dataSizeClient;
    private final OrderDetailsBiz orderDetailsBiz;
    private final MarkerPropBatchBiz markerPropBatchBiz;
    private final ModelSizeBiz modelSizeBiz;
    private final ModelBiz modelBiz;
    private final ModelColourGroupBiz colourGroupBiz;
    private final ModelBomItemBiz modelBomItemBiz;
    private final ModelBomBiz modelBomBiz;
    private final ModelBomService modelBomService;
    private final InstructSettingSortBiz instructSettingSortBiz;
    private final InstructCropBiz instructCropBiz;
    private final InstructSettingOrderBiz instructSettingOrderBiz;
    private final InstructFormBedClient instructFormBedClient;
    private final MarkerPropArticleNoMergeBiz markerPropArticleNoMergeBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    @Lazy
    private MarkerPropService markerPropService;


    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    /**
     * 标记视图
     * 订单信息-麦架配比
     *
     * @param batchId          批次id
     * @param oldArticleNo     文章编号
     * @param partCode         零件代码
     * @param markPropListFlag 是否为唛架列表查询的标志，
     * @return {@link Object}
     */
    @Override
    public Object markerView(String batchId, String oldArticleNo, String partCode, Boolean markPropListFlag) {


        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        //按照货号查询套装货号
        Model model = modelBiz.queryById(markerPropBatch.getStyleId());
//        List<ModelColourGroup> colourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(markerPropBatch.getStyleId()).oldArticleNo(oldArticleNo).build());


        List<MarkerProp> propList = markerPropBiz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId).oldArticleNo(oldArticleNo).partCode(partCode).build());
        if (CollectionUtil.isEmpty(propList)) {
            return null;
        }

        List<MarkerPropBedViewDto> bedlist = markerPropBedBiz.selectBed(null, batchId, oldArticleNo, partCode,null);

        List<MarkerPropBedNumViewDto> bedNumlist = markerPropBedNumBiz.selectBedNum(null, batchId, oldArticleNo, partCode,null);

        String styleId = propList.get(0).getStyleId();
        //[部位1,部位2,部位3]
        Set<String> propIdSet = propList.stream().map(MarkerProp::getId).collect(Collectors.toSet());
        log.info("propIdSet:{}", propIdSet);
        //{propId=partCode,}
        Map<String, String> propIdPartCodeMap = new HashMap<>();
        Map<String, String> partCodePropIdMap = new HashMap<>();
        Map<String, String> propIdPartCodeMemoMap = new HashMap<>();
        Map<String, String> propIdMakeCodeMap = new HashMap<>();
        Map<String, String> suitMap = new HashMap<>();
        Map<String, Boolean> separateStatusMap = new HashMap<>();
        Map<String, Boolean> markerUpdateStatusMap = new HashMap<>();


        //如果是套装的话，要就会有多个货号，所以不能按照遍历来，需要先货号分组然后再遍历处理
        LinkedHashMap<String, List<MarkerProp>> partCodeGroup = propList.stream().collect(Collectors.groupingBy(MarkerProp::getPartCode, LinkedHashMap::new, Collectors.toList()));
        Map<String, MarkerProp> markerPropMap = propList.stream().collect(Collectors.toMap(MarkerProp::getId, Function.identity()));
        partCodeGroup.forEach((partCodeKey, markerProps) -> {
            //T1 排第一位套装查询
            markerProps = markerProps.stream().sorted(Comparator.comparing(MarkerProp::getArticleNo)).toList();

            MarkerProp markerProp = markerProps.get(0);

            propIdPartCodeMap.put(markerProp.getId(), markerProp.getPartCode());
            propIdPartCodeMemoMap.put(markerProp.getId(), markerProp.getPartCodeMemo());
            partCodePropIdMap.put(markerProp.getPartCode(), markerProp.getId());
            propIdMakeCodeMap.put(markerProp.getId(), markerProp.getMakeCodeStatus() ? "通码" : "非通码");

            //套装标识
            if (model.getSuitFlag() && markerProps.stream().anyMatch(i1 -> StrUtil.isNotBlank(i1.getSuit()))) {
                suitMap.put(markerProp.getId(), "关联部件:" + markerProp.getSuit());
            }

            separateStatusMap.put(markerProp.getId(), markerProp.getSeparateStatus());
            markerUpdateStatusMap.put(markerProp.getId(), markerProp.getMarkerUpdateStatus());

        });

        //部位set
        Set<String> partCodeSet = partCodePropIdMap.keySet();
        // 按照布种来进行排序
        List<String> partCodeSortList = new ArrayList<>(partCodeSet);
        Collections.sort(partCodeSortList);
        List<String> propIdSortList = partCodeSortList.stream().map(partCodePropIdMap::get).toList();

        // {部位1={床次1={层数=100, 件份=4, 麦加长=2.23, 用布量=900.23}, 床次2={层数=100, 件份=4, 麦加长=2.23, 用布量=900.23}}, 部位2={}}
        Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap = bedlist.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId,
                Collectors.toMap(MarkerPropBedViewDto::getBedCode, Function.identity(), (k1, k2) -> k2)));
        // {部位1=[床次1,床次2,床次3], 部位2=[床次1,床次2,床次3]}
        Map<String, List<Integer>> bedMap = bedlist.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId,
                Collectors.mapping(MarkerPropBedViewDto::getBedCode, Collectors.toList())));
        //{部位1+床次数+XS=10, 部位1+床次数+S=20}
        Map<String, Integer> sizeMakerMap = bedNumlist.stream().collect(Collectors.toMap(i -> i.getPropId() + "," + i.getBedCode() + "," + i.getMeasures(),
                MarkerPropBedNumViewDto::getSizeMaker));
        //该款式下的所有尺码
        List<ModelSize> allMeasureByStyleId = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        //所有存在的尺码
        Set<String> allExistingMeasure = allMeasureByStyleId.stream().map(ModelSize::getDataSizeName).collect(Collectors.toSet());
        //要返回给前端的排序尺码
        List<String> resultSizeList = this.getResultSizeList(allExistingMeasure, styleId);
        //{部位1=[床次1=[XS=0, S=5, M=10, L=20 ....], 床次2=[]], 部位2=[床次1=[], 床次2=[]]}
        Map<String, List<Map<Integer, Object>>> partBedSizeMap = getPartBedSizeMap(bedMap, resultSizeList, sizeMakerMap);

        //所有批次的已排数量
        List<MarkerPropBedNumAlreadyViewDto> alreadyList = markerPropBedNumBiz.selectAlreadyMeasureAmount(styleId);
        //各个尺码的已排数量: {批次+货号+部位+尺码=1000,}
        Map<String, Integer> alreadyMeasureMap = alreadyList.stream().collect(Collectors.toMap(i -> i.getBatchId() + "," + i.getArticleNo() + ","
                + i.getPartCode() + "," + i.getMeasures(), MarkerPropBedNumAlreadyViewDto::getMeasureAmount, (k1, k2) -> k2));
        //订单的总数量
        List<OrderDetailsViewDto> detailsViewDtoList = orderDetailsBiz.selectMeasureNum(styleId);
        //{货号+尺码=3000,}
        Map<String, Long> articleNoSizeTotalMap = detailsViewDtoList.stream().collect(Collectors.toMap(i -> i.getArticleNo() + "," + i.getMeasures(),
                OrderDetailsViewDto::getNumber));
        //所有的批次
        List<MarkerPropBatch> batchList = markerPropBatchBiz.queryList(MarkerPropBatchQueryDto.builder().eqStyleId(styleId).isAsc(true).build());
        List<String> allBatchIds = batchList.stream().map(MarkerPropBatch::getId).toList();

        //头部的相关信息
        Map<String, Object> partCodeHearderMap = this.buildHeaderInfo(oldArticleNo, styleId);

        //返回信息
        List<Map<String, Object>> resultList = new ArrayList<>();
        propIdSortList.forEach(i -> {
            //table信息
            Map<String, Object> tableMap = new HashMap<>();
            tableMap.put("columns", this.buildTitle(resultSizeList, partCode, partCodeGroup, markerPropMap.get(i)));
            List<Map<String, Object>> dataSource = this.buildDataSource(i, bedInfoMap, partBedSizeMap, partCodeGroup, markerPropMap.get(i));
            tableMap.put("dataSource", dataSource);

            Map<String, Object> nodeMap = new HashMap<>();
            JSONObject header = JSONUtil.parseObj(partCodeHearderMap.get(propIdPartCodeMap.get(i)));
            if (CollUtil.isNotEmpty(propIdPartCodeMemoMap)) {
                header.set("partCodeMemo", propIdPartCodeMemoMap.get(i));
            }
            if (CollUtil.isNotEmpty(propIdMakeCodeMap)) {
                header.set("makeCodeStatus", propIdMakeCodeMap.get(i));
            }
            if (suitMap.containsKey(i)) {
                header.set("suit", suitMap.get(i));
            }
            if (separateStatusMap.containsKey(i)) {
                header.set("separateStatus", separateStatusMap.get(i));
            }
            if (markerUpdateStatusMap.containsKey(i)) {
                header.set("markerUpdateStatus", markerUpdateStatusMap.get(i));
            }
            nodeMap.put("header", header);
            nodeMap.put("table", tableMap);
            nodeMap.put("footer", this.buildFootDataSource(propIdPartCodeMap.get(i), alreadyMeasureMap, articleNoSizeTotalMap,
                    allBatchIds, resultSizeList, batchId, oldArticleNo, dataSource, header, partCodeGroup, markerPropMap.get(i)));

            nodeMap.put("id", i);
            resultList.add(nodeMap);
        });
        return resultList;
    }

    /**
     * (同安)订单信息-麦架配比
     *
     * @param productInstructCropId 裁剪指令单id
     * @param oldArticleNo          为拆分之前的货号
     */
    @Override
    public Object taNewTableMarkerView(String productInstructCropId, String oldArticleNo, String partCode, Boolean markPropListFlag) {

        InstructCrop instructCrop = getInstructCrop(productInstructCropId);
        //按照货号查询套装货号
        Model model = modelBiz.queryById(instructCrop.getModelId());



        //查看角色校验展示按钮(包含 生管 按钮特殊处理)
        boolean productionControlStatus = isProductionControlStatus();


        //查询唛架数据
        MarkerPropQueryDto propQueryDto = MarkerPropQueryDto.builder().productInstructCropId(productInstructCropId).oldArticleNo(oldArticleNo).likeSelectPartCode(partCode).build();
        //如果是生管角色，只展示非待确认唛架的数据
        if (productionControlStatus){
            propQueryDto.setNeCropDetailStatus(ProductInstructCropStatus.WAIT_MARKER.getValue());
        }
        List<MarkerProp> propList = markerPropBiz.queryList(propQueryDto);
        if (CollectionUtil.isEmpty(propList)) {
            return null;
        }
        //查询唛架床次数据
        List<MarkerPropBedViewDto> bedlist = markerPropBedBiz.selectBed(productInstructCropId, null, oldArticleNo, null,partCode);
        List<MarkerPropBedNumViewDto> bedNumlist = markerPropBedNumBiz.selectBedNum(productInstructCropId, null, oldArticleNo,null, partCode);

        //处理数据
        String styleId = model.getId();
        //如果是套装的话，要就会有多个货号，所以不能按照遍历来，需要先货号分组然后再遍历处理
        LinkedHashMap<String, List<MarkerProp>> partCodeGroup = propList.stream()
                .collect(Collectors
                        .groupingBy(MarkerProp::getPartCode, LinkedHashMap::new, Collectors.toList()));

        //处理排序过后的唛架布种信息
        List<MarkerProp> sortMarkerPropList = propList.stream().sorted(Comparator.comparing(MarkerProp::getPartCode)).toList();

        // 床次分组     {部位1={床次1={层数=100, 件份=4, 麦加长=2.23, 用布量=900.23}, 床次2={层数=100, 件份=4, 麦加长=2.23, 用布量=900.23}}, 部位2={}}
        Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap = bedlist.stream()
                .collect(Collectors
                        .groupingBy(MarkerPropBedViewDto::getPropId, Collectors.toMap(MarkerPropBedViewDto::getBedCode, Function.identity(), (k1, k2) -> k2)));
        //床次分组   {部位1=[床次1,床次2,床次3], 部位2=[床次1,床次2,床次3]}
        Map<String, List<Integer>> bedMap = bedlist.stream()
                .collect(Collectors
                        .groupingBy(MarkerPropBedViewDto::getPropId, Collectors.mapping(MarkerPropBedViewDto::getBedCode, Collectors.toList())));

        //床次明细分组  {部位1+床次数+XS=10, 部位1+床次数+S=20}
        Map<String, Integer> sizeMakerMap = bedNumlist.stream().collect(Collectors.toMap(i -> i.getPropId() + "," + i.getBedCode() + "," + i.getMeasures(),
                MarkerPropBedNumViewDto::getSizeMaker, (k1, k2) -> k2));

        //唛架总件数合计
        Map<String, Long> propIdGroupTotalQuality = bedNumlist.stream().filter(f -> f.getQuality() != null).collect(Collectors.groupingBy(MarkerPropBedNumViewDto::getPropId, Collectors.summingLong(MarkerPropBedNumViewDto::getQuality)));

        //获取排序后的尺码数据
        List<String> resultSizeList = getSortModelSiezList(styleId);

        //唛架布种   {部位1=[床次1=[XS=0, S=5, M=10, L=20 ....], 床次2=[]], 部位2=[床次1=[], 床次2=[]]}
        Map<String, List<Map<Integer, Object>>> partBedSizeMap = getPartBedSizeMap(bedMap, resultSizeList, sizeMakerMap);


        //查询当前裁剪指令单已排数据的已排数量()
        List<MarkerPropBedNumAlreadyViewDto> alreadyList = markerPropBedNumBiz.selectAlreadyMeasureAmountByInstructCropId(instructCrop.getId());
        //各个尺码的已排数量: {货号+部位+尺码=1000,}
        Map<String, Integer> alreadyMeasureMap = alreadyList.stream().collect(Collectors.toMap(i -> i.getArticleNo() + ","
                + i.getPartCode() + "," + i.getMeasures(), MarkerPropBedNumAlreadyViewDto::getMeasureAmount, (k1, k2) -> k2));

        //查询裁剪指令单订单数据
        List<InstructSettingOrder> instructSettingOrders = instructSettingOrderBiz.queryList(InstructSettingOrderQueryDto.builder().productInstructCropId(productInstructCropId).build());
        //订单的总数量
        //{货号+尺码=3000,}
        Map<String, Long> articleNoSizeTotalMap = instructSettingOrders.stream().collect(Collectors.groupingBy(g -> g.getArticleNo() + "," + g.getMeasures(), Collectors.summingLong(InstructSettingOrder::getSumNum)));

        //如果是多色合裁的货号(将订单数相加) (因为多色货号合裁 是 Huan001-1/Huan001-2 这种拼接是查询不到的，所以需要特殊处理一下)
        List<String> articleNoList = Arrays.stream(oldArticleNo.split("/")).toList();
        if (articleNoList.size()  > 1){
            Map<String, Long> longMap = instructSettingOrders.stream().filter(f -> articleNoList.contains(f.getArticleNo())).collect(Collectors.groupingBy(g -> StringUtils.defaultString(g.getMeasures()), Collectors.summingLong(InstructSettingOrder::getSumNum)));
            longMap.forEach((measures,sum) -> {
                articleNoSizeTotalMap.put(oldArticleNo + "," + measures, sum);
            });
        }


        //头部的相关信息 (布种 + 实体信息)
        Map<String, Object> partCodeHearderMap = this.buildHeaderInfo(oldArticleNo, styleId);

        //返回信息
        List<Map<String, Object>> resultList = new ArrayList<>();
        sortMarkerPropList.forEach(markerProp -> {
            //返回表数据
            Map<String, Object> nodeMap = new HashMap<>();
            //2、table信息
            Map<String, Object> tableMap = new HashMap<>();
            //表头
            List<Map<String, Object>> arrayNode = new ArrayList<>();

            handleGeneralBuildTitle(articleNoList,resultSizeList, partCode, partCodeGroup, markerProp, arrayNode);
            //可编辑
            arrayNode.add(createTitleNode("markerPropLength", "马克长/M", true));
            arrayNode.add(createTitleNode("actualWidth", "实际幅宽", true));
            arrayNode.add(createTitleNode("clothUsage", "用布量", false));
            arrayNode.add(createTitleNode("mClothUsage", "用布量(M)", false));


//            arrayNode.add(createTitleNode("clothUsage", "用布量/M", false));
            tableMap.put("columns", arrayNode);
            //获取数据源
            List<Map<String, Object>> dataSource = this.buildDataSource(markerProp.getId(), bedInfoMap, partBedSizeMap, partCodeGroup, markerProp);

            //总用布量获取 (总用布量合计)
            AtomicReference<BigDecimal> totalClothUsageReference = new AtomicReference<>(BigDecimal.ZERO);
            AtomicReference<BigDecimal> totalMClothUsageReference = new AtomicReference<>(BigDecimal.ZERO);
            if (CollUtil.isNotEmpty(dataSource)) {
                dataSource.forEach(i1 -> {
                    Object clothUsageObj = i1.get("clothUsage");
                    if (Objects.nonNull(clothUsageObj) && StrUtil.isNotBlank(clothUsageObj.toString())) {
                        totalClothUsageReference.getAndAccumulate(new BigDecimal(String.valueOf(clothUsageObj)), BigDecimal::add);
                    }
                    Object mClothUsageObj = i1.get("mClothUsage");
                    if (Objects.nonNull(mClothUsageObj) && StrUtil.isNotBlank(mClothUsageObj.toString())) {
                        totalMClothUsageReference.getAndAccumulate(new BigDecimal(String.valueOf(mClothUsageObj)), BigDecimal::add);
                    }
                });
            }
            tableMap.put("dataSource", dataSource);
            nodeMap.put("table", tableMap);

            JSONObject header = getMarkerHeader(markerProp, partCodeHearderMap, model, bedInfoMap, propIdGroupTotalQuality, totalClothUsageReference);
            //用布量(m)  ---->  单位= KG/Y  用布量(m) = 马克长*总层数
            String unit = header.getStr("unit", "");
            if (StrUtil.isNotBlank(unit) && !unit.equals("M")){
                dataSource.forEach(dataSourceItem -> {
                    BigDecimal mClothUsage = new BigDecimal(dataSourceItem.get("markerPropLength").toString()).multiply(new BigDecimal(dataSourceItem.get("storey").toString()));
                    totalMClothUsageReference.getAndAccumulate(mClothUsage, BigDecimal::add);
                    dataSourceItem.put("mClothUsage",mClothUsage );
                });
            }
            //查询计算排产逻辑
            List<Map<String, Object>> footDataSource = this.buildFootDataSource(markerProp.getPartCode(), alreadyMeasureMap, articleNoSizeTotalMap,
                    null, resultSizeList, null, oldArticleNo, dataSource, header, partCodeGroup, markerProp);
            if (CollUtil.isNotEmpty(footDataSource)) {
                //排版合计
                //用布量/M =马克长*层数(汇总即可)
                Map<String, Object> objectMap1 = footDataSource.get(0);
//                objectMap1.put("actualWidth", "总用布量/M");
                objectMap1.put("clothUsage", "");
                //多排合计
                //用布量/Y =当单位为Y时显示，=马克长*层数/0.9144(计算)
                Map<String, Object> objectMap2 = footDataSource.get(1);
                objectMap2.put("actualWidth", "总用布量" + "/" + header.getOrDefault("unit", ""));
                objectMap2.put("clothUsage", totalClothUsageReference.get());
                //用布量(M)
                objectMap2.put("mClothUsage", totalMClothUsageReference.get());
            }


            //3、排版合计计算
            //唛架id
            nodeMap.put("id", markerProp.getId());
            //头部
            nodeMap.put("header", header);
            //表格
            nodeMap.put("table", tableMap);
            //排版合计计算
            nodeMap.put("footer", footDataSource);

            resultList.add(nodeMap);
        });
        return resultList;

    }

    private JSONObject getMarkerHeader(MarkerProp markerProp, Map<String, Object> partCodeHearderMap, Model model, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap, Map<String, Long> propIdGroupTotalQuality, AtomicReference<BigDecimal> totalClothUsageReference) {
        //1、头部
        JSONObject header = JSONUtil.parseObj(partCodeHearderMap.get(markerProp.getPartCode()));
        //布种
        if (StrUtil.isNotBlank(markerProp.getPartCodeMemo())) {
            header.set("partCodeMemo", markerProp.getPartCodeMemo());

            String selectPartCode = markerProp.getPartCode() + "/" + markerProp.getPartCodeMemo();
            header.set("partCode", selectPartCode);

            //如果是合裁的，使用部位需要重新设置一下
            List<String> partCodeList = Arrays.stream(selectPartCode.split("/")).toList();
            List<ModelBomViewDto> bomViewDtoList = modelBomService.queryList(ModelBomQueryDto.builder().partCodeList(partCodeList).colourArticleNo(markerProp.getArticleNo()).modelId(model.getId()).build());
            if (CollUtil.isNotEmpty(bomViewDtoList)){
                String usePart = bomViewDtoList.stream().sorted(Comparator.comparing(ModelBomViewDto::getPartCode)).map(ModelBomViewDto::getUsedPart).distinct().collect(Collectors.joining(","));
                header.set("userPart", usePart);
            }
        }
        //套装标识
        if (model.getSuitFlag() && StrUtil.isNotBlank(markerProp.getSuit())) {
            header.set("suit", "关联部件:" + markerProp.getSuit());
        }
        //按钮状态
        header.set("instructCropBtnsStatus", getInstructCropBtnsStatus(markerProp, bedInfoMap));
        ;
        //状态
        header.set("cropDetailStatusName", ProductInstructCropStatus.getNameByValue(markerProp.getCropDetailStatus()));
        //裁剪损耗
        header.set("cropLoss", markerProp.getCropLoss() == null ? 0 : markerProp.getCropLoss());

        //如果唛架有单位，则取唛架单位
        if (StrUtil.isNotBlank(markerProp.getUnit())){
            header.set("unit", markerProp.getUnit());
        }

        // 实耗
        //单位为M时，=总用布量/总裁剪件数
        //单位为Y时，=总用布量/0.9144/总裁剪件数
        //单位为KG时，=总用布量*幅宽*克重/1000/总裁剪件数
        //查询总裁剪件数
        Long totalQUality = propIdGroupTotalQuality.getOrDefault(markerProp.getId(), 0L);
        if (totalQUality == 0) {
            header.set("actualLoss", 0);
        } else {
            BigDecimal actualLoss = totalClothUsageReference.get().divide(BigDecimal.valueOf(totalQUality), 3, RoundingMode.HALF_UP);
            header.set("actualLoss", actualLoss);
        }

        //面料差异 下单数=唛架使用的数量
        //当下单数小于0时，行背景用醒目颜色标注，=（采购用量-实耗）*下单数
        if (totalQUality <= 0) {
            header.set("fabricDiff", 0);
            header.set("fabricDiff_color", "#f50");
        } else {
            //面料差异
            BigDecimal fabricDiff = new BigDecimal(header.getOrDefault("batchAmountUsed", BigDecimal.ZERO).toString())
                    .subtract(header.getBigDecimal("actualLoss"))
                    //下单数(唛架订单数合计)
                    .multiply(new BigDecimal(totalQUality));
            header.set("fabricDiff", fabricDiff);
        }
        return header;
    }

    private static String getInstructCropBtnsStatus(MarkerProp markerProp, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap) {
        if (!bedInfoMap.containsKey(markerProp.getId())) {
            //没有床次 或者 以下发不做处理
            return "0";
        } else if (markerProp.getCropDetailStatus().equals(ProductInstructCropStatus.WAIT_MARKER.getValue())) {
            //确认唛架
            return "1";

        } else if (markerProp.getCropDetailStatus().equals(ProductInstructCropStatus.WAIT_PUSH.getValue())
                || markerProp.getCropDetailStatus().equals(ProductInstructCropStatus.PART_PUSH.getValue())) {
            //待下发
            return "2";
        }
        return "0";
    }

    private InstructCrop getInstructCrop(String productInstructCropId) {
        //主键校验
        if (StrUtil.isBlank(productInstructCropId)) {
            throw new ServiceException("裁剪指令单主键不能为空:productInstructCropId");
        }
        //查询主数据
        InstructCrop instructCrop = instructCropBiz.queryById(productInstructCropId);
        if (instructCrop == null) {
            throw new ServiceException("裁剪指令单查询不到数据");
        }
        return instructCrop;
    }

    private static Map<String, List<Map<Integer, Object>>> getPartBedSizeMap(Map<String, List<Integer>> bedMap, List<String> resultSizeList, Map<String, Integer> sizeMakerMap) {
        //唛架布种   {部位1=[床次1=[XS=0, S=5, M=10, L=20 ....], 床次2=[]], 部位2=[床次1=[], 床次2=[]]}
        Map<String, List<Map<Integer, Object>>> partBedSizeMap = new LinkedHashMap<>();
        bedMap.forEach((k, v) -> {
            List<Map<Integer, Object>> bedSizeList = new ArrayList<>();
            Map<Integer, Object> bedSizeMap = new LinkedHashMap<>();
            v.forEach(i -> {
                Map<String, Object> sizeMap = new LinkedHashMap<>();
                resultSizeList.forEach(j -> {
                    String key = k + "," + i + "," + j;
                    if (Objects.isNull(sizeMakerMap.get(key))) {
                        sizeMap.put(j, "");
                    } else {
                        Integer sizeMarker = sizeMakerMap.getOrDefault(key, 0);
                        sizeMap.put(j, sizeMarker);
                    }
                });
                //i= 床次  sizeMap = {XS=0, S=5, M=10, L=20 ....} 唛架
                bedSizeMap.put(i, sizeMap);
            });
            bedSizeList.add(bedSizeMap);
            //propId \ 床次列表数据
            partBedSizeMap.put(k, bedSizeList);
        });
        return partBedSizeMap;
    }

    private List<String> getSortModelSiezList(String styleId) {
        //该款式下的所有尺码
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            throw new ServiceException("该款式未设置尺码数据");
        }
        //所有存在的尺码
        List<String> allExistingMeasure = modelSizeList.stream().map(ModelSize::getDataSizeName).toList();
        //需要按照基础数据的尺码顺序排序
        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSizeList.get(0).getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
        //从基础数据里拿到所有尺码的排序数据
        List<String> allSize = dataSizeViewDtoList.stream().map(DataSizeViewDto::getName).toList();
        Set<String> allSizeSet = new LinkedHashSet<>(allSize);
        //要返回给前端的排序尺码
        List<String> resultSizeList = allSizeSet.stream().filter(allExistingMeasure::contains).toList();
        return resultSizeList;
    }


    /**
     * 导出货号唛架信息
     *
     * @param batchId
     * @param articleNo
     * @param response
     */
    @Override
    public void exportMarker(String productInstructCropId,String batchId, String articleNo, HttpServletResponse response) {
        List<MarkerProp> propList = markerPropBiz.queryList(MarkerPropQueryDto.builder().productInstructCropId(productInstructCropId).eqBatchId(batchId).eqArticleNo(articleNo).build());
        if (CollectionUtil.isEmpty(propList)) {
            propList = markerPropBiz.queryList(MarkerPropQueryDto.builder().productInstructCropId(productInstructCropId).eqBatchId(batchId).oldArticleNo(articleNo).build());
            if (CollUtil.isEmpty(propList)) {
                throw new ServiceException("没有唛架导出");
            }
        }
        Map<String, MarkerProp> markerPropMap = propList.stream().collect(Collectors.toMap(MarkerProp::getId, Function.identity()));

        //唛架床次
        List<MarkerPropBedViewDto> bedlist = markerPropBedBiz.selectBed(productInstructCropId, batchId, articleNo, null,null);
        Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap = bedlist.stream().collect(Collectors.groupingBy(MarkerPropBedViewDto::getPropId,
                Collectors.toMap(MarkerPropBedViewDto::getBedCode, Function.identity(), (k1, k2) -> k2)));

        //尺码配比数量
        List<MarkerPropBedNumViewDto> bedNumlist = markerPropBedNumBiz.selectBedNum(productInstructCropId, batchId, articleNo, null,null);
        Map<String, List<MarkerPropBedNumViewDto>> sizeMarkerNumber = bedNumlist.stream().collect(Collectors.groupingBy(i -> i.getPropId() + "," + i.getBedCode()));

        String styleId = propList.get(0).getStyleId();

        Model model = modelBiz.queryById(styleId);

        //该款式下的所有尺码
        List<ModelSize> allMeasureByStyleId = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        //所有存在的尺码
        Set<String> allExistingMeasure = allMeasureByStyleId.stream().map(ModelSize::getDataSizeName).collect(Collectors.toSet());
        //要返回给前端的排序尺码
        List<String> resultSizeList = this.getResultSizeList(allExistingMeasure, styleId);

        //头部的相关信息
        Map<String, Object> hearderMap = this.buildHeaderInfo(articleNo, styleId);

        //导出表头生成
        List<ExcelExportEntity> headList = new ArrayList<>();
        headList.add(new ExcelExportEntity("款号", "modelCode"));
        headList.add(new ExcelExportEntity("货号", "articleNo"));
        headList.add(new ExcelExportEntity("布种", "partCode"));
        headList.add(new ExcelExportEntity("物料", "materialName"));
        headList.add(new ExcelExportEntity("使用部位", "userPart"));
        headList.add(new ExcelExportEntity("层数", "storey"));
        headList.add(new ExcelExportEntity("床次", "bedCode"));
        for (String sizeName : resultSizeList) {
            headList.add(new ExcelExportEntity(sizeName, sizeName));
        }
        headList.add(new ExcelExportEntity("唛架合计/件份", "markerSum"));
        if (StrUtil.isNotBlank(productInstructCropId)){
            headList.add(new ExcelExportEntity("唛架长/M", "markerPropLength"));
        }else {
            headList.add(new ExcelExportEntity("唛架长/M", "markerLength"));
        }
        headList.add(new ExcelExportEntity("用布量/M", "clothUsage"));

        //处理集合数据
        List<Map<String, Object>> datas = new ArrayList<>();
        //导出唛架处理数据
        exportMarkerHandleData(articleNo, propList, markerPropMap, bedInfoMap, sizeMarkerNumber, model, hearderMap, datas);


        try {
            ExportParams exportParams = new ExportParams("唛架导出", "唛架导出");
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName = articleNo + "_唛架导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }
    }

    /**
     * 订单信息-货号套装布种
     *
     * @param batchId
     * @param articleNo
     * @return
     */
    @Override
    public JSONArray tableSuitPartCode(String batchId, String articleNo) {

        if (StrUtil.isBlank(batchId)) {
            throw new ServiceException("批次主键不可为空:batchId");
        }
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        if (markerPropBatch == null) {
            throw new ServiceException("批次主键查询不到数据");
        }
        //按照货号查询套装货号
        String styleId = markerPropBatch.getStyleId();

        return getTableSuitPartCodeJson(articleNo, styleId,true);
    }


    /**
     * 裁剪指令单信息-货号套装布种
     *
     * @param productInstructCropId
     * @param articleNo
     * @return
     */
    @Override
    public JSONArray tableSuitPartCodeByCropId(String productInstructCropId, String articleNo) {

        InstructCrop instructCrop = getInstructCrop(productInstructCropId);
        //查找组装套装数据
        return getTableSuitPartCodeJson(articleNo, instructCrop.getModelId(),false);
    }

    /**
     * 保存货号套装
     *
     * @param suitVo
     * @return
     */
    @Override
    public Boolean saveSuitPartCode(MarkerPropBedBunSaveSuitVo suitVo) {

        if (StrUtil.isNotBlank(suitVo.getProductInstructCropId())) {
            return saveSuitPartCodeByCropId(suitVo);
        }
        String batchId = suitVo.getBatchId();
        String articleNo = suitVo.getArticleNo();

        if (StrUtil.isBlank(batchId)) {
            throw new ServiceException("唛架批次不能为空:batchId");
        }
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        if (ObjectUtil.isEmpty(markerPropBatch)) {
            throw new ServiceException("没有找到对应的批次信息");
        }
        String styleId = markerPropBatch.getStyleId();
        //修改颜色主身布种
        return updateColourIndexPartCode(suitVo, styleId, articleNo);
    }


    /**
     * 裁剪指令单保存套装单个
     *
     * @param suitVo
     * @return
     */
    @Override
    public Boolean saveSuitPartCodeByCropId(MarkerPropBedBunSaveSuitVo suitVo) {
        String productInstructCropId = suitVo.getProductInstructCropId();
        String articleNo = suitVo.getArticleNo();
        InstructCrop instructCrop = getInstructCrop(productInstructCropId);
        //修改颜色主身布种
        return updateColourIndexPartCode(suitVo, instructCrop.getModelId(), articleNo);
    }


    /**
     * 批量拆分床次,层数
     *
     * @param putVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchsplitBed(MarkerPropBedSplitPutVo putVo) {
        if (CollUtil.isEmpty(putVo.getBedIdList()) || putVo.getSplitStorey() == null) {
            throw new ServiceException("床次主键列表不可为空:bedIdList,层数不能为空:splitStorey");
        }

        AtomicReference<Boolean> returnFlag = new AtomicReference<>(true);
        putVo.getBedIdList().forEach(bedId -> {
            MarkerPropBedSplitPutVo bedSplitPutVo = MarkerPropBedSplitPutVo.builder().bedId(bedId).splitStorey(putVo.getSplitStorey()).build();
            returnFlag.set(splitBed(bedSplitPutVo));
        });
        return returnFlag.get();
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public MarkerPropViewDto mergeMarkerPropFormBed(MarkerPropBedModifyDto modifyDto) {

        if (CollUtil.isEmpty(modifyDto.getIdList())){
            return null;
        }
        //查询唛架床次
        List<MarkerPropBed> markerPropBeds = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().idList(modifyDto.getIdList()).build());
        if (CollUtil.isEmpty(markerPropBeds)) {
            throw new ServiceException("没有找到对应的数据");
        }

        //校验合裁床次
        MergeMarkerPropFormCheckBed result = getMergeMarkerPropFormCheckBed(modifyDto, markerPropBeds);
        //裁剪任务合裁组合处理
        HashMap<String, List<String>> bedNumHandleMap = new HashMap<>();
        //处理需要合并唛架的床次明细
        handleCheckNeedMergeMarker(result.propIdGroup(), result.bedIdGroup(), bedNumHandleMap);

        //查询是否有合裁货号
        List<String> articleNoList = result.markerPropBeds().stream().map(MarkerPropBed::getArticleNo).sorted().distinct().toList();
        String articleNoJoin = String.join("/", articleNoList);
        if (articleNoList.size() > 1){
            //校验新增唛架合并货号
            handleCheckAddArticleNoMerge(result.markerPropBeds(), articleNoJoin);
        }


        //新增唛架布种
        MarkerProp copyProperties;
        MarkerProp markerProp = markerPropBiz.queryById(result.markerPropBeds().get(0).getPropId());
        if (markerProp.getArticleNo().equals(articleNoJoin)){
            copyProperties = markerProp;
        } else {
            copyProperties = BeanUtil.copyProperties(markerProp, MarkerProp.class);
            copyProperties.setId(IdUtil.getSnowflakeNextIdStr());
            copyProperties.setArticleNo(articleNoJoin);
            copyProperties.setOldArticleNo(articleNoJoin);
            markerPropBiz.save(copyProperties);
        }


        //床次合并(裁剪任务需要合并的唛架)
        List<MarkerPropBed> propBedArrayList = new ArrayList<>();
        List<MarkerPropBedNum> propBedNumArrayList = new ArrayList<>();
        //查询床次递增数据
//        long bedCode = markerPropBedBiz.totalCount(MarkerPropBedQueryDto.builder().productInstructCropId(copyProperties.getProductInstructCropId()).build()) + 1;
//        MarkerProp markerProp = markerPropBiz.queryById(copyProperties.getPropId());


        //根据唛架获取所有床次
        List<Integer> allBedCodeList = getAllBedCode(copyProperties);
        int bedCode = allBedCodeList.size() + 1;

//        long bedCode = markerPropBedBiz.totalCount(MarkerPropBedQueryDto.builder().styleId(markerProp.getStyleId())
//                .suit(markerProp.getSuit())
//                .partCode(markerProp.getPartCode())
//                .selectPartCode(markerProp.getSelectPartCode())
//                .build()) + 1;

        AtomicInteger bedCodeRule = new AtomicInteger(bedCode);
        //处理裁剪任务过来需要合并的床次
        handleFormBedAdd(bedCodeRule,copyProperties, result.markerPropBeds(), bedNumHandleMap, result.bedIdGroup(), propBedArrayList, propBedNumArrayList,false,allBedCodeList);
        //处理裁剪任务过来不需要合并的床次
        handleOtherFormBedAdd(result, markerPropBeds, bedCodeRule, copyProperties, propBedArrayList, propBedNumArrayList,allBedCodeList);
        //下发的床次
        List<String> pushBedIdList = new ArrayList<>(propBedArrayList.stream().map(MarkerPropBed::getId).toList());
        //床次合并新增
        markerPropBedBiz.saveBatch(propBedArrayList);
        markerPropBedNumBiz.saveBatch(propBedNumArrayList);
        //下发唛架
        markerPropService.pushTaskMarkerPartCode(MarkerPropModifyDto.builder().id(copyProperties.getId()).bedIdList(pushBedIdList).build());
        //更新并删除旧床次
        pushBedIdList.addAll(modifyDto.getIdList());
        updateAndRemoveOtherBed(pushBedIdList, markerPropBeds, copyProperties, bedCodeRule,allBedCodeList);

        return BeanUtil.copyProperties(copyProperties, MarkerPropViewDto.class);
    }

    /**
     * (同安)按照条件导出唛架
     * @param vo
     * @param response
     */
    @Override
    public void taExportMarker(MarkerPropBedNumTableQueryVo vo, HttpServletResponse response) {

        if (StrUtil.isBlank(vo.getProductInstructCropId())){
            throw new ServiceException("裁剪指令单主表id不能为空");
        }
        InstructCrop instructCrop = instructCropBiz.queryById(vo.getProductInstructCropId());
        if (instructCrop == null){
            throw new ServiceException("裁剪指令单主表id不存在");
        }
        this.exportMarker(vo.getProductInstructCropId(), null, vo.getArticleNo(), response);

    }

    /**
     * 删除和扣减多余的层数
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean deleteAndDeductBedStorey(MarkerPropBedModifyDto modifyDto) {


        Boolean aTrue = Boolean.TRUE;
        if (CollUtil.isNotEmpty(modifyDto.getIdList())){

            QueryWrapper<MarkerPropBed> bedQueryWrapper = new QueryWrapper<>();
            bedQueryWrapper.in("id",modifyDto.getIdList());

            QueryWrapper<MarkerPropBedNum> bedNumQueryWrapper = new QueryWrapper<>();
            bedNumQueryWrapper.in("prop_bed_id",modifyDto.getIdList());

            markerPropBedBiz.remove(bedQueryWrapper);
            markerPropBedNumBiz.remove(bedNumQueryWrapper);
        }

        //更新唛架层数
        if (CollUtil.isNotEmpty(modifyDto.getBedMarkerModifyDtoList())){
            List<MarkerPropBed> markerPropBeds = BeanUtil.copyToList(modifyDto.getBedMarkerModifyDtoList(), MarkerPropBed.class);
            markerPropBedBiz.updateBatchById(markerPropBeds);
        }
        //更新唛架床次
        if (CollUtil.isNotEmpty(modifyDto.getBedNumMarkerModifyDtoList())){
            List<MarkerPropBedNum> markerPropBedNums = BeanUtil.copyToList(modifyDto.getBedNumMarkerModifyDtoList(), MarkerPropBedNum.class);
            markerPropBedNumBiz.updateBatchById(markerPropBedNums);
        }

        return aTrue;
    }

    /**
     * 获取关联来源床次
     * @param queryVo
     * @return
     */
    @Override
    public com.alibaba.fastjson.JSONObject queryCorrelationSourceBed(MarkerPropBedQueryVo queryVo) {
        if (StrUtil.isBlank(queryVo.getBedId())){
            throw new ServiceException("床次id不能为空");
        }
        MarkerPropBed markerPropBed = markerPropBedBiz.queryById(queryVo.getBedId());
        //查询id
        String selectId = markerPropBed.getId();
        if (StrUtil.isNotBlank(markerPropBed.getSpiltSourceBedId())) {
            selectId = markerPropBed.getSpiltSourceBedId();
        }

        //表头
        List<Map<String, Object>> arrayNode = new ArrayList<>();
        arrayNode.add(createTitleNode("bedCode", "床次", false));
        arrayNode.add(createTitleNode("cropPushStatusName", "状态", false));
        arrayNode.add(createTitleNode("storey", "层数", false));
        arrayNode.add(createTitleNode("markerPropBedNum", "唛架", false));
        arrayNode.add(createTitleNode("marker", "件份", false));
        arrayNode.add(createTitleNode("markerPropLength", "马克长/M", true));
        arrayNode.add(createTitleNode("actualWidth", "实际幅宽", true));
        arrayNode.add(createTitleNode("clothUsage", "用布量", false));

        //查询源床次、和拆分床次
        List<MarkerPropBed> markerPropBeds = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().propId(markerPropBed.getPropId()).build());
        String finalSelectId = selectId;
        List<MarkerPropBed> markerPropBedList = markerPropBeds.stream().filter(f -> finalSelectId.equals(f.getId()) || finalSelectId.equals(f.getSpiltSourceBedId())).toList();
        //排序床次
        List<MarkerPropBed> sortMarkerPropBedList = markerPropBedList.stream().sorted(Comparator.comparingInt(MarkerPropBed::getBedCode)).toList();
        //查询床次明细
        List<MarkerPropBedNum> markerPropBedNums = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propId(markerPropBed.getPropId()).build());
        Map<String, List<MarkerPropBedNum>> bedIdGroupMap = markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));

        //数据源
        List<Map<String, Object>> dataSource = new ArrayList<>(sortMarkerPropBedList.size());
        sortMarkerPropBedList.forEach(bed -> {

            HashMap<String, Object> hashMap = new HashMap<>();
            dataSource.add(hashMap);

            hashMap.put("bedCode", bed.getBedCode());
            hashMap.put("cropPushStatusName", bed.getCropPushStatus() ? "已下发" : "未下发");
            hashMap.put("storey", bed.getStorey());

            List<MarkerPropBedNum> propBedNumList = bedIdGroupMap.get(bed.getId());
            String markerPropBedNum = propBedNumList.stream().map(bedNum -> bedNum.getMeasures() + "-" + bedNum.getSizeMaker()).collect(Collectors.joining(","));

            hashMap.put("markerPropBedNum", markerPropBedNum);


            hashMap.put("marker", bed.getMarker());
            hashMap.put("markerPropLength", bed.getMarkerPropLength());
            hashMap.put("actualWidth", bed.getActualWidth());
            hashMap.put("clothUsage", bed.getClothUsage());
        });


        if (sortMarkerPropBedList.size() > 1){
            HashMap<String, Object> hashMap = new HashMap<>();
            dataSource.add(hashMap);
            hashMap.put("bedCode", "合计");
            hashMap.put("storey", sortMarkerPropBedList.stream().mapToInt(MarkerPropBed::getStorey).sum());
            hashMap.put("clothUsage", sortMarkerPropBedList.stream().map(MarkerPropBed::getClothUsage).reduce(BigDecimal.ZERO, BigDecimal::add));
        }

        //返回处理
        com.alibaba.fastjson.JSONObject jsonObject = new com.alibaba.fastjson.JSONObject();
        jsonObject.put("arrayNode", arrayNode);
        jsonObject.put("dataSource", dataSource);
        return jsonObject;
    }

    /**
     * 唛架导出获取所以货号
     * @param vo
     * @return
     */
    private List<String> taExportMarkerGetArticleNoList(MarkerPropBedNumTableQueryVo vo) {
        MarkerPropQueryDto propQueryDto = MarkerPropQueryDto.builder().productInstructCropId(vo.getProductInstructCropId()).articleNo(vo.getArticleNo()).build();
        List<MarkerProp> propList = markerPropBiz.queryList(propQueryDto);
        if (CollectionUtil.isEmpty(propList)) {
            throw new ServiceException("没有唛架导出");
        }
        List<String> articleNoList = propList.stream().map(MarkerProp::getArticleNo).distinct().toList();
        return articleNoList;
    }

    private void updateAndRemoveOtherBed(List<String> filterBedIdList, List<MarkerPropBed> markerPropBeds, MarkerProp copyProperties, AtomicInteger bedCodeRule,List<Integer> allBedCodeList) {
        //查询全部唛架
        List<String> propIdList = markerPropBeds.stream().map(MarkerPropBed::getPropId).distinct().toList();
        //查询剩余的唛架床次(将他们的床次更新床次排序)
        List<MarkerPropBed> allMarkerPropBeds = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(propIdList).build());
        List<MarkerPropBed> otherMarkerPropBedList = allMarkerPropBeds.stream().filter(f -> !filterBedIdList.contains(f.getId())).toList();
        //床次明细
        List<MarkerPropBedNum> allBedMarkerPropBeds = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(propIdList).build());
        if (CollUtil.isNotEmpty(otherMarkerPropBedList)){
            Map<String, List<MarkerPropBedNum>> otherBedNumGroup = allBedMarkerPropBeds.stream()
                    .collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
            List<MarkerPropBed> updateBedList = new ArrayList<>();
            List<MarkerPropBedNum> updateBedNumList = new ArrayList<>();
            otherMarkerPropBedList.forEach(markerPropBed -> {

                //处理合并唛架获取最大床次
                handleMergeMarkerGetBedCode(bedCodeRule, copyProperties, allBedCodeList);

                //更新床次
                MarkerPropBed updatePropBed = MarkerPropBed.builder()
                        .id(markerPropBed.getId())
                        .propId(copyProperties.getId())
                        .bedCode(bedCodeRule.getAndIncrement())
                        .build();
                updateBedList.add(updatePropBed);

                //床次明细
                List<MarkerPropBedNum> markerPropBedNums = otherBedNumGroup.get(markerPropBed.getId());
                markerPropBedNums.forEach(markerPropBedNum -> {
                    updateBedNumList.add(MarkerPropBedNum.builder()
                            .id(markerPropBedNum.getId())
                            .propId(updatePropBed.getPropId())
                            .bedCode(markerPropBed.getBedCode())
                            .build());
                });
            });
            markerPropBedBiz.updateBatchById(updateBedList);
            markerPropBedNumBiz.updateBatchById(updateBedNumList);
        }

        propIdList  = propIdList.stream().filter(f -> !f.equals(copyProperties.getId())).toList();
        if (CollUtil.isNotEmpty(propIdList)){
            //删除原有唛架数据
            QueryWrapper<MarkerProp> propQueryWrapper = new QueryWrapper<>();
            propQueryWrapper.in("id",propIdList);
            markerPropBiz.remove(propQueryWrapper);
        }

        List<String> bedIdList = markerPropBeds.stream().map(MarkerPropBed::getId).toList();
        QueryWrapper<MarkerPropBed> propBedQueryWrapper = new QueryWrapper<>();
        propBedQueryWrapper.in("id",bedIdList);
        QueryWrapper<MarkerPropBedNum> propBedNumQueryWrapper = new QueryWrapper<>();
        propBedNumQueryWrapper.in("prop_bed_id",bedIdList);

        markerPropBedBiz.remove(propBedQueryWrapper);
        markerPropBedNumBiz.remove(propBedNumQueryWrapper);

    }

    /**
     * 处理裁剪任务过来不需要合并的床次
     * @param result
     * @param markerPropBeds
     * @param bedCodeRule
     * @param copyProperties
     * @param propBedArrayList
     * @param propBedNumArrayList
     */
    private  void handleOtherFormBedAdd(MergeMarkerPropFormCheckBed result, List<MarkerPropBed> markerPropBeds, AtomicInteger bedCodeRule, MarkerProp copyProperties, List<MarkerPropBed> propBedArrayList, List<MarkerPropBedNum> propBedNumArrayList,List<Integer> allBedCodeList) {
        //剩余需要合裁的数据进行新增（不合并的剩余床次）
        List<String> filterMergeBedIdList = result.markerPropBeds().stream().map(MarkerPropBed::getId).toList();
        List<MarkerPropBed> markerPropBedList = markerPropBeds.stream().filter(f -> !filterMergeBedIdList.contains(f.getId())).toList();
        if (CollUtil.isNotEmpty(markerPropBedList)){
            for (MarkerPropBed markerPropBed : markerPropBedList) {
                MarkerPropBed copiedProperties = BeanUtil.copyProperties(markerPropBed, MarkerPropBed.class);
                copiedProperties.setId(IdUtil.getSnowflakeNextIdStr());


                //处理合并唛架获取最大床次
                handleMergeMarkerGetBedCode(bedCodeRule, copyProperties, allBedCodeList);

                copiedProperties.setBedCode(bedCodeRule.getAndIncrement());
                copiedProperties.setPropId(copyProperties.getId());
                copiedProperties.setCropPushStatus(false);

                List<MarkerPropBedNum> markerPropBedNums = result.bedIdGroup().get(markerPropBed.getId());
                List<MarkerPropBedNum> copyToList = BeanUtil.copyToList(markerPropBedNums, MarkerPropBedNum.class);
                copyToList.forEach(markerPropBedNum -> {
                    markerPropBedNum.setId(IdUtil.getSnowflakeNextIdStr());
                    markerPropBedNum.setArticleNo(markerPropBed.getArticleNo());
                    markerPropBedNum.setOldArticleNo(markerPropBed.getArticleNo());
                    markerPropBedNum.setPropId(copyProperties.getId());
                    markerPropBedNum.setPropBedId(copiedProperties.getId());
                    markerPropBedNum.setBedCode(copiedProperties.getBedCode());
                });
                propBedArrayList.add(copiedProperties);
                propBedNumArrayList.addAll(copyToList);
            }
        }
    }

    private  MergeMarkerPropFormCheckBed getMergeMarkerPropFormCheckBed(MarkerPropBedModifyDto modifyDto, List<MarkerPropBed> markerPropBeds) {
        //查询所有床次明细
        List<MarkerPropBedNum> propBedNums = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propBedIdList(modifyDto.getIdList()).build());
        Map<String, List<MarkerPropBedNum>> bedIdGroup = propBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));
        //床次明细处理合并数据
        HashMap<String, List<String>> checkBedNumHandleMap = getCheckBedNumHandleMap(bedIdGroup);

        if (checkBedNumHandleMap.size() == markerPropBeds.size()){
            throw new ServiceException("唛架不一致,没有需要处理的数据");
        }

        //将不需要合并的唛架过滤出来
        List<String> filterBedIdList = new ArrayList<>();
        checkBedNumHandleMap.forEach((bedNumJoin, bedIdList) ->{
            if (bedIdList.size() > 1){
                filterBedIdList.addAll(bedIdList);
            }
        });
        markerPropBeds = markerPropBeds.stream().filter(f -> filterBedIdList.contains(f.getId())).toList();


        //合裁床次分组处理
        Map<String, List<MarkerPropBed>> propIdGroup = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        //拿出任意一个需要合并唛架的长度
        int markerSize = propIdGroup.get(markerPropBeds.get(0).getPropId()).size();
        boolean anyMatch = propIdGroup.entrySet().stream().allMatch(entry -> entry.getValue().size() == markerSize);
        if (!anyMatch){
            throw new ServiceException("所有需要合裁的床次唛架存在不一致");
        }
        MergeMarkerPropFormCheckBed result = new MergeMarkerPropFormCheckBed(markerPropBeds, bedIdGroup, checkBedNumHandleMap, propIdGroup);
        return result;
    }

    private static HashMap<String, List<String>> getCheckBedNumHandleMap(Map<String, List<MarkerPropBedNum>> bedIdGroup) {
        HashMap<String, List<String>> checkBedNumHandleMap = new HashMap<>();
        bedIdGroup.forEach((bedId, bedNums) -> {
            String mergeJoin = bedNums.stream().sorted(Comparator.comparing(MarkerPropBedNum::getMeasures)).map(m -> m.getMeasures() + m.getSizeMaker()).collect(Collectors.joining(","));
            //处理合裁的合并数据
            if (checkBedNumHandleMap.containsKey(mergeJoin)){
                List<String> bedIdList = checkBedNumHandleMap.get(mergeJoin);
                bedIdList.add(bedId);
                checkBedNumHandleMap.put(mergeJoin,bedIdList);
            }else {
                checkBedNumHandleMap.put(mergeJoin,new ArrayList<>(Collections.singletonList(bedId)));
            }
        });
        return checkBedNumHandleMap;
    }

    private record MergeMarkerPropFormCheckBed(List<MarkerPropBed> markerPropBeds, Map<String, List<MarkerPropBedNum>> bedIdGroup, HashMap<String, List<String>> checkBedNumHandleMap, Map<String, List<MarkerPropBed>> propIdGroup) {
    }


    /**
     * 处理需要合并唛架的床次明细
     * @param propIdGroup
     * @param bedIdGroup
     * @param bedNumHandleMap
     */
    private static void handleCheckNeedMergeMarker(Map<String, List<MarkerPropBed>> propIdGroup, Map<String, List<MarkerPropBedNum>> bedIdGroup, HashMap<String, List<String>> bedNumHandleMap) {

        if (propIdGroup.size() > 1){
            propIdGroup.forEach((propId, bedList) -> {
                //床次明细处理合并数据
                HashMap<String, List<String>> propBedNumHandleMap = new HashMap<>();
                bedList.forEach(bed -> {
                    List<MarkerPropBedNum> bedNums = bedIdGroup.get(bed.getId());
                    String mergeJoin = bedNums.stream().sorted(Comparator.comparing(MarkerPropBedNum::getMeasures)).map(m -> m.getMeasures() + m.getSizeMaker()).collect(Collectors.joining(","));
                    //处理合裁的合并数据
                    if (propBedNumHandleMap.containsKey(mergeJoin)){
                        List<String> bedIdList = propBedNumHandleMap.get(mergeJoin);
                        bedIdList.add(bed.getId());
                        propBedNumHandleMap.put(mergeJoin,bedIdList);
                    }else {
                        propBedNumHandleMap.put(mergeJoin,new ArrayList<>(Collections.singletonList(bed.getId())));
                    }
                });
                //处理不同唛架布种的床次需要合裁的数据（因为会存在相同的床次，在不明确要怎么合的情况下，只能一对一）
                List<Map.Entry<String, List<String>>> list = propBedNumHandleMap.entrySet().stream().sorted((o1, o2) -> o1.getKey().compareTo(o2.getKey())).toList();
                list.forEach(entry ->{
                    String bedNumJoin = entry.getKey();
                    List<String> bedIdList = entry.getValue();

                    for (int i = 0; i < bedIdList.size(); i++) {
                        String bedNumJoinNew =  bedNumJoin + i;
                        //处理合裁的合并数据
                        if (bedNumHandleMap.containsKey(bedNumJoinNew)){
                            List<String> bedIdNewList = bedNumHandleMap.get(bedNumJoinNew);
                            bedIdNewList.add(bedIdList.get(i));
                            bedNumHandleMap.put(bedNumJoinNew,bedIdNewList);
                        }else {
                            bedNumHandleMap.put(bedNumJoinNew,new ArrayList<>(Collections.singletonList(bedIdList.get(i))));
                        }
                    }
                });

            });
        }else {
            //单个唛架合并
            propIdGroup.forEach((propId, bedList) -> {
                bedList.forEach(bed -> {
                    List<MarkerPropBedNum> bedNums = bedIdGroup.get(bed.getId());
                    String mergeJoin = bedNums.stream().sorted(Comparator.comparing(MarkerPropBedNum::getMeasures)).map(m -> m.getMeasures() + m.getSizeMaker()).collect(Collectors.joining(","));
                    //处理合裁的合并数据
                    if (bedNumHandleMap.containsKey(mergeJoin)){
                        List<String> bedIdList = bedNumHandleMap.get(mergeJoin);
                        bedIdList.add(bed.getId());
                        bedNumHandleMap.put(mergeJoin,bedIdList);
                    }else {
                        bedNumHandleMap.put(mergeJoin,new ArrayList<>(Collections.singletonList(bed.getId())));
                    }
                });
            });
        }


    }

    /**
     * 校验新增唛架合并货号
     * @param markerPropBeds
     * @param articleNoJoin
     */
    private void handleCheckAddArticleNoMerge(List<MarkerPropBed> markerPropBeds, String articleNoJoin) {
        MarkerPropArticleNoMerge propArticleNoMerge = markerPropArticleNoMergeBiz.queryByModel(MarkerPropArticleNoMergeQueryDto.builder()
                .productInstructCropId(markerPropBeds.get(0).getProductInstructCropId())
                .articleNo(articleNoJoin)
                .build());
        if (Objects.isNull(propArticleNoMerge)){
            List<String> articleNoList = markerPropBeds.stream().map(MarkerPropBed::getArticleNo).distinct().toList();
            ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder().oldArticleNoList(articleNoList).modelId(markerPropBeds.get(0).getStyleId()).build();
            colourGroupQueryDto.setSortColumn("+colourArticleNo");
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(colourGroupQueryDto);
            MarkerPropArticleNoMergeAddDto mergeAddDto = MarkerPropArticleNoMergeAddDto.builder().build();
            mergeAddDto.setArticleNo(articleNoJoin);
            mergeAddDto.setColor(modelColourGroups.stream().map(ModelColourGroup::getColourDetails).collect(Collectors.joining("/")));
            mergeAddDto.setColorGroupId(modelColourGroups.stream().map(ModelColourGroup::getId).collect(Collectors.joining("/")));
            mergeAddDto.setProductInstructCropId(markerPropBeds.get(0).getProductInstructCropId());
            mergeAddDto.setStyleId(markerPropBeds.get(0).getStyleId());
            markerPropArticleNoMergeBiz.add(mergeAddDto);
        }
    }

    /**
     * 处理裁剪任务过来需要合并的床次
     * @param copyProperties
     * @param markerPropBeds
     * @param bedNumHandleMap
     * @param bedIdGroup
     * @param propBedArrayList
     * @param propBedNumArrayList
     */
    private void handleFormBedAdd(AtomicInteger bedCodeRule,MarkerProp copyProperties, List<MarkerPropBed> markerPropBeds, HashMap<String, List<String>> bedNumHandleMap, Map<String, List<MarkerPropBedNum>> bedIdGroup, List<MarkerPropBed> propBedArrayList, List<MarkerPropBedNum> propBedNumArrayList,Boolean cropPushStatus,List<Integer> allBedCodeList) {

        //合裁床次排序用到
        HashMap<String, MarkerPropBed> bedHashMap = new HashMap<>();

        Map<String, MarkerPropBed> markerPropBedMap = markerPropBeds.stream().collect(Collectors.toMap(MarkerPropBed::getId, Function.identity()));
        bedNumHandleMap.forEach((bedNumJoin, bedIdList) ->{
            //床次合并
            MarkerPropBed markerPropBed = markerPropBedMap.get(bedIdList.get(0));
            MarkerPropBed copiedProperties = BeanUtil.copyProperties(markerPropBed, MarkerPropBed.class);
            copiedProperties.setId(IdUtil.getSnowflakeNextIdStr());

            //处理合并唛架获取最大床次
            handleMergeMarkerGetBedCode(bedCodeRule, copyProperties, allBedCodeList);

            copiedProperties.setBedCode(bedCodeRule.getAndIncrement());
            copiedProperties.setStorey(0);
            copiedProperties.setPropId(copyProperties.getId());
            copiedProperties.setCropPushStatus(cropPushStatus);
            //货号需要单独特殊处理，如果有可能部分床次只有一个货号
            List<String> articleNoList = new ArrayList<>();
            bedIdList.forEach(bedId -> {
                MarkerPropBed propBed = markerPropBedMap.get(bedId);
                copiedProperties.setStorey(propBed.getStorey() + copiedProperties.getStorey());
                //获取最新的用量数据
                copiedProperties.setClothUsage(propBed.getClothUsage().add(copiedProperties.getClothUsage()));

                articleNoList.add(propBed.getArticleNo());
            });
            copiedProperties.setArticleNo(articleNoList.stream().sorted().distinct().collect(Collectors.joining("/")));

            //合裁床次排序用到
            bedIdList.forEach(bedId -> {
                bedHashMap.put(bedId,copiedProperties);
            });

            //唛架新增
            List<MarkerPropBedNum> markerPropBedNums = bedIdGroup.get(markerPropBed.getId());
            List<MarkerPropBedNum> copyToList = BeanUtil.copyToList(markerPropBedNums, MarkerPropBedNum.class);
            copyToList.forEach(markerPropBedNum -> {
                markerPropBedNum.setId(IdUtil.getSnowflakeNextIdStr());
                markerPropBedNum.setArticleNo(markerPropBed.getArticleNo());
                markerPropBedNum.setOldArticleNo(markerPropBed.getArticleNo());
                markerPropBedNum.setPropId(copyProperties.getId());
                markerPropBedNum.setPropBedId(copiedProperties.getId());
                markerPropBedNum.setBedCode(copiedProperties.getBedCode());
                markerPropBedNum.setQuality((long)markerPropBedNum.getSizeMaker() * copiedProperties.getStorey());
            });
//            propBedArrayList.add(copiedProperties);
            propBedNumArrayList.addAll(copyToList);
        });


        //合裁床次排序
        Map<String, List<MarkerPropBed>> bedAndPropIdGroup = markerPropBeds.stream().collect(Collectors.groupingBy(MarkerPropBed::getPropId));
        List<MarkerPropBed> markerPropBedList = bedAndPropIdGroup.get(markerPropBeds.get(0).getPropId());
        List<MarkerPropBed> propBedList = markerPropBedList.stream().sorted(Comparator.comparing(MarkerPropBed::getBedCode)).toList();
        for (MarkerPropBed markerPropBed : propBedList) {
            MarkerPropBed propBed = bedHashMap.get(markerPropBed.getId());
            propBedArrayList.add(propBed);
        }

    }

    /**
     * 处理合并唛架获取最大床次
     * @param bedCodeRule
     * @param copyProperties
     * @param allBedCodeList
     */
    private void handleMergeMarkerGetBedCode(AtomicInteger bedCodeRule, MarkerProp copyProperties, List<Integer> allBedCodeList) {
        while (allBedCodeList.contains(bedCodeRule.get())){
            //如果床次重复,则自增床次
            bedCodeRule.getAndIncrement();
            //废弃数据,防止床次手动填写导致床次计算规则出现问题
            markerPropBedBiz.add(MarkerPropBedAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .productInstructCropId(copyProperties.getProductInstructCropId())
                    .delFlag(Boolean.TRUE)
                    .bedCode(0)
                    .propId(copyProperties.getId())
                    .styleId(copyProperties.getStyleId())
                    .partCode(copyProperties.getPartCode())
                    .selectPartCode(copyProperties.getSelectPartCode())
                    .build());
        }
    }

    /**
     * 唛架床次拆分
     *
     * @param putVo
     * @return
     */
    @Override
    public Boolean splitBed(MarkerPropBedSplitPutVo putVo) {

        //床次主键校验
        if (StrUtil.isBlank(putVo.getBedId())) {
            throw new ServiceException("床次主键必填");
        }
        if (putVo.getSplitStorey() == null) {
            throw new ServiceException("层数必填");
        }
        //查询床次
        MarkerPropBed markerPropBed = markerPropBedBiz.queryById(putVo.getBedId());
        if (markerPropBed == null) {
            throw new ServiceException("床次查寻不到数据");
        }
        //查询床次明细
        List<MarkerPropBedNum> markerPropBedNums = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propBedId(markerPropBed.getId()).build());


        //校验拆分层数是否超出已有层数
        if (markerPropBed.getStorey() <= putVo.getSplitStorey()) {
            throw new ServiceException("不能大于或等于当前床次的层数");
        }

        //查询裁剪任务床次是否存在
        InstructFormBedViewDto formBedViewDto = null;
        InstructFormBedQueryDto formBedQueryDto = InstructFormBedQueryDto.builder()
                .productInstructCropId(markerPropBed.getProductInstructCropId())
                .productMarkerPropBedId(markerPropBed.getId())
                .build();
        List<InstructFormBedViewDto> formBedViewDtos = instructFormBedClient.queryList(formBedQueryDto);
        if (CollUtil.isNotEmpty(formBedViewDtos) && !formBedViewDtos.get(0).getSpreaderStatus().equals(SpreaderStatus.WAITSPREADER.getValue().byteValue())) {
            throw new ServiceException("该床次已拉布过,不可拆分");
        }


        MarkerProp markerProp = markerPropBiz.queryById(markerPropBed.getPropId());

        //查询单位\查询克重
        List<ModelBomViewDto> modelBomPartCodeList = modelBomService.queryBomPartCodeList(ModelBomQueryDto.builder().articleNo(markerPropBed.getArticleNo()).modelId(markerProp.getStyleId()).build());
        Map<String, ModelBomViewDto> bomMap = modelBomPartCodeList.stream().collect(Collectors.toMap(ModelBomViewDto::getPartCode, Function.identity(), (k1, k2) -> k2));


        ModelBomViewDto modelBomViewDto = bomMap.get(markerProp.getPartCode());
        //单位
        String unit = modelBomViewDto.getUnit();
        if (StrUtil.isNotBlank(markerProp.getUnit())){
            unit = markerProp.getUnit();
        }
        //克重
        String weight = modelBomViewDto.getWeight();


        //过滤大于拆分层数的床次，且已下发的床次可替换的床次
        List<MarkerPropBed> allMarkerPropBedList = getAllMarkerPropBed(markerProp);
        List<MarkerPropBed> filterMarkerPropBedList = new ArrayList<>(allMarkerPropBedList.stream()
                .sorted(Comparator.comparing(MarkerPropBed::getBedCode))
                .filter(f -> f.getBedCode() > markerPropBed.getBedCode() && !f.getCropPushStatus()).toList());

        //所有床次获取顺延最大床次
        //床次顺延最大
        List<Integer> allBedCodeList = allMarkerPropBedList.stream().map(MarkerPropBed::getBedCode).toList();
        int bedCode = allMarkerPropBedList.size() + 1;
        AtomicInteger bedCodeRule = new AtomicInteger(bedCode);

        //需要更改床次的数据
        List<MarkerPropBed> updateMarkerPropBedList = new ArrayList<>();


        //拆分床次新增列表
        List<MarkerPropBed> propBedSplitList = new ArrayList<>();
        //拆分床次明细新增列表
        List<MarkerPropBedNum> propBedNumSplitList = new ArrayList<>();


        Integer markerPropBedStorey = markerPropBed.getStorey();
        //拆分次数
        int splitNum = markerPropBedStorey / putVo.getSplitStorey();
        for (int i = 0; i < splitNum; i++) {
            if (i == 0) {
                //修改床次层数
                markerPropBed.setStorey(putVo.getSplitStorey());
                //历史用户量
                markerPropBed.setHistoryClothUsage(markerPropBed.getClothUsage());
                //新用布量
                if (markerPropBed.getMarkerPropLength() != null) {
                    //获取最新的用量数据
                    BigDecimal clothUsage = getClothUsageBigDecimal(markerPropBed, unit, weight,markerProp.getCropLoss());
                    markerPropBed.setClothUsage(clothUsage);
                }
                markerPropBedNums.forEach(markerPropBedNum -> {
                    markerPropBedNum.setQuality((long) markerPropBed.getStorey() * markerPropBedNum.getSizeMaker());
                });
            } else {
                //拆分床次新增或者修改设置
                //如果下面床次存在替代的
                splitBedHandleAddBedAndUpdate(putVo, filterMarkerPropBedList, markerPropBed, unit, weight, markerProp, propBedSplitList, markerPropBedNums, propBedNumSplitList, updateMarkerPropBedList, allBedCodeList, bedCodeRule);
            }
        }

        //余数
        int remainder = markerPropBedStorey % putVo.getSplitStorey();
        if (remainder > 0) {
            putVo.setSplitStorey(remainder);
            //拆分床次新增或者修改设置
            splitBedHandleAddBedAndUpdate(putVo, filterMarkerPropBedList, markerPropBed, unit, weight,
                    markerProp, propBedSplitList, markerPropBedNums, propBedNumSplitList, updateMarkerPropBedList,
                    allBedCodeList, bedCodeRule);
        }

        //修改顺延历史床次
        upadetPostponeHistoryBed(filterMarkerPropBedList, updateMarkerPropBedList, bedCodeRule);

        //新增床次
        if (CollUtil.isNotEmpty(propBedSplitList)) {
            markerPropBedBiz.saveBatch(propBedSplitList);
        }
        if (CollUtil.isNotEmpty(propBedNumSplitList)) {
            markerPropBedNumBiz.saveBatch(propBedNumSplitList);
        }
        //更新唛架床次数据
        boolean anyMatch = markerPropBedBiz.updateById(markerPropBed);
        markerPropBedNumBiz.updateBatchById(markerPropBedNums);

        return anyMatch;
    }

    private static void splitBedHandleAddBedAndUpdate(MarkerPropBedSplitPutVo putVo, List<MarkerPropBed> filterMarkerPropBedList, MarkerPropBed markerPropBed, String unit, String weight, MarkerProp markerProp, List<MarkerPropBed> propBedSplitList, List<MarkerPropBedNum> markerPropBedNums, List<MarkerPropBedNum> propBedNumSplitList, List<MarkerPropBed> updateMarkerPropBedList, List<Integer> allBedCodeList, AtomicInteger bedCodeRule) {
        //新增床次
        //如果下面床次存在替代的
        if (CollUtil.isNotEmpty(filterMarkerPropBedList)){
            MarkerPropBed replaceMarkerPropBed = filterMarkerPropBedList.get(0);
            //新床次
            Integer bedCodeNew = replaceMarkerPropBed.getBedCode();
            //新增数据
            handleGetNewBed(putVo.getSplitStorey(), markerPropBed,bedCodeNew, unit, weight, markerProp, propBedSplitList, markerPropBedNums, propBedNumSplitList);

            //将第一个新增至可修改中
            updateMarkerPropBedList.add(replaceMarkerPropBed);
            //删除第一个索引数据
            filterMarkerPropBedList.remove(0);
        }else {

            //床次自增(判断是否有重叠的床次(裁剪任务拆分床次 允许手填，这里就得校验去重))
            while (allBedCodeList.contains((int) bedCodeRule.get())){
                //递增
                bedCodeRule.getAndIncrement();

                //废弃数据,防止床次手动填写导致床次计算规则出现问题
                propBedSplitList.add(MarkerPropBed.builder()
                        .id(IdUtil.getSnowflakeNextIdStr())
                        .productInstructCropId(markerProp.getProductInstructCropId())
                        .delFlag(Boolean.TRUE)
                        .bedCode(0)
                        .propId(markerProp.getId())
                        .styleId(markerProp.getStyleId())
                        .partCode(markerProp.getPartCode())
                        .selectPartCode(markerProp.getSelectPartCode())
                        .build());
            }

            //新床次设置
            int bedCodeNew = bedCodeRule.getAndIncrement();
            //处理获取新床次数据
            handleGetNewBed(putVo.getSplitStorey(), markerPropBed, bedCodeNew, unit, weight, markerProp, propBedSplitList, markerPropBedNums, propBedNumSplitList);
        }
    }

    private void upadetPostponeHistoryBed(List<MarkerPropBed> filterMarkerPropBedList, List<MarkerPropBed> updateMarkerPropBedList, AtomicInteger bedCodeRule) {
        if (CollUtil.isNotEmpty(filterMarkerPropBedList)){
            updateMarkerPropBedList.addAll(filterMarkerPropBedList);
        }

        if (CollUtil.isNotEmpty(updateMarkerPropBedList)){


            updateMarkerPropBedList.forEach(updateBed -> {

                if (CollUtil.isNotEmpty(filterMarkerPropBedList)){

                    MarkerPropBed propBed = filterMarkerPropBedList.get(0);
                    //新床次
                    Integer maxAndBedCode = propBed.getBedCode();
                    //更新其他床次顺延
                    markerPropBedBiz.updateById(MarkerPropBed.builder().id(updateBed.getId()).bedCode(maxAndBedCode).build());
                    UpdateWrapper<MarkerPropBedNum> bedNumUpdateWrapper = new UpdateWrapper<>();
                    bedNumUpdateWrapper.set("bed_code",maxAndBedCode);
                    bedNumUpdateWrapper.eq("prop_bed_id",updateBed.getId());
                    markerPropBedNumBiz.update(bedNumUpdateWrapper);

                    filterMarkerPropBedList.remove(0);

                }else {
                    int maxAndBedCode = bedCodeRule.getAndIncrement();
                    //更新其他床次顺延
                    markerPropBedBiz.updateById(MarkerPropBed.builder().id(updateBed.getId()).bedCode(maxAndBedCode).build());
                    UpdateWrapper<MarkerPropBedNum> bedNumUpdateWrapper = new UpdateWrapper<>();
                    bedNumUpdateWrapper.set("bed_code",maxAndBedCode);
                    bedNumUpdateWrapper.eq("prop_bed_id",updateBed.getId());
                    markerPropBedNumBiz.update(bedNumUpdateWrapper);
                }
            });
        }
    }

    private static void handleGetNewBed(Integer storey, MarkerPropBed markerPropBed, int bedCodeNew, String unit, String weight, MarkerProp markerProp, List<MarkerPropBed> propBedSplitList, List<MarkerPropBedNum> markerPropBedNums, List<MarkerPropBedNum> propBedNumSplitList) {
        //新增数据
        MarkerPropBed splitAddBed = BeanUtil.copyProperties(markerPropBed, MarkerPropBed.class);
        splitAddBed.setId(IdUtil.getSnowflakeNextIdStr());
        splitAddBed.setStorey(storey);
        //床次设置
        splitAddBed.setBedCode(bedCodeNew);
        //获取最新的用量数据
        BigDecimal clothUsage = getClothUsageBigDecimal(splitAddBed, unit, weight, markerProp.getCropLoss());
        splitAddBed.setClothUsage(clothUsage);

        splitAddBed.setHistoryClothUsage(null);
        splitAddBed.setSpiltSourceBedId(markerPropBed.getId());

        propBedSplitList.add(splitAddBed);
        //新增明细数据
        List<MarkerPropBedNum> propBedNumList = BeanUtil.copyToList(markerPropBedNums, MarkerPropBedNum.class);
        propBedNumList.forEach(bedNum -> {
            bedNum.setId(IdUtil.getSnowflakeNextIdStr());
            bedNum.setPropBedId(splitAddBed.getId());
            bedNum.setBedCode(splitAddBed.getBedCode());
            bedNum.setQuality((long) splitAddBed.getStorey() * bedNum.getSizeMaker());
        });
        propBedNumSplitList.addAll(propBedNumList);
    }


    /**
     * 拆分拉布剩余层数，新增床次
     *
     * @param putVo
     * @return
     */
    @Override
    public String splitFormBed(MarkerPropBedSplitPutVo putVo) {

        //查询床次
        MarkerPropBed markerPropBed = markerPropBedBiz.queryById(putVo.getBedId());
        if (markerPropBed == null) {
            throw new ServiceException("床次查寻不到数据");
        }
        //唛架
        MarkerProp markerProp = markerPropBiz.queryById(markerPropBed.getPropId());
        //查询单位\查询克重
        List<ModelBomViewDto> modelBomPartCodeList = modelBomService.queryBomPartCodeList(ModelBomQueryDto.builder().articleNo(markerPropBed.getArticleNo()).modelId(markerProp.getStyleId()).build());
        Map<String, ModelBomViewDto> bomMap = modelBomPartCodeList.stream().collect(Collectors.toMap(ModelBomViewDto::getPartCode, Function.identity(), (k1, k2) -> k2));
        ModelBomViewDto modelBomViewDto = bomMap.get(markerProp.getPartCode());
        //单位
        String unit = modelBomViewDto.getUnit();
        if (StrUtil.isNotBlank(markerProp.getUnit())){
            unit = markerProp.getUnit();
        }
        //克重
        String weight = modelBomViewDto.getWeight();

    
        //老床次层数
        Integer oldBedStorey = markerPropBed.getStorey() - putVo.getSplitStorey();
        if (putVo.getOldBedStorey() != null){
            //如果已经设定了老床次层数，则直接使用对应的层数(多色合裁拆分逻辑)
            oldBedStorey = putVo.getOldBedStorey();
        }
        //新床次层数(新床次拆分的层数)
        Integer newSplitStorey = putVo.getSplitStorey();

        //获取该布种下面所有的床次
        List<Integer> allBedCodeList = getAllBedCode(markerProp);

//        AtomicLong bedCodeRule = new AtomicLong(bedCode);
        Integer bedCode = putVo.getBedCode();
        if (putVo.getBedCode() != null){
            //校验该床次是否存在
            if (allBedCodeList.contains(bedCode)){
                throw new ServiceException("该床次已存在:" + bedCode);
            }
        }else {
            //拆分床次自增
            bedCode = allBedCodeList.size() + 1;
            //床次自增(判断是否有重叠的床次(裁剪任务拆分床次 允许手填，这里就得校验去重))
            while (allBedCodeList.contains(bedCode)){
                //如果床次重复,则自增床次
                bedCode = bedCode + 1;
//                bedCode = allBedCodeList.size() + 1;

                //废弃数据,防止床次手动填写导致床次计算规则出现问题
                markerPropBedBiz.add(MarkerPropBedAddDto.builder()
                        .id(IdUtil.getSnowflakeNextIdStr())
                        .productInstructCropId(markerProp.getProductInstructCropId())
                        .delFlag(Boolean.TRUE)
                        .bedCode(0)
                        .propId(markerProp.getId())
                        .styleId(markerProp.getStyleId())
                        .partCode(markerProp.getPartCode())
                        .selectPartCode(markerProp.getSelectPartCode())
                        .spiltSourceBedId(markerPropBed.getId())
                        .build());
            }
        }


        //查询床次明细
        List<MarkerPropBedNum> markerPropBedNums = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder()
                .propBedId(markerPropBed.getId())
                .build());

        //修改床次层数
        markerPropBed.setStorey(oldBedStorey);

        //历史用户量
        markerPropBed.setHistoryClothUsage(markerPropBed.getClothUsage());
        //新用布量
        if (markerPropBed.getMarkerPropLength() != null) {

            //获取最新的用量数据
            BigDecimal clothUsage = getClothUsageBigDecimal(markerPropBed, unit, weight,markerProp.getCropLoss());
            markerPropBed.setClothUsage(clothUsage);

//            markerPropBed.setClothUsage(markerPropBed.getMarkerPropLength().multiply(new BigDecimal(markerPropBed.getStorey())));
        }
        if (StrUtil.isNotBlank(putVo.getSplitOldArticleNo())){
            markerPropBed.setOldArticleNo(markerPropBed.getArticleNo());
            markerPropBed.setArticleNo(putVo.getSplitOldArticleNo());
        }
        markerPropBedNums.forEach(markerPropBedNum -> {
            markerPropBedNum.setQuality((long) markerPropBed.getStorey() * markerPropBedNum.getSizeMaker());

            //(多色合裁拆分逻辑)
            markerPropBedNum.setOldArticleNo(markerPropBed.getOldArticleNo());
            markerPropBedNum.setArticleNo(markerPropBed.getArticleNo());
        });
        //更新唛架床次数据
        markerPropBedBiz.updateById(markerPropBed);
        markerPropBedNumBiz.updateBatchById(markerPropBedNums);


        //新增数据
        MarkerPropBed splitAddBed = BeanUtil.copyProperties(markerPropBed, MarkerPropBed.class);
        splitAddBed.setId(IdUtil.getSnowflakeNextIdStr());
        splitAddBed.setStorey(newSplitStorey);
        splitAddBed.setBedCode(bedCode);
        //用布量
        if (splitAddBed.getMarkerPropLength() != null) {
            //获取最新的用量数据
            BigDecimal clothUsage = getClothUsageBigDecimal(splitAddBed, unit, weight,markerProp.getCropLoss());
            splitAddBed.setClothUsage(clothUsage);
        }
        splitAddBed.setHistoryClothUsage(null);
        splitAddBed.setCropPushStatus(Boolean.TRUE);
        splitAddBed.setSpiltSourceBedId(markerPropBed.getId());

        //(多色合裁拆分逻辑)
        if (StrUtil.isNotBlank(putVo.getSplitNewArticleNo())){
            splitAddBed.setArticleNo(putVo.getSplitNewArticleNo());
        }

        //新增明细数据
        List<MarkerPropBedNum> propBedNumList = BeanUtil.copyToList(markerPropBedNums, MarkerPropBedNum.class);
        propBedNumList.forEach(bedNum -> {
            bedNum.setId(IdUtil.getSnowflakeNextIdStr());
            bedNum.setPropBedId(splitAddBed.getId());
            bedNum.setBedCode(splitAddBed.getBedCode());
            bedNum.setQuality((long) splitAddBed.getStorey() * bedNum.getSizeMaker());
            //(多色合裁拆分逻辑)
            bedNum.setArticleNo(splitAddBed.getArticleNo());
        });
        markerPropBedNumBiz.saveBatch(propBedNumList);

        //返回一个新增成功即可
        boolean save = markerPropBedBiz.save(splitAddBed);

        return splitAddBed.getId();
    }


    @Override
    public Integer incrementalBedCode(MarkerPropBedQueryDto bedQueryDto) {
        if (StrUtil.isBlank(bedQueryDto.getPropId())){
            throw new ServiceException("参数错误:markerPropId");
        }

        MarkerProp markerProp = markerPropBiz.queryById(bedQueryDto.getPropId());
        List<Integer> allBedCodeList = getAllBedCode(markerProp);

        //拆分床次自增
        int bedCode = allBedCodeList.size() + 1;
        //床次自增(判断是否有重叠的床次(裁剪任务拆分床次 允许手填，这里就得校验去重))
        while (allBedCodeList.contains(bedCode)) {
            //如果床次重复,则自增床次
            bedCode = bedCode + 1;
        }

        return bedCode;
    }

    @Override
    public List<Integer> getAllBedCode(MarkerProp markerProp) {
        //获取裁剪指令单
        InstructCrop instructCrop = instructCropBiz.queryById(markerProp.getProductInstructCropId());
        //查询裁剪款式对应的套装指令单(查出所有的裁剪指令单)
        List<InstructCrop> instructCrops = instructCropBiz.queryList(InstructCropQueryDto.builder()
//                .productionNumber(instructCrop.getProductionNumber())
                .modelId(instructCrop.getModelId())
                .suit(instructCrop.getSuit())
                .build());
        List<String> cropIdList = instructCrops.stream().map(InstructCrop::getId).toList();



        //先获取当前货号所属车间
        MarkerPropArticleNoMerge propArticleNoMerge = markerPropArticleNoMergeBiz.queryByModel(MarkerPropArticleNoMergeQueryDto.builder()
                .articleNo(markerProp.getArticleNo())
                .productInstructCropId(markerProp.getProductInstructCropId())
                .build());

        if (propArticleNoMerge == null || propArticleNoMerge.getWorkshopType() == null){
            MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().build();
            //不同货号(只需要考虑裁剪指令单即可)
            propBedQueryDto.setPartCode(markerProp.getPartCode());
            propBedQueryDto.setSelectPartCode(markerProp.getSelectPartCode());
            propBedQueryDto.setProductInstructCropIdList(instructCrops.stream().map(InstructCrop::getId).toList());
            List<Integer> allBedCodeList = markerPropBedBiz.allBedCode(propBedQueryDto);
            return allBedCodeList;
        }


        //查询床次递增数据
//        long bedCode = markerPropBedBiz.totalCount(MarkerPropBedQueryDto.builder().propId(markerPropBed.getPropId()).build()) + 1;

        //查询符合相同车间的裁剪指令单(过滤符合匹配的裁剪指令单、因为有可能相同款式分别分配给 不同的车间(大货车间、户外车间))
        MarkerPropArticleNoMergeQueryDto articleNoMergeQueryDto = MarkerPropArticleNoMergeQueryDto.builder()
//                .articleNo(articleNo)
                .productInstructCropIdList(cropIdList)
                .workshopType(propArticleNoMerge.getWorkshopType())
                .build();
        List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(articleNoMergeQueryDto);
        List<String> filterCropIdList = propArticleNoMerges.stream().map(MarkerPropArticleNoMerge::getProductInstructCropId).distinct().toList();


//        //查询匹配的唛架(查询符合该裁剪指令单对应的唛架)
//        MarkerPropQueryDto propQueryDto = MarkerPropQueryDto.builder()
//                .productInstructCropIdList(filterCropIdList)
////                .partCode(markerProp.getPartCode())
//                .likeSelectPartCode(markerProp.getPartCode())
////                .articleNo(markerProp.getArticleNo())
//                .build();
//        //户外车间要按照货号维度来计算床次
//        if (propArticleNoMerge.getWorkshopType() == 1){
//            propQueryDto.setArticleNo(markerProp.getArticleNo());
//        }
//        List<MarkerProp> markerProps = markerPropBiz.queryList(propQueryDto);
//
//
//        MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().build();
//        propBedQueryDto.setPropIdList(markerProps.stream().map(MarkerProp::getId).toList());
//        //防止裁剪任务裁剪床次手动乱填写床次，这里需要特殊查询处理
//        List<Integer> allBedCodeList = markerPropBedBiz.allBedCode(propBedQueryDto);
//        return allBedCodeList;

        MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().build();
        if (propArticleNoMerge.getWorkshopType() == 1){
            //户外车间
            //过滤相同货号布种唛架
            List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder()
                    .productInstructCropIdList(filterCropIdList)
                    .partCode(markerProp.getPartCode())
                    .selectPartCode(markerProp.getSelectPartCode())
                    .articleNo(markerProp.getArticleNo())
                    .build());
            List<String> propIdList = markerProps.stream().map(MarkerProp::getId).toList();
            propBedQueryDto.setPropIdList(propIdList);
        }else if (propArticleNoMerge.getWorkshopType() == 2){
            //大货车间
            //不同货号(只需要考虑裁剪指令单即可)
//            propBedQueryDto.setPartCode(markerProp.getPartCode());
//            propBedQueryDto.setSelectPartCode(markerProp.getSelectPartCode());
            propBedQueryDto.setLikeSelectPartCode(markerProp.getPartCode());
            propBedQueryDto.setProductInstructCropIdList(filterCropIdList);

            //需过滤掉其他车间的唛架

            //查询符合相同车间的裁剪指令单(过滤符合匹配的裁剪指令单、因为有可能相同款式分别分配给 不同的车间(大货车间、户外车间))
            MarkerPropArticleNoMergeQueryDto otherArticleNoMergeQueryDto = MarkerPropArticleNoMergeQueryDto.builder()
                    .productInstructCropIdList(cropIdList)
                    .workshopType(InstructCropWorkshopType.OUTDOORS.getCode())
                    .build();
            List<MarkerPropArticleNoMerge> otherPropArticleNoMerges = markerPropArticleNoMergeBiz.queryList(otherArticleNoMergeQueryDto);
            if (CollUtil.isNotEmpty(otherPropArticleNoMerges)){
                List<String> otherFilterCropIdList = propArticleNoMerges.stream().map(MarkerPropArticleNoMerge::getProductInstructCropId).distinct().toList();

                //查询对应所有的唛架
                List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder()
                        .productInstructCropIdList(otherFilterCropIdList)
                        .likeSelectPartCode(markerProp.getPartCode())
                        .build());
                if (CollUtil.isNotEmpty(markerProps)){
                    //过滤出不是当前车间的唛架数据
                    List<String> list = otherPropArticleNoMerges.stream().map(m -> m.getArticleNo() + "," + m.getProductInstructCropId()).toList();
                    List<String> filterNePropId = markerProps.stream().filter(f -> list.contains(f.getArticleNo() + "," + f.getProductInstructCropId())).map(MarkerProp::getId).toList();
                    propBedQueryDto.setNePropIdList(filterNePropId);
                }
            }


        }
        //防止裁剪任务裁剪床次手动乱填写床次，这里需要特殊查询处理
        List<Integer> allBedCodeList = markerPropBedBiz.allBedCode(propBedQueryDto);
        return allBedCodeList;
    }



    @Override
    public List<MarkerPropBed> getAllMarkerPropBed(MarkerProp markerProp) {
        //获取裁剪指令单
        InstructCrop instructCrop = instructCropBiz.queryById(markerProp.getProductInstructCropId());
        //查询裁剪款式对应的套装指令单(查出所有的裁剪指令单)
        List<InstructCrop> instructCrops = instructCropBiz.queryList(InstructCropQueryDto.builder()
//                .productionNumber(instructCrop.getProductionNumber())
                .modelId(instructCrop.getModelId())
                .suit(instructCrop.getSuit())
                .build());
        List<String> cropIdList = instructCrops.stream().map(InstructCrop::getId).toList();



        //先获取当前货号所属车间
        MarkerPropArticleNoMerge propArticleNoMerge = markerPropArticleNoMergeBiz.queryByModel(MarkerPropArticleNoMergeQueryDto.builder()
                .articleNo(markerProp.getArticleNo())
                .productInstructCropId(markerProp.getProductInstructCropId())
                .build());

        if (propArticleNoMerge == null || propArticleNoMerge.getWorkshopType() == null){
            MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().build();
            //不同货号(只需要考虑裁剪指令单即可)
            propBedQueryDto.setPartCode(markerProp.getPartCode());
            propBedQueryDto.setSelectPartCode(markerProp.getSelectPartCode());
            propBedQueryDto.setProductInstructCropIdList(instructCrops.stream().map(InstructCrop::getId).toList());
            List<MarkerPropBed> allBedCodeList = markerPropBedBiz.getAllMarkerPropBed(propBedQueryDto);
            return allBedCodeList;
        }


        //查询床次递增数据
//        long bedCode = markerPropBedBiz.totalCount(MarkerPropBedQueryDto.builder().propId(markerPropBed.getPropId()).build()) + 1;

        //查询符合相同车间的裁剪指令单(过滤符合匹配的裁剪指令单、因为有可能相同款式分别分配给 不同的车间(大货车间、户外车间))
        MarkerPropArticleNoMergeQueryDto articleNoMergeQueryDto = MarkerPropArticleNoMergeQueryDto.builder()
//                .articleNo(articleNo)
                .productInstructCropIdList(cropIdList)
                .workshopType(propArticleNoMerge.getWorkshopType())
                .build();
        List<MarkerPropArticleNoMerge> propArticleNoMerges = markerPropArticleNoMergeBiz.queryList(articleNoMergeQueryDto);
        List<String> filterCropIdList = propArticleNoMerges.stream().map(MarkerPropArticleNoMerge::getProductInstructCropId).distinct().toList();


        MarkerPropBedQueryDto propBedQueryDto = MarkerPropBedQueryDto.builder().build();
        if (propArticleNoMerge.getWorkshopType() == 1){
            //户外车间
            //过滤相同货号布种唛架
            List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder()
                    .productInstructCropIdList(filterCropIdList)
                    .partCode(markerProp.getPartCode())
                    .selectPartCode(markerProp.getSelectPartCode())
                    .articleNo(markerProp.getArticleNo())
                    .build());
            List<String> propIdList = markerProps.stream().map(MarkerProp::getId).toList();
            propBedQueryDto.setPropIdList(propIdList);
        }else if (propArticleNoMerge.getWorkshopType() == 2){
            //大货车间
            //不同货号(只需要考虑裁剪指令单即可)
//            propBedQueryDto.setPartCode(markerProp.getPartCode());
//            propBedQueryDto.setSelectPartCode(markerProp.getSelectPartCode());
            propBedQueryDto.setLikeSelectPartCode(markerProp.getPartCode());
            propBedQueryDto.setProductInstructCropIdList(filterCropIdList);
        }
        //防止裁剪任务裁剪床次手动乱填写床次，这里需要特殊查询处理
        List<MarkerPropBed> allBedCodeList = markerPropBedBiz.getAllMarkerPropBed(propBedQueryDto);
        return allBedCodeList;
    }

    /**
     * 新增裁剪床次明细数据
     * @param formBedViewDto
     * @param instructCrop
     * @param markerProp
     * @param splitAddBed
     * @param propBedNumSplitList
     */
   /* private static void handleAddBedAndNumList(InstructFormBedViewDto formBedViewDto, InstructCrop instructCrop,
                                               MarkerProp markerProp,
                                               MarkerPropBed splitAddBed,
                                               *//*List<InstructFormBedAddDto> formBedAddDtos,*//*
                                               List<MarkerPropBedNum> propBedNumSplitList*//*, List<InstructFormBedNumAddDto> bedNumAddDtoList*//*) {
        InstructFormBedAddDto formBedAddDto = InstructFormBedAddDto
                .builder()
                .cropInstructFormMarkerPropId(formBedViewDto.getCropInstructFormMarkerPropId())
                .id(IdUtil.getSnowflakeNextIdStr())
                .modelId(instructCrop.getModelId())
                .modelCode(instructCrop.getModelCode())
                .productInstructCropId(instructCrop.getId())
                .productInstructCropCode(instructCrop.getInstructCropCode())
                .productMarkerPropId(markerProp.getId())
                .productMarkerPropBedId(splitAddBed.getId())
                .articleNo(markerProp.getArticleNo())
                .partCode(markerProp.getPartCode())
                .partCodeMemo(markerProp.getPartCodeMemo())
                .spreaderStatus(SpreaderStatus.WAITSPREADER.getValue().byteValue())
                .cropStatus(CropStatus.WAITCROP.getValue().byteValue())
                .ticketPrintStatus(TicketPrintStatus.UNPRINTED.getValue())
                .markerBedNum(splitAddBed.getBedCode())
                .plannedStorey(splitAddBed.getStorey())
                .build();
        formBedAddDtos.add(formBedAddDto);

        //新增新增任务床次明细
        propBedNumSplitList.forEach(bedNumAdd -> {
            InstructFormBedNumAddDto bedNumAddDto = InstructFormBedNumAddDto
                    .builder()
                    .cropInstructFormMarkerPropId(formBedViewDto.getCropInstructFormMarkerPropId())
                    .cropInstructFormBedId(formBedAddDto.getId())
                    .modelId(instructCrop.getModelId())
                    .modelCode(instructCrop.getModelCode())
                    .productInstructCropId(instructCrop.getId())
                    .productInstructCropCode(instructCrop.getInstructCropCode())
                    .productMarkerPropId(markerProp.getId())
                    .markerBedNum(splitAddBed.getBedCode())
                    .articleNo(markerProp.getArticleNo())
                    .partCode(markerProp.getPartCode())
                    .measures(bedNumAdd.getMeasures())
                    .sizeMarker(bedNumAdd.getSizeMaker())
                    .build();
            bedNumAddDtoList.add(bedNumAddDto);
        });
    }*/

    /**
     * 修改颜色主身布种
     *
     * @param suitVo
     * @param styleId
     * @param articleNo
     * @return
     */
    private boolean updateColourIndexPartCode(MarkerPropBedBunSaveSuitVo suitVo, String styleId, String articleNo) {
        List<ModelColourGroup> modelColourGroupList = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(styleId).oldArticleNo(articleNo).build());
        if (CollUtil.isEmpty(modelColourGroupList)) {
            throw new ServiceException("没有找到对应的货号套装信息");
        }

        //套装布种拼接是可变的
        JSONObject rootObj = JSONUtil.parseObj(suitVo);
        //遍历比较修改套装布种
        modelColourGroupList.forEach(f -> {
            //前端根据拼接来的，是可变的
            String partCode = null;
            if (StrUtil.isNotBlank(f.getSuit())) {
                partCode = rootObj.getStr("partCode" + f.getSuit());
            } else {
                partCode = rootObj.getStr("indexPartCode");
            }
            if (StrUtil.isNotBlank(partCode)) {
                f.setIndexPartCode(partCode);
            }
        });

        return colourGroupBiz.updateBatchById(modelColourGroupList);
    }

    private void exportMarkerHandleData(String articleNo, List<MarkerProp> propList, Map<String, MarkerProp> markerPropMap, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap, Map<String, List<MarkerPropBedNumViewDto>> sizeMarkerNumber, Model model, Map<String, Object> hearderMap, List<Map<String, Object>> datas) {
        Map<String, String> partCodePropIdMap = new HashMap<>();
        propList.forEach(i -> {
            partCodePropIdMap.put(i.getPartCode(), i.getId());
        });
        Set<String> partCodeSet = partCodePropIdMap.keySet();
        List<String> partCodeSortList = new ArrayList<>(partCodeSet);
        Collections.sort(partCodeSortList);
        List<String> propIdSortList = partCodeSortList.stream().map(partCodePropIdMap::get).toList();

        propIdSortList.forEach(f -> {
            MarkerProp markerProp = markerPropMap.get(f);
            //头部数据
            String materialName = "";
            String userPart = "";
            Object objectHearder = hearderMap.get(markerProp.getPartCode());
            if (ObjectUtil.isNotEmpty(objectHearder)) {
                com.alibaba.fastjson.JSONObject parseHearder = com.alibaba.fastjson.JSONObject.parseObject(JSON.toJSONString(objectHearder));
                materialName = parseHearder.getString("materialName");
                userPart = parseHearder.getString("userPart");

            }


            Map<Integer, MarkerPropBedViewDto> propBedViewDtoMap = bedInfoMap.get(markerProp.getId());

            List<Integer> propBedSortList = propBedViewDtoMap.keySet().stream().sorted().toList();
            for (Integer propBedCode : propBedSortList) {

                //床次表
                MarkerPropBedViewDto markerPropBedViewDto = propBedViewDtoMap.get(propBedCode);
                String key = markerProp.getId() + "," + propBedCode;
                List<MarkerPropBedNumViewDto> propBedNumViewDtos = sizeMarkerNumber.get(key);
                Map<String, Object> hashMap = new HashMap<>();
                hashMap.put("modelCode", model.getModelCode());
                hashMap.put("articleNo", articleNo);
                hashMap.put("partCode", StrUtil.isBlank(markerProp.getPartCodeMemo()) ? markerProp.getPartCode() : markerProp.getPartCode() + markerProp.getPartCodeMemo());
                hashMap.put("materialName", materialName);
                hashMap.put("userPart", userPart);
//                hashMap.put("unit",unit);
                hashMap.put("storey", markerPropBedViewDto.getStorey());
                hashMap.put("bedCode", propBedCode);
                //唛架合计数 （件份）
                hashMap.put("markerSum", markerPropBedViewDto.getMarker());

                hashMap.put("markerLength", markerPropBedViewDto.getMarkerLength());
                hashMap.put("clothUsage", NumberUtils.calculatorNumber(markerPropBedViewDto.getMarkerLength(), markerPropBedViewDto.getStorey()));

                //唛架长度导出
                if ( markerPropBedViewDto.getMarkerPropLength() != null){
                    hashMap.put("markerPropLength", markerPropBedViewDto.getMarkerPropLength());
                    hashMap.put("clothUsage", markerPropBedViewDto.getClothUsage());
                }

                for (MarkerPropBedNumViewDto propBedNumViewDto : propBedNumViewDtos) {
                    //尺码件数
                    hashMap.put(propBedNumViewDto.getMeasures(), propBedNumViewDto.getSizeMaker());
                }
                datas.add(hashMap);
            }
        });
    }

    /**
     * 删除批次下面的唛架信息
     *
     * @param batchId
     * @param articleNo
     * @return
     */
    @Override
    public Boolean deleteBatchMarker(String batchId, String articleNo) {

        if (StrUtil.isBlank(batchId) || StrUtil.isBlank(articleNo)) {
            throw new ServiceException("数据传入为空");
        }

        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);


        //校验工作指令单
        List<InstructSettingSort> instructSettingSorts = instructSettingSortBiz.queryList(InstructSettingSortQueryDto.builder().markerPropBatchId(batchId).build());
        if (CollUtil.isNotEmpty(instructSettingSorts)) {
            List<InstructSettingSort> settingSortList = instructSettingSorts.stream().filter(f -> StrUtil.isNotBlank(f.getInstructFormId())).toList();
            if (CollUtil.isNotEmpty(settingSortList) && settingSortList.size() > 0) {
                throw new ServiceException("已经生成了工作指令单不可全部删除");
            }
        }


        //获取唛架信息
        List<MarkerProp> markerProps = markerPropBiz.queryList(MarkerPropQueryDto.builder().eqBatchId(batchId).styleId(markerPropBatch.getStyleId())/*.eqArticleNo(articleNo)*/.oldArticleNo(articleNo).build());
        if (CollUtil.isEmpty(markerProps)) {
            throw new ServiceException("没有唛架数据删除");
        }


        //删除唛架信息
        List<String> markerPropIdList = markerProps.stream().map(MarkerProp::getId).toList();
        markerPropBiz.removeBatchByIds(markerPropIdList);

        List<MarkerPropBed> markerPropBeds = markerPropBedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(markerPropIdList).build());
        if (CollUtil.isNotEmpty(markerPropBeds)) {
            List<String> markerPropBedIdList = markerPropBeds.stream().map(MarkerPropBed::getId).toList();
            markerPropBedBiz.removeBatchByIds(markerPropBedIdList);
        }

        List<MarkerPropBedNum> markerPropBedNums = markerPropBedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).build());
        if (CollUtil.isNotEmpty(markerPropBedNums)) {
            List<String> markerPropBedNumIdList = markerPropBedNums.stream().map(MarkerPropBedNum::getId).toList();
            markerPropBedNumBiz.removeBatchByIds(markerPropBedNumIdList);
        }

        return true;
    }


    private List<String> getResultSizeList(Set<String> allExistingMeasure, String modelId) {
        ModelSize modelSize = modelSizeBiz.queryByModel(ModelSizeQueryDto.builder().eqModelId(modelId).build());
        if (Objects.isNull(modelSize)) {
            throw new ServiceException("该款式没有设置ModelSize数据");
        }
        //需要按照基础数据的尺码顺序排序
        DataSizeQueryDto sizeQueryDto = DataSizeQueryDto.builder().build();
        sizeQueryDto.setSortColumn("+sort");
        sizeQueryDto.setSizeType(modelSize.getSizeDictionaryDetailCode());
        List<DataSizeViewDto> dataSizeViewDtoList = dataSizeClient.querySizeList(sizeQueryDto);
        //从基础数据里拿到所有尺码的排序数据
        List<String> allSize = dataSizeViewDtoList.stream().map(DataSizeViewDto::getName).collect(Collectors.toList());
        Set<String> allSizeSet = new LinkedHashSet<>(allSize);
        //要返回给前端的排序尺码
        return allSizeSet.stream().filter(allExistingMeasure::contains).toList();

    }

    /**
     * 列头
     *
     * @param resultSizeList
     * @return
     */
    private List<Map<String, Object>> buildTitle(List<String> resultSizeList, String partCode, LinkedHashMap<String, List<MarkerProp>> partCodeGroup, MarkerProp markerProp) {
        List<Map<String, Object>> arrayNode = new ArrayList<>();
        //处理通用唛架表头
        handleGeneralBuildTitle(null,resultSizeList, partCode, partCodeGroup, markerProp, arrayNode);
        arrayNode.add(createTitleNode("markerLength", "唛架长/M", true));
        arrayNode.add(createTitleNode("clothUsage", "用布量/M", true));

        return arrayNode;
    }

    /**
     * 处理通用唛架表头
     *
     * @param resultSizeList
     * @param partCode
     * @param partCodeGroup
     * @param markerProp
     * @param arrayNode
     */
    private void handleGeneralBuildTitle(List<String> articleNoList,List<String> resultSizeList, String partCode, LinkedHashMap<String, List<MarkerProp>> partCodeGroup, MarkerProp markerProp, List<Map<String, Object>> arrayNode) {
        arrayNode.add(createTitleNode("bedCode", "床次"));
        if (StrUtil.isNotBlank(markerProp.getProductInstructCropId()) && !markerProp.getCropDetailStatus().equals(ProductInstructCropStatus.WAIT_MARKER.getValue())) {
            arrayNode.add(createTitleNode("cropPushStatusName", "状态"));
        }

        if (articleNoList != null && articleNoList.size() > 1){
            //多色合裁
            Map<String, Object> titleNode = createTitleNode("articleNoList", "货号", true);
            titleNode.put("valueType", "select");

            List<HashMap<String, String>> hashMapList = articleNoList.stream().map(articleNo -> {
                HashMap<String, String> hashMap = new HashMap<>();
                hashMap.put("label", articleNo);
                hashMap.put("value", articleNo);
                return hashMap;
            }).toList();
            HashMap<String, Object> optionsMap = new HashMap<>(1);
            optionsMap.put("options", hashMapList);
            titleNode.put("fieldProps",optionsMap);
            arrayNode.add(titleNode);
        }

        arrayNode.add(createTitleNode("storey", "层数", true));

        //分部件排版
        if (markerProp.getSeparateStatus() && StrUtil.isNotBlank(markerProp.getSuit())) {

            //查询多个套装货号 ，遍历组装不同的表头
            List<MarkerProp> markerProps = partCodeGroup.get(markerProp.getPartCode());
            if (CollUtil.isNotEmpty(markerProps)) {
                List<MarkerProp> markerPropList = markerProps.stream().sorted(Comparator.comparing(MarkerProp::getSuit)).toList();
                for (MarkerProp prop : markerPropList) {

                    for (String size : resultSizeList) {
                        //尺码表头设置(加上套装标识)
                        Map<String, Object> node = createTitleNode(size + prop.getSuit(), size + "(" + prop.getSuit() + ")", true);
                        if (CommonStringUtils.isNotEmpty(partCode)) {
                            node.put("isSize", true);
                        }
                        arrayNode.add(node);
                    }
                }
            }

        } else {
            for (String size : resultSizeList) {
                Map<String, Object> node = createTitleNode(size, size, true);
                if (CommonStringUtils.isNotEmpty(partCode)) {
                    node.put("isSize", true);
                }
                arrayNode.add(node);
            }
        }
        arrayNode.add(createTitleNode("marker", "件份"));
    }

    private Map<String, Object> createTitleNode(String dataIndex, String title) {
        return createTitleNode(dataIndex, title, false);
    }

    private Map<String, Object> createTitleNode(String dataIndex, String title, boolean editable) {
        Map<String, Object> node = new HashMap<>();
        node.put("dataIndex", dataIndex);
        node.put("title", title);
        if (editable) {
            node.put("editable", true);
        }
        return node;
    }

    private List<Map<String, Object>> buildDataSource(String propId, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap,
                                                      Map<String, List<Map<Integer, Object>>> partBedSizeMap,
                                                      LinkedHashMap<String, List<MarkerProp>> partCodeGroup, MarkerProp markerProp) {

        //查询床次数据
        //[床次1={XS=0, S=5, M=10, L=20 ....}, 床次2={}]
        List<Map<Integer, Object>> partBedSizeList = partBedSizeMap.get(propId);
        if (CollUtil.isEmpty(partBedSizeList)) {
            return new ArrayList<>();
        }

        //按照分部件排版处理，分部件排版需要考虑套装标识  T1,T2
        if (markerProp.getSeparateStatus() && StrUtil.isNotBlank(markerProp.getSuit()) && CollectionUtil.isNotEmpty(partBedSizeList)) {
            return getMapList(propId, bedInfoMap, partCodeGroup, markerProp, partBedSizeList);

        } else {
            return getMaps(propId, bedInfoMap, partBedSizeList);
        }


/*        //[床次1={XS=0, S=5, M=10, L=20 ....}, 床次2={}]
        List<Map<Integer, Object>> partBedSizeList = partBedSizeMap.get(propId);
        if (CollectionUtil.isNotEmpty(partBedSizeList)) {
            partBedSizeList.forEach(i -> {
                //i 是 床次1={XS=0, S=5, M=10, L=20 ....}
                i.forEach((k, v) -> {
                    Map<String, Object> json = new HashMap<>();
                    Map<String, Object> sizeMap = (Map<String, Object>) v;
                    //放入所有尺码信息
                    json.putAll(sizeMap);
                    MarkerPropBedViewDto dto = bedInfoMap.get(propId).get(k);
                    //放入床id
                    json.put("bedId", dto.getId());
                    json.put("bedCode", "第" + k + "床");
                    json.put("storey", dto.getStorey());
                    json.put("marker", dto.getMarker());
                    json.put("markerLength", dto.getMarkerLength());
                    //计算用布量
                    json.put("clothUsage", NumberUtils.calculatorNumber(dto.getMarkerLength(), dto.getStorey()));
                    arrayNode.add(json);
                });
            });
        }*/
//        return arrayNode;
    }

    private static List<Map<String, Object>> getMaps(String propId, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap, List<Map<Integer, Object>> partBedSizeList) {
        List<Map<String, Object>> arrayNode = new ArrayList<>(partBedSizeList.size());
        //[床次1={XS=0, S=5, M=10, L=20 ....}, 床次2={}]
        if (CollectionUtil.isNotEmpty(partBedSizeList)) {
            partBedSizeList.forEach(i -> {
                //i 是 床次1={XS=0, S=5, M=10, L=20 ....}
                i.forEach((k, v) -> {
                    Map<String, Object> json = new HashMap<>();
                    Map<String, Object> sizeMap = (Map<String, Object>) v;
                    //放入所有尺码信息
                    json.putAll(sizeMap);
                    MarkerPropBedViewDto dto = bedInfoMap.get(propId).get(k);
                    //放入床id
                    json.put("bedId", dto.getId());
                    json.put("bedCode", "第" + k + "床");
                    json.put("storey", dto.getStorey());
                    json.put("marker", dto.getMarker());
                    json.put("cropPushStatus", dto.getCropPushStatus());
                    json.put("cropPushStatusName", dto.getCropPushStatus() ? "已下发" : "待下发");
                    json.put("articleNoList", Arrays.stream(dto.getArticleNo().split("/")).toList());

                    //如果是唛架批次
                    if (StrUtil.isNotBlank(dto.getBatchId())) {
                        json.put("markerLength", dto.getMarkerLength());
                        //计算用布量
                        json.put("clothUsage", NumberUtils.calculatorNumber(dto.getMarkerLength(), dto.getStorey()));
                    } else if (StrUtil.isNotBlank(dto.getProductInstructCropId())) {
                        //马克长
                        json.put("markerPropLength", dto.getMarkerPropLength());
                        //实际幅宽
                        json.put("actualWidth", dto.getActualWidth());
                        //计算用布量
                        if (dto.getClothUsage() != null) {
                            json.put("clothUsage", dto.getClothUsage());
                            json.put("mClothUsage",dto.getClothUsage());
                        } else {
                            json.put("clothUsage", NumberUtils.calculatorNumber(dto.getMarkerPropLength(), dto.getStorey()));
                        }
                    }

                    arrayNode.add(json);
                });
            });
        }
        return arrayNode;
    }

    private static List<Map<String, Object>> getMapList(String propId, Map<String, Map<Integer, MarkerPropBedViewDto>> bedInfoMap, LinkedHashMap<String, List<MarkerProp>> partCodeGroup, MarkerProp markerProp, List<Map<Integer, Object>> partBedSizeList) {
        LinkedHashMap<Integer, Map<String, Object>> benNumAndSizeMap = new LinkedHashMap<>();
        List<MarkerProp> markerProps = partCodeGroup.get(markerProp.getPartCode());

        for (MarkerProp prop : markerProps) {
            for (Map<Integer, Object> bedAndSizeEntry : partBedSizeList) {
                for (Map.Entry<Integer, Object> integerObjectEntry : bedAndSizeEntry.entrySet()) {

                    //床次
                    Integer beadNum = integerObjectEntry.getKey();
                    //尺码唛架
                    Object sizeAndMarkerObj = integerObjectEntry.getValue();

                    Map<String, Object> sizeAndMarkerMap = benNumAndSizeMap.get(beadNum);

                    if (sizeAndMarkerMap == null) {
                        Map<String, Object> sizeMap = (Map<String, Object>) sizeAndMarkerObj;

                        //套装标识需要报所有的尺码拿出来，将套装标识货号拼接
                        HashMap<String, Object> hashMap = new HashMap<>();
                        sizeMap.forEach((key1, entryValue) -> {
                            if (StrUtil.isNotBlank(prop.getSuit())) {
                                hashMap.put(key1 + prop.getSuit(), entryValue);
                            } else {
                                hashMap.put(key1, entryValue);
                            }
                        });
                        //放入所有尺码信息
                        Map<String, Object> json = new HashMap<>(hashMap);
                        MarkerPropBedViewDto dto = bedInfoMap.get(propId).get(beadNum);
                        //放入所有尺码
                        json.putAll(hashMap);
                        //放入床id
                        json.put("bedId", dto.getId());
                        json.put("articleNoList", Arrays.stream(dto.getArticleNo().split("/")).toList());
                        json.put("bedCode", "第" + beadNum + "床");
                        //床次序号
                        json.put("bedCodeNum", beadNum);
                        json.put("storey", dto.getStorey());
                        json.put("marker", dto.getMarker());
                        //如果是唛架批次
                        if (StrUtil.isNotBlank(dto.getBatchId())) {
                            json.put("markerLength", dto.getMarkerLength());
                            //计算用布量
                            json.put("clothUsage", NumberUtils.calculatorNumber(dto.getMarkerLength(), dto.getStorey()));
                        } else if (StrUtil.isNotBlank(dto.getProductInstructCropId())) {
                            //如果是裁剪指令单
                            //马克长
                            json.put("markerPropLength", dto.getMarkerPropLength());
                            //实际幅宽
                            json.put("actualWidth", dto.getActualWidth());
                            //计算用布量
                            if (dto.getClothUsage() != null) {
                                json.put("clothUsage", dto.getClothUsage());
                                //用布量(M)
                                json.put("mClothUsage",dto.getClothUsage());
                            } else {
                                json.put("clothUsage", NumberUtils.calculatorNumber(dto.getMarkerPropLength(), dto.getStorey()));
                            }
                        }
                        json.put("cropPushStatus", dto.getCropPushStatus());
                        json.put("cropPushStatusName", dto.getCropPushStatus() ? "已下发" : "待下发");

                        benNumAndSizeMap.put(beadNum, json);
                    } else if (sizeAndMarkerMap != null) {
                        Map<String, Object> sizeMap = (Map<String, Object>) sizeAndMarkerObj;

                        //套装标识需要报所有的尺码拿出来，将套装标识货号拼接
                        Map<String, Object> hashMap = new HashMap<>();
                        sizeMap.forEach((key1, entryValue) -> {
                            hashMap.put(key1 + prop.getSuit(), entryValue);
                        });
                        sizeAndMarkerMap.putAll(hashMap);

                        benNumAndSizeMap.put(beadNum, sizeAndMarkerMap);
                    }

                }
            }
        }

        //返回
        return benNumAndSizeMap.values().stream().toList();
    }


    /**
     * 获取头部信息
     *
     * @param oldArticleNo
     * @return
     */
    private Map<String, Object> buildHeaderInfo(String oldArticleNo, String modelId) {
        List<ModelBomViewDto> modelBomPartCodeList = modelBomService.queryBomPartCodeList(ModelBomQueryDto.builder().articleNo(oldArticleNo).modelId(modelId).build());
        if (CollUtil.isEmpty(modelBomPartCodeList)) {
            throw new ServiceException("没有找到对应的Bom信息:" + oldArticleNo);
        }
        Map<String, ModelBomViewDto> bomMap = modelBomPartCodeList.stream().collect(Collectors.toMap(ModelBomViewDto::getPartCode, Function.identity(), (k1, k2) -> k2));
        Map<String, Object> partCodeInfoMap = new HashMap<>();
        bomMap.forEach((k, v) -> {
            Map<String, Object> node = new HashMap<>();
            node.put("materialCode", v.getMaterialCode());
            node.put("materialName", v.getMaterialName());
            node.put("itemValue", v.getMaterialColor());
            node.put("userPart", v.getUsedPart());
            node.put("partCode", v.getPartCode());
            node.put("escmPartCode", v.getEscmPartCode());
            //单件用量
            node.put("procureUse", v.getOneAmountUsed() == null ? null : String.valueOf(v.getOneAmountUsed()));
            //采购开发用量
            node.put("batchAmountUsed", v.getBatchAmountUsed() == null ? null : String.valueOf(v.getBatchAmountUsed()));
            node.put("unit", CommonStringUtils.defaultString(v.getUnit()));
            //幅宽
            node.put("width", v.getWidth());
            //克重
            node.put("weight", v.getWeight());
            //齐套按钮
            node.put("kittingSettingStatus", v.getKittingSettingStatus() != null && v.getKittingSettingStatus());
            partCodeInfoMap.put(k, node);
        });
        return partCodeInfoMap;
    }

    /**
     * @param partCode
     * @param alreadyMeasureMap
     * @param articleNoSizeTotalMap
     * @param allBatchIds
     * @param resultSizeList
     * @param jointId               批次id 或裁剪指令单id
     * @param oldArticleNo
     * @param dataSource
     * @param header
     * @param partCodeGroup
     * @param markerProp
     * @return
     */
    private List<Map<String, Object>> buildFootDataSource(String partCode, Map<String, Integer> alreadyMeasureMap, Map<String, Long> articleNoSizeTotalMap,
                                                          List<String> allBatchIds, List<String> resultSizeList, String jointId, String oldArticleNo,
                                                          List<Map<String, Object>> dataSource, JSONObject header, LinkedHashMap<String, List<MarkerProp>> partCodeGroup, MarkerProp markerProp) {

        //其他裁次已排的
        List<String> otherBatchIds = new ArrayList<>();
        if (CollUtil.isNotEmpty(allBatchIds) && StrUtil.isNotBlank(jointId)) {
            otherBatchIds.addAll(allBatchIds.subList(0, allBatchIds.indexOf(jointId)));
        }

        Map<String, Object> nodeMap = new HashMap<>();
        nodeMap.put("title", "排版合计");
        Map<String, Object> buttMap = new HashMap<>();
        buttMap.put("title", "多排合计");

        AtomicReference<Integer> allOrderNum = new AtomicReference<>(0);
        AtomicReference<Integer> allYpNum = new AtomicReference<>(0);

        if (markerProp.getSeparateStatus()) {
            separateStatusProcessData(partCode, alreadyMeasureMap, articleNoSizeTotalMap, resultSizeList, jointId,
                    dataSource, header, partCodeGroup, markerProp, otherBatchIds, allOrderNum, allYpNum, nodeMap, buttMap);

        } else {
            falseProcessData(partCode, alreadyMeasureMap, articleNoSizeTotalMap, resultSizeList, jointId,
                    dataSource, header, markerProp, otherBatchIds, allOrderNum, allYpNum, nodeMap, buttMap);
        }


        List<Map<String, Object>> footList = new ArrayList<>();
        footList.add(nodeMap);
        footList.add(buttMap);
        return footList;
    }

    private static void falseProcessData(String partCode, Map<String, Integer> alreadyMeasureMap, Map<String, Long> articleNoSizeTotalMap,
                                         List<String> resultSizeList, String jointId, List<Map<String, Object>> dataSource,
                                         JSONObject header, MarkerProp markerProp, List<String> otherBatchIds, AtomicReference<Integer> allOrderNum,
                                         AtomicReference<Integer> allYpNum, Map<String, Object> nodeMap, Map<String, Object> buttMap) {
        resultSizeList.forEach(i -> {
            //已排数量(yp)=层数*配比数量
            String key = markerProp.getArticleNo() + "," + partCode + "," + i;
            if (StrUtil.isNotBlank(jointId)) {
                //这里的 jointId可以是批次id，也可以裁剪指令单id
                key = jointId + "," + key;
            }
            Integer yp = alreadyMeasureMap.getOrDefault(key, 0);
            key = markerProp.getOldArticleNo() + "," + i;
            long allOrder = articleNoSizeTotalMap.getOrDefault(key, 0L);

            if (allOrder == 0) {
                //同安特殊逻辑(合裁需要拆分货号查询对应的数量)
                List<String> articleNoList = Arrays.stream(markerProp.getArticleNo().split("/")).toList();

            }

            //订单总数(order)=每个尺码的订单总数-其他裁次已排的数量
            Integer order = (int) allOrder;
            if (CollUtil.isNotEmpty(otherBatchIds)) {
                for (String k : otherBatchIds) {
                    String otherKey = k + "," + markerProp.getArticleNo() + "," + partCode + "," + i;
                    Integer otherYp = alreadyMeasureMap.getOrDefault(otherKey, 0);
                    order = order - otherYp;
                }
            }

            //如果是同安业务，订单总数为0时，不显示(这里可以直接将下面赋值放进来的，为了不影响长汀就先这样吧)
            if (order <= 0 && StrUtil.isNotBlank(markerProp.getProductInstructCropId())){
                return;
            }
            //算总数量
            allOrderNum.set(allOrderNum.get() + order);
            allYpNum.set(allYpNum.get() + yp);
            Map<String, Object> map = new HashMap<>();
            map.put("yp", yp);
            map.put("order", order);
            nodeMap.put(i, map);
            //多排合计=订单总数-已排数量 2023-10-09改成 已排数量 - 订单总数
            buttMap.put(i, yp - order);
        });
        //总数量合计和用布量合计
        nodeMap.put("sumTitle", "总数量合计:");
        Map<String, Object> tmpMap = new HashMap<>();
        tmpMap.put("order", allOrderNum);
        tmpMap.put("yp", allYpNum);
        nodeMap.put("clothUsage", tmpMap);
        //总用布量合计
        buttMap.put("sumTitle", "用布量合计:");
        if (CollUtil.isNotEmpty(dataSource)) {
            BigDecimal sum = new BigDecimal(0);
            int storey = 0;
            for (Map<String, Object> stringObjectMap : dataSource) {
                Object clothUsageObj = stringObjectMap.get("clothUsage");
                if (Objects.nonNull(clothUsageObj) && StrUtil.isNotBlank(clothUsageObj.toString())) {
                    sum = sum.add(new BigDecimal(String.valueOf(clothUsageObj)));
                }

                //层数合计
                Object storeyObj = stringObjectMap.get("storey");
                if (Objects.nonNull(storeyObj) && StrUtil.isNotBlank(storeyObj.toString())) {
                    storey = storey + Integer.parseInt(storeyObj.toString());
                }
            }
            //排版层数
            nodeMap.put("storey", storey);
            //多排用量
            buttMap.put("clothUsage", String.valueOf(sum));
            if (allYpNum.get() > 0) {
                header.set("realityUse", sum.divide(new BigDecimal(String.valueOf(allYpNum)), RoundingMode.UP).divide(new BigDecimal("0.9144"), 4, RoundingMode.UP));
            }
        }
    }

    private static void separateStatusProcessData(String partCode, Map<String, Integer> alreadyMeasureMap, Map<String, Long> articleNoSizeTotalMap,
                                                  List<String> resultSizeList, String jointId, List<Map<String, Object>> dataSource,
                                                  JSONObject header, LinkedHashMap<String, List<MarkerProp>> partCodeGroup,
                                                  MarkerProp markerProp, List<String> otherBatchIds, AtomicReference<Integer> allOrderNum,
                                                  AtomicReference<Integer> allYpNum, Map<String, Object> nodeMap, Map<String, Object> buttMap) {
        List<MarkerProp> markerProps = partCodeGroup.get(markerProp.getPartCode());

        for (MarkerProp prop : markerProps) {

            resultSizeList.forEach(i -> {
                //已排数量(yp)=层数*配比数量
                String key = prop.getArticleNo() + "," + partCode + "," + i;
                //
                if (StrUtil.isNotBlank(jointId)) {
                    //这里的 jointId可以是批次id，也可以裁剪指令单id
                    key = jointId + "," + key;
                }
                Integer yp = alreadyMeasureMap.getOrDefault(key, 0);
                key = prop.getOldArticleNo() + "," + i;
                long allOrder = articleNoSizeTotalMap.getOrDefault(key, 0L);
                //订单总数(order)=每个尺码的订单总数-其他裁次已排的数量
                Integer order = (int) allOrder;
                if (CollUtil.isNotEmpty(otherBatchIds)) {
                    for (String k : otherBatchIds) {
                        String otherKey = k + "," + prop.getArticleNo() + "," + partCode + "," + i;
                        Integer otherYp = alreadyMeasureMap.getOrDefault(otherKey, 0);
                        order = order - otherYp;
                    }
                }
                //算总数量
                allOrderNum.set(allOrderNum.get() + order);
                allYpNum.set(allYpNum.get() + yp);
                Map<String, Object> map = new HashMap<>();
                map.put("yp", yp);
                map.put("order", order);
                nodeMap.put(i + prop.getSuit(), map);
                //多排合计=订单总数-已排数量 2023-10-09改成 已排数量 - 订单总数
                buttMap.put(i + prop.getSuit(), yp - order);
            });

            if (CollUtil.isNotEmpty(dataSource)) {
                BigDecimal sum = new BigDecimal(0);
                int storey = 0;
                for (Map<String, Object> stringObjectMap : dataSource) {
                    //总用量合计
                    Object clothUsageObj = stringObjectMap.get("clothUsage");
                    if (Objects.nonNull(clothUsageObj) && StrUtil.isNotBlank(clothUsageObj.toString())) {
                        sum = sum.add(new BigDecimal(String.valueOf(clothUsageObj)));
                    }
                    //层数合计
                    Object storeyObj = stringObjectMap.get("storey");
                    if (Objects.nonNull(storeyObj) && StrUtil.isNotBlank(storeyObj.toString())) {
                        storey = storey + Integer.parseInt(storeyObj.toString());
                    }
                }

                //排版层数
                nodeMap.put("storey", storey);
                //用量
                buttMap.put("clothUsage", String.valueOf(sum));
                if (allYpNum.get() > 0) {
                    header.set("realityUse", sum.divide(new BigDecimal(String.valueOf(allYpNum)), RoundingMode.UP).divide(new BigDecimal("0.9144"), 4, RoundingMode.UP));
                }
            }
        }
        //总数量合计和用布量合计
        nodeMap.put("sumTitle", "总数量合计:");
        Map<String, Object> tmpMap = new HashMap<>();
        tmpMap.put("order", allOrderNum);
        tmpMap.put("yp", allYpNum);
        nodeMap.put("clothUsage", tmpMap);
    }


    /**
     * 查询款式套装数据
     *
     * @param articleNo
     * @param styleId
     * @return
     */
    private JSONArray getTableSuitPartCodeJson(String articleNo, String styleId,Boolean colStatus) {

        List<String> articleNoList = Arrays.stream(articleNo.split("/")).toList();

        JSONArray returnArray = new JSONArray();
        List<ModelColourGroup> colourGroups = colourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(styleId).oldArticleNoList(articleNoList).build());
        if (CollUtil.isEmpty(colourGroups)) {
            throw new ServiceException("没有套装货号,请排查原因");
        }

        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(styleId).oldArticleNoList(articleNoList).build());
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(styleId).idList(modelBomItems.stream().map(ModelBomItem::getModelBomId).distinct().collect(Collectors.toList())).build());
        // 先定义一个 Map 来保存每个 suit 对应的 filteredPartCodeArray
        Map<String, JSONArray> suitOptionsMap = new HashMap<>();
        // 每个 suit 对应不同的 options
        colourGroups.forEach(f -> {
            String currentSuit = f.getSuit(); // 如 T1、T2

            // 过滤当前 suit 对应的 bom 数据
            List<ModelBom> filteredBoms = modelBomList.stream()
                    .filter(bom -> Objects.equals(bom.getSuitType(), currentSuit))
                    .toList();

            // 构造当前 suit 对应的 partCodeArray
            JSONArray filteredPartCodeArray = new JSONArray();
            filteredBoms.stream()
                    .map(ModelBom::getPartCode)
                    .filter(StrUtil::isNotBlank)
                    .sorted()
                    .distinct()
                    .forEach(m -> {
                        JSONObject jsonObject = new JSONObject();
                        jsonObject.set("code", m);
                        jsonObject.set("name", m);
                        filteredPartCodeArray.add(jsonObject);
                    });
            suitOptionsMap.put(currentSuit, filteredPartCodeArray);
        });


        colourGroups.forEach(f -> {
            String currentSuit = f.getSuit();
            // 构造 fieldProps（每个 suit 独立）
            JSONObject fieldProps = new JSONObject();
            JSONArray options = suitOptionsMap.get(currentSuit); // 取出当前 suit 的数据
            fieldProps.set("options", options != null ? options : new JSONArray());

            JSONObject jsonObject = new JSONObject();
            if (StrUtil.isNotBlank(f.getSuit())) {
                jsonObject.set("title", f.getSuit());
            } else {
                jsonObject.set("title", "主身");
            }

            if (StrUtil.isNotBlank(f.getSuit())) {
                jsonObject.set("dataIndex", "partCode" + f.getSuit());
            } else {
                jsonObject.set("dataIndex", "indexPartCode");
            }
            jsonObject.set("valueType", "select");
            if (colStatus){
                jsonObject.set("col", 6);
            }
            jsonObject.set("initialValue", f.getIndexPartCode());
            jsonObject.set("fieldProps", fieldProps);

            returnArray.add(jsonObject);

        });
        return returnArray;
    }



    private boolean isProductionControlStatus() {
        String userId = LoginHelper.getUserId();
        List<AccountUserRoleViewDto> roleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().userId(userId).build());
        boolean productionControlStatus = roleViewDtos.stream().anyMatch(f -> f.getRoleName() != null && f.getRoleName().contains("生管"));
        return productionControlStatus;
    }


    /**
     * 获取用量
     * @param markerPropBed
     * @param unit
     * @param weight
     * @param cropLoss
     * @return
     */
    private static BigDecimal getClothUsageBigDecimal(MarkerPropBed markerPropBed, String unit, String weight,BigDecimal cropLoss) {
        BigDecimal clothUsage = new BigDecimal(markerPropBed.getStorey()).multiply(markerPropBed.getMarkerPropLength());

        if (cropLoss != null && cropLoss.compareTo(BigDecimal.ZERO) != 0){
            clothUsage = clothUsage.multiply(cropLoss);
        }

        if (StrUtil.isNotBlank(unit)) {
            if ("M".equals(unit)) {
                //(马克长*层数)
//                            clothUsage = new BigDecimal(markerPropBed.getStorey()).multiply(markerPropBed.getMarkerPropLength());
            } else if ("Y".equals(unit)) {
                clothUsage = clothUsage.divide(new BigDecimal("0.9144"), 3, RoundingMode.HALF_UP);
            } else if ("KG".equals(unit)) {
                //(马克长 * 层数 * 实际幅宽 * 克重 / 1000)
                //幅宽
                if (markerPropBed.getActualWidth() != null) {
                    clothUsage = clothUsage.multiply(markerPropBed.getActualWidth());
                }
                //克重
                if (StrUtil.isNotBlank(weight)) {
//                    clothUsage = clothUsage.multiply(new BigDecimal(weight).divide(new BigDecimal("1000")));
                    clothUsage = clothUsage.multiply(new BigDecimal(weight));
                }
            }
        }
        return clothUsage;
    }

}
