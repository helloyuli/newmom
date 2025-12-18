package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.dto.query.DataMergingRuleCountryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedAddDto;
import com.cnatii.mom.common.product.dto.add.MarkerPropBedNumAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.service.MarkerPropImportService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.service.OrderDetailsService;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerPropExportVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiMarkerPropItemExportVo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架配比主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Slf4j
@Service
@Transactional(rollbackFor = Exception.class)
public class MarkerPropImplServiceImpl implements MarkerPropImportService {

    private final MarkerPropBiz biz;
    private final MarkerPropBedBiz bedBiz;
    private final MarkerPropBedNumBiz bedNumBiz;
    private final MarkerPropBatchBiz markerPropBatchBiz;
    private final OrderBiz orderBiz;
    private final OrderDetailsService orderDetailsService;
    private final ModelSizeBiz modelSizeBiz;
    private final ModelColourGroupBiz modelColourGroupBiz;
    private final ModelColourGroupService modelColourGroupService;
    private final ModelBomBiz modelBomBiz;

    private final ModelBomItemBiz modelBomItemBiz;
    private final ModelBiz modelBiz;

    @Resource
    private  AccountRoleClient accountRoleClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Resource
    private MessageClient messageClient;

    @Autowired
    public MarkerPropImplServiceImpl(MarkerPropBiz biz,
                                     MarkerPropBedBiz bedBiz,
                                     MarkerPropBedNumBiz bedNumBiz,
                                     MarkerPropBatchBiz markerPropBatchBiz, OrderBiz orderBiz, OrderDetailsService orderDetailsService,
                                     ModelColourGroupBiz modelColourGroupBiz,
                                     ModelBomBiz modelBomBiz,
                                     ModelSizeBiz modelSizeBiz, ModelColourGroupService modelColourGroupService, ModelBomItemBiz modelBomItemBiz, ModelBiz modelBiz) {
        this.biz = biz;
        this.bedBiz = bedBiz;
        this.bedNumBiz = bedNumBiz;
        this.markerPropBatchBiz = markerPropBatchBiz;
        this.orderBiz = orderBiz;
        this.orderDetailsService = orderDetailsService;
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelBomBiz = modelBomBiz;
        this.modelSizeBiz = modelSizeBiz;
        this.modelColourGroupService = modelColourGroupService;
        this.modelBomItemBiz = modelBomItemBiz;
        this.modelBiz = modelBiz;
    }




    /**
     * ET 唛架批量导入接口
     *
     * @param file
     * @param batchId
     * @param styleId
     */
    @Override
    public void etImportMarker(MultipartFile file, String batchId, String styleId,String articleNo) {

        //导入初始化数据
        List<EasyPoiMarkerPropExportVo> importMarkerPropList = new ArrayList<>();
        List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList = new ArrayList<>();
        markerInit(file, importMarkerPropList, importMarkerPropItemList);

        //款式数据组装处理
        List<String> sizeNameList = new ArrayList<>();
        List<String> allEscmPartCode = new ArrayList<>();
        modelDataInit(styleId, importMarkerPropItemList, Collections.singletonList(articleNo), sizeNameList, allEscmPartCode,null);

        //过滤掉没有对应escmPartCode的数据(唛架多余的布种)
        importMarkerPropList = importMarkerPropList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

        //获取所有的订单尺码数量
        Map<String, Map<String, Long>> allOrderDetailsArticleNoGroup = getAllOrderMeasureAndNumber(batchId, styleId, Collections.singletonList(articleNo));

        //获取已导入的部位 ---> 历史导入数据
        Map<String, Set<String>> historyArticleNoAndMergePartCodeGroup = new HashMap<>();
        Map<String, Map<String, List<MarkerPropBedNum>>> historyArticleNoAndPartCodeGroupMap = new HashMap<>();
        markerPropHistoryDataInit(batchId, styleId, Collections.singletonList(articleNo), null,historyArticleNoAndMergePartCodeGroup, historyArticleNoAndPartCodeGroupMap,null,null,null);


        //订单尺码数量
        //对应的订单没这个货号
        Map<String, Long> allMeasuresAndNumberMap = allOrderDetailsArticleNoGroup.get(articleNo);
        if (CollUtil.isEmpty(allMeasuresAndNumberMap)) {
            throw new ServiceException("当前货号没订单数据");
        }
        //唛架校验
        Set<String> historyCheckMergePartCodeList = historyArticleNoAndMergePartCodeGroup.get(articleNo);
        //计算当前所有已存在批次的数量列表
        Map<String, List<MarkerPropBedNum>> historyPartCodeAndBedNumMap = historyArticleNoAndPartCodeGroupMap.get(articleNo);

        List<EasyPoiMarkerPropExportVo> markerPropExportVos = new ArrayList<>();

        //导入唛架数据处理计算层数
        importPartMarkerHandle(importMarkerPropList, articleNo, allMeasuresAndNumberMap, historyCheckMergePartCodeList, historyPartCodeAndBedNumMap, markerPropExportVos);

        //唛架新增处理
        markerAddHandle(batchId, styleId, articleNo, markerPropExportVos);

        //唛架创建:XX款唛架已创建，请创建工作指令单 （接收人:销售订单创建人+角色为生管专员的员工。  接收方式:智行安踏+邮件）
        //款式
        Model model = modelBiz.queryById(styleId);
        //接收消息
        String content = model.getModelCode() + ",款唛架已创建，请创建工作指令单";
        List<String> roleList = List.of(RoleEnum.SGZY.getName());
        String topic = "唛架创建";

        //唛架导入推送
        markerImportPush(batchId, styleId, content, roleList, topic);
    }




    /**
     * ET  唛架更新（针对非A）
     * @param file
     * @param batchId
     * @param styleId
     */
    @Override
    public void importReplaceMarker(MultipartFile file, String batchId, String styleId,String articleNo) {

        //导入初始化数据
        List<EasyPoiMarkerPropExportVo> importMarkerPropList = new ArrayList<>();
        List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList = new ArrayList<>();
        markerInit(file, importMarkerPropList, importMarkerPropItemList);

        //款式数据组装处理

        List<String> sizeNameList = new ArrayList<>();
        List<String> allEscmPartCode = new ArrayList<>();
        modelDataInit(styleId, importMarkerPropItemList, Collections.singletonList(articleNo), sizeNameList, allEscmPartCode,null);

        //过滤掉没有对应escmPartCode的数据(唛架多余的布种)
        importMarkerPropList = importMarkerPropList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

        //获取所有的订单尺码数量
        Map<String, Map<String, Long>> allOrderDetailsArticleNoGroup = getAllOrderMeasureAndNumber(batchId, styleId, Collections.singletonList(articleNo));

        //删除的唛架数量
        List<String> allDelMarkerPropBedNumIdList = new ArrayList<>();
        //删除的唛架床次
        List<String> allDelPropBedIdList = new ArrayList<>();

        //获取已导入的部位 ---> 历史导入数据
        Map<String, List<MarkerProp>> markerPropArticleNoGroup = new HashMap<>();
        Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap = new HashMap<>();
        markerPropHistoryDataInit(batchId, styleId, Collections.singletonList(articleNo),markerPropArticleNoGroup, null, null,null,markerPropBedNumPropIdGroupMap,null);


        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(styleId).build());



        //按照布种分组
        Map<String, List<EasyPoiMarkerPropExportVo>> partCodeGroupMarker = importMarkerPropList.stream().collect(Collectors.groupingBy(EasyPoiMarkerPropExportVo::getMergePartCode));
        //订单尺码数量，对应的订单没这个货号
        Map<String, Long> allMeasuresAndNumberMap = allOrderDetailsArticleNoGroup.get(articleNo);
        if (CollUtil.isEmpty(allMeasuresAndNumberMap)) {
            throw new ServiceException("当前货号没订单数据");
        }
        //已经保存过的数据
        List<MarkerProp> markerPropList = markerPropArticleNoGroup.get(articleNo);
        if (markerPropList == null){
            throw new ServiceException("当前货号非A没可更新唛架");
        }
        //唛架更新前,先默认把历史唛架更新状态更新为初始状态，不然历史数据存在会引起一系列的问题
        markerPropList.forEach(f -> f.setMarkerUpdateStatus(Boolean.FALSE));
        biz.updateBatchById(markerPropList);

        //非A布种
        HashMap<String, HashSet<String>> articleNoAndPartCodeListMap = new HashMap<>();

        //A布种货号通知
        HashMap<String, HashSet<String>> indexArticleNoAndPartCodeListMap = new HashMap<>();

        //遍历唛架处理是否删除或者新增床次
        for (MarkerProp markerProp : markerPropList) {
            //唛架更新处理
            boolean updateMarker = markerUpdateHandle(styleId, allDelMarkerPropBedNumIdList, allDelPropBedIdList,
                    markerPropBedNumPropIdGroupMap, articleNo,
                    partCodeGroupMarker, allMeasuresAndNumberMap, markerProp);

            //更新唛架(提示语)
            if (updateMarker){
                String partCodeKey = markerProp.getPartCode() + (StrUtil.isBlank(markerProp.getPartCodeMemo()) ? "" : markerProp.getPartCodeMemo());

                if (markerProp.getPartCode().equals(articleNoIndexPartCode.getOrDefault(markerProp.getArticleNo(),PartCodeStatus.INDEX.getValue()))){
                    HashSet<String> partCodeList = indexArticleNoAndPartCodeListMap.get(markerProp.getArticleNo());
                    if (partCodeList != null){
                        partCodeList.add(partCodeKey);
                    }else {
                        partCodeList = new HashSet<>();
                        partCodeList.add(partCodeKey);
                    }
                    indexArticleNoAndPartCodeListMap.put(markerProp.getArticleNo(), partCodeList);

                }else {
                    //更新用量(提示语)
                    HashSet<String> partCodeList = articleNoAndPartCodeListMap.get(markerProp.getPartCode());
                    if (partCodeList != null){
                        partCodeList.add(partCodeKey);
                    }else {
                        partCodeList = new HashSet<>();
                        partCodeList.add(partCodeKey);
                    }
                    articleNoAndPartCodeListMap.put(markerProp.getArticleNo(), partCodeList);
                }
            }



        }



        //用量更新：XX款XX货号XX布种用量已更新，请及时更新用量并重新生成领料单.接收人:销售订单创建人+角色为生管专员的员工+裁剪组长。  接收方式:智行安踏+邮件
        //款式
        Model model = modelBiz.queryById(styleId);

        //接收消息
        //非A布种唛架更新
        if (CollUtil.isNotEmpty(articleNoAndPartCodeListMap)){
            String content = model.getModelCode()+"款" + JSON.toJSONString(articleNoAndPartCodeListMap) + "布种唛架已更新，请及时更新工作指令单/裁剪计划信息。";
            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName()), "更新唛架");
        }
        //A布种更新唛架提示
        if (CollUtil.isNotEmpty(indexArticleNoAndPartCodeListMap)){
            String content = model.getModelCode()+"款" + JSON.toJSONString(indexArticleNoAndPartCodeListMap) + "布种唛架已更新，请确认是否删除工作指令单/裁剪计划信息，重新生成工作指令单/裁剪计划信息";
            markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName()), "更新唛架");
        }
    }


    /**
     * ET  校验唛架导入
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    @Override
    public List<String> checkImportMarker(MultipartFile file, String batchId, String styleId,String articleNo) {
        //导入初始化数据
        List<EasyPoiMarkerPropExportVo> importMarkerPropList = new ArrayList<>();
        List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList = new ArrayList<>();
        markerInit(file, importMarkerPropList, importMarkerPropItemList);

        //款式数据组装处理
        List<String> sizeNameList = new ArrayList<>();
        List<String> allEscmPartCode = new ArrayList<>();
        Map<String, List<String>> articleNoPartCodeListMap = new HashMap<>();
        modelDataInit(styleId, importMarkerPropItemList, Collections.singletonList(articleNo), sizeNameList, allEscmPartCode,articleNoPartCodeListMap);

        //获取所有的订单尺码数量
        Map<String, Map<String, Long>> allOrderDetailsArticleNoGroup = getAllOrderMeasureAndNumber(batchId, styleId, Collections.singletonList(articleNo));

        //获取已导入的部位 ---> 历史导入数据
        Map<String, List<MarkerProp>> markerPropArticleNoGroup = new HashMap<>();
        Map<String, Map<String, List<MarkerPropBedNum>>> historyArticleNoAndPartCodeBedGroupMap = new HashMap<>();
        Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap = new HashMap<>();
        markerPropHistoryDataInit(batchId, styleId, Collections.singletonList(articleNo),markerPropArticleNoGroup, null, historyArticleNoAndPartCodeBedGroupMap,PartCodeStatus.INDEX.getValue(),markerPropBedNumPropIdGroupMap,null);


        //过滤掉没有对应escmPartCode的数据(唛架多余的布种)
        importMarkerPropList = importMarkerPropList.stream().filter(i -> allEscmPartCode.contains(i.getPartCode())).toList();

        //获得货号与对应的数据
        List<String> errorMsg = new ArrayList<>();

        //根据货号得到导入的部位
        List<String> importPartCode = importMarkerPropList.stream().map(EasyPoiMarkerPropExportVo::getPartCode).toList();

        //处理布种比对
        //获取导入文件中已有的部件代码
        if (CollUtil.isNotEmpty(articleNoPartCodeListMap) && articleNoPartCodeListMap.containsKey(articleNo)) {
            List<String> tmpModelPartCodeList = articleNoPartCodeListMap.get(articleNo);
            List<String> list = tmpModelPartCodeList.stream().filter(i -> StrUtil.isNotBlank(i) && !importPartCode.contains(i)).toList();
            if (CollUtil.isNotEmpty(list)) {
                errorMsg.add("货号: " + articleNo + "的部位:" + list.stream().filter(StrUtil::isNotBlank).toList() + " 没有导入唛架");
            }
        }

        //获取这个货号下所有的尺码
        List<String> allMeasureSize = importMarkerPropList
                .stream().flatMap(i -> i.getSizeMarkers().stream()).map(EasyPoiMarkerPropItemExportVo::getMeasures).distinct().toList();
        //根据货号得到当前导入的尺码
        Map<String, Long> tmpAllMeasureMap = null;
        Map<String, Long> tmpAlreadyMeasureMap = null;
        if (CollUtil.isNotEmpty(allOrderDetailsArticleNoGroup) && allOrderDetailsArticleNoGroup.containsKey(articleNo)) {
            tmpAllMeasureMap = allOrderDetailsArticleNoGroup.get(articleNo);
        }

        if (CollUtil.isNotEmpty(historyArticleNoAndPartCodeBedGroupMap) && historyArticleNoAndPartCodeBedGroupMap.containsKey(articleNo)) {
            Map<String, List<MarkerPropBedNum>> partTmpMarkerPropBedNum = historyArticleNoAndPartCodeBedGroupMap.get(articleNo);
            if(partTmpMarkerPropBedNum != null){
                tmpAlreadyMeasureMap = partTmpMarkerPropBedNum.values()
                        .stream().flatMap(Collection::stream)
                        .collect(Collectors.groupingBy(MarkerPropBedNum::getMeasures, Collectors.summingLong(MarkerPropBedNum::getQuality)));;
            }
        }

        //遍历处理尺码比对
        if (CollUtil.isNotEmpty(tmpAllMeasureMap)) {
            Map<String, Long> finalTmpAlreadyMeasureMap = tmpAlreadyMeasureMap;
            //获取当前唛架所有的尺码
            Set<String> resultKeys = null;
            if (CollUtil.isNotEmpty(finalTmpAlreadyMeasureMap)) {
                resultKeys = tmpAllMeasureMap.entrySet().stream()
                        .filter(entry -> !finalTmpAlreadyMeasureMap.containsKey(entry.getKey()) ||
                                !Objects.equals(finalTmpAlreadyMeasureMap.get(entry.getKey()), entry.getValue()))
                        .map(Map.Entry::getKey).collect(Collectors.toSet());
            }else {
                resultKeys = tmpAllMeasureMap.keySet();
            }
            //获取没有导入的尺码并返回错误信息
            List<String> notImportMeasure = resultKeys.stream().filter(i -> !allMeasureSize.contains(i)).toList();
            if (CollUtil.isNotEmpty(notImportMeasure)) {
                errorMsg.add("货号:" + articleNo + " 尺码:" + StrUtil.join(",",notImportMeasure) + " 没有导入唛架");
            }
        }
        return CollUtil.isEmpty(errorMsg) ? Collections.singletonList("校验正常") : errorMsg;
    }

    /**
     * ET  唛架批量导入更新接口
     * @param file
     * @param batchId
     * @param styleId
     */
    @Override
    public void importUpdateMarker(MultipartFile file, String batchId, String styleId,String articleNo) {
        //导入初始化数据
        List<EasyPoiMarkerPropExportVo> importMarkerPropList = new ArrayList<>();
        List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList = new ArrayList<>();
        markerInit(file, importMarkerPropList, importMarkerPropItemList);

        //款式数据组装处理
        List<String> sizeNameList = new ArrayList<>();
        List<String> allEscmPartCode = new ArrayList<>();
        modelDataInit(styleId, importMarkerPropItemList, Collections.singletonList(articleNo), sizeNameList, allEscmPartCode,null);

        //获取已导入的部位 ---> 历史导入数据
        Map<String, List<MarkerProp>> markerPropArticleNoGroup = new HashMap<>();
        Map<String, Map<String, List<MarkerPropBedNum>>> historyArticleNoAndPartCodeGroupMap = new HashMap<>();
        Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap = new HashMap<>();
        Map<String, MarkerPropBed> markerPropBedIdMap = new HashMap<>();
        markerPropHistoryDataInit(batchId, styleId, Collections.singletonList(articleNo), markerPropArticleNoGroup, null, historyArticleNoAndPartCodeGroupMap, PartCodeStatus.INDEX.getValue(), markerPropBedNumPropIdGroupMap, markerPropBedIdMap);


        List<MarkerPropBed> markerPropBedBatchUpdate = new ArrayList<>();
        //将对应的布种分组组合到一起 当前货号的布种数据( ABC: List)
        Map<String, List<EasyPoiMarkerPropExportVo>> partCodeKeyGroup = importMarkerPropList.stream().collect(Collectors.groupingBy(EasyPoiMarkerPropExportVo::getMergePartCode));
        //已经保存过的数据
        List<MarkerProp> markerPropList = markerPropArticleNoGroup.get(articleNo);
        if (CollUtil.isEmpty(markerPropList)) {
            throw new ServiceException("当前货号没可更新唛架");
        }


        //更新用量对应的唛架
        HashMap<String, HashSet<String>> articleNoAndPartCodeListMap = new HashMap<>();

        for (MarkerProp markerProp : markerPropList) {

            //组装key值，看看是否需要更新
            String partCodeKey = markerProp.getPartCode() + (StrUtil.isBlank(markerProp.getPartCodeMemo()) ? "" : markerProp.getPartCodeMemo());

            List<EasyPoiMarkerPropExportVo> poiMarkerProps = partCodeKeyGroup.get(partCodeKey);

            //没有则不处理
            if (CollUtil.isEmpty(poiMarkerProps)) {
                continue;
            }

            //获取唛架下面床次数量
            List<MarkerPropBedNum> propBedNumList = markerPropBedNumPropIdGroupMap.get(markerProp.getId());
            //将床次数量按照床次分组
            Map<String, List<MarkerPropBedNum>> markerPropBedNumpropBedGroupMap = propBedNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropBedId));

            //反向处理map数据（使用尺码定位对应的床次是那个）
            HashMap<String, String> measuresKeyAndBedIdMap = new HashMap<>(markerPropBedNumpropBedGroupMap.size());
            markerPropBedNumpropBedGroupMap.forEach((propBedId, markerPropBedNums) -> {
                String measuresKey = markerPropBedNums.stream().map(MarkerPropBedNum::getMeasures).sorted().collect(Collectors.joining());
                measuresKeyAndBedIdMap.put(measuresKey, propBedId);
            });


            for (EasyPoiMarkerPropExportVo poiMarkerProp : poiMarkerProps) {
                //通过尺码查询床次id
                String measuresKey = poiMarkerProp.getSizeMarkers().stream().map(EasyPoiMarkerPropItemExportVo::getMeasures).sorted().collect(Collectors.joining());
                String bedId = measuresKeyAndBedIdMap.get(measuresKey);
                MarkerPropBed propBed = markerPropBedIdMap.get(bedId);

                if (ObjectUtil.isNotEmpty(propBed)) {
                    MarkerPropBed markerPropBed = MarkerPropBed.builder().build();

                    //历史数据
                    markerPropBed.setHistoryMarkerLength(propBed.getMarkerLength());
                    markerPropBed.setHistoryClothUsage(propBed.getClothUsage());
                    //id
                    markerPropBed.setId(bedId);
                    //唛架长度
                    markerPropBed.setMarkerLength(poiMarkerProp.getMarkerLength());
                    //用布量
                    markerPropBed.setClothUsage(poiMarkerProp.getMarkerLength().multiply(BigDecimal.valueOf(propBed.getStorey())));
                    //批量更新
                    markerPropBedBatchUpdate.add(markerPropBed);
                }
            }


            //更新用量(提示语)
            HashSet<String> partCodeList = articleNoAndPartCodeListMap.get(markerProp.getPartCode());
            if (partCodeList != null){
                partCodeList.add(partCodeKey);
            }else {
                partCodeList = new HashSet<>();
                partCodeList.add(partCodeKey);
            }
            articleNoAndPartCodeListMap.put(markerProp.getPartCode(), partCodeList);

        }


        if (CollUtil.isNotEmpty(markerPropBedBatchUpdate)) {
            //批量更新数据
            bedBiz.updateBatchById(markerPropBedBatchUpdate);
        }



        //用量更新：XX款XX货号XX布种用量已更新，请及时更新用量并重新生成领料单.接收人:销售订单创建人+角色为生管专员的员工+裁剪组长。  接收方式:智行安踏+邮件
        //款式
        Model model = modelBiz.queryById(styleId);
        //接收消息
        String content = model.getModelCode()+"款" + JSON.toJSONString(articleNoAndPartCodeListMap) + "布种用量已更新，请及时更新用量.";

        markerImportPush(batchId, styleId, content, List.of(RoleEnum.SGZY.getName(), RoleEnum.CJZZ.getName()), "更新用量");
    }


    /**
     * 推送消息
     * @param content
     * @param roleList
     * @param topic
     */
    @Override
    public void pushMessage( String content, List<String> roleList, String topic ,List<String> userIdList,List<Integer> channelList) {
        List<String> creatorList = new ArrayList<>();

        if (userIdList != null) {
            //防止列表是固定不可add数据的
            creatorList.addAll(userIdList);
        }

        if (roleList != null){
            //查询角色为生管专员、裁剪组长的员工(将订单创建人员带进去过滤一下)
            List<AccountRoleViewDto>  list = accountRoleClient.queryList(AccountRoleQueryDto.builder().nameList(roleList).build());
            if (CollUtil.isNotEmpty(list)){
                List<AccountUserRoleViewDto> userRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().roleIdList(list.stream().map(AccountRoleViewDto::getId).toList()).userIdList(creatorList).build());
                if (CollUtil.isNotEmpty(userRoleViewDtos)){
                    creatorList.addAll(userRoleViewDtos.stream().map(AccountUserRoleViewDto::getUserId).toList());
                }
            }
        }

        //没用户数据返回
        if (CollUtil.isEmpty(creatorList)){
            return;
        }

        //推送员工
        List<String> noticeUser = creatorList.stream().distinct().toList();
        //推送唛架到计划部(智行安踏)
        MessageAddDto messageAddDto = new MessageAddDto();
        messageAddDto.setMsgType(MsgType.NOTICE.getCode());
        messageAddDto.setTopic(topic);
        //消息内容
        messageAddDto.setContent(content);
        messageAddDto.setRecipientList(noticeUser);
        //如果开关打开走正常的钉钉、邮件
        messageAddDto.setChannelList(channelList);
        messageClient.addMessage(messageAddDto);
    }

    /**
     * 获取导入的唛架数据
     *
     * @param file
     * @return
     */
    private void markerInit(MultipartFile file, List<EasyPoiMarkerPropExportVo> importMarkerPropList, List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }


        //导入解析数据
        try {
            ImportParams params = new ImportParams();
            params.setStartSheetIndex(0);
            params.setTitleRows(1);
            params.setHeadRows(1);
            List<EasyPoiMarkerPropExportVo> markerPropList = ExcelImportUtil.importExcel(fileStream, EasyPoiMarkerPropExportVo.class, params);
            importMarkerPropList.addAll(markerPropList);

            params = new ImportParams();
            params.setStartSheetIndex(1);
            List<EasyPoiMarkerPropItemExportVo> markerPropItemList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiMarkerPropItemExportVo.class, params);
            importMarkerPropItemList.addAll(markerPropItemList);

        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }

        if (CollUtil.isEmpty(importMarkerPropList) || CollUtil.isEmpty(importMarkerPropItemList)) {
            throw new ServiceException("床信息、套数信息解析不到数据,请上传正确格式文件");
        }

        //套数信息按照床次分组(解析数据)
        Map<Integer, List<EasyPoiMarkerPropItemExportVo>> bedCodeGroup = importMarkerPropItemList.stream().collect(Collectors.groupingBy(EasyPoiMarkerPropItemExportVo::getBedCode, Collectors.toList()));
        importMarkerPropList.forEach(f -> {

            if (StrUtil.isBlank(f.getMergePartCode())){
                throw new ServiceException("布种物料不能为空");
            }
            //布种重新拆分 J+P+Q
            String[] split = f.getMergePartCode().split("\\+");
            f.setPartCode(split[0]);
            //涉及到合裁需要处理
            f.setPartCodeMemo("");
            if (split.length > 1){
                f.setPartCodeMemo(Arrays.stream(split).skip(1).collect(Collectors.joining()));
            }


            //床次对应关系
            List<EasyPoiMarkerPropItemExportVo> itemExportVos = bedCodeGroup.get(f.getBedCode());
            if (itemExportVos == null) {
                throw new ServiceException("床次" + f.getBedCode() + "没数据");
            }
            f.setSizeMarkers(itemExportVos);

            AtomicInteger sizeSum = new AtomicInteger(0);
            itemExportVos.forEach(f2 -> {
                f2.setMarkerPropNum(Integer.parseInt(f2.getSizeMaker()));
                sizeSum.addAndGet(f2.getMarkerPropNum());
            });

            f.setSizeSum(sizeSum.get());
        });
    }


    /**
     * 款式数据组装处理
     * @param styleId
     * @param importMarkerPropItemList
     * @param articleNoList
     * @param sizeNameList
     * @param allEscmPartCode
     */
    private void modelDataInit(String styleId, List<EasyPoiMarkerPropItemExportVo> importMarkerPropItemList, List<String> articleNoList, List<String> sizeNameList, List<String> allEscmPartCode,Map<String, List<String>> articleNoPartCodeListMap) {

        //款式
        Model model = modelBiz.queryById(styleId);
        if (Objects.isNull(model)){
            throw new ServiceException("款式异常");
        }


        //搜索全部的货号--->没有货号查询全部的货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new ServiceException("当前款式没有货号");
        }
        if(articleNoList != null && articleNoList.size() == 0){
            articleNoList.addAll(modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).distinct().toList());
        }

        // 校验尺码 --> 只需要款式下面的尺码就好
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().eqModelId(styleId).build());
        if (CollUtil.isEmpty(modelSizeList)) {
            throw new ServiceException("未找到该款式对应尺码信息");
        }
        if(sizeNameList != null){
            sizeNameList.addAll(modelSizeList.stream().map(ModelSize::getDataSizeName).toList());
        }

        //校验尺码 --->导入唛架(找出  当前款式不存在的唛架过滤报错)
        List<String> badSize = importMarkerPropItemList.stream().map(EasyPoiMarkerPropItemExportVo::getMeasures).distinct().filter(item -> !sizeNameList.contains(item)).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(badSize)) {
            throw new ServiceException("未找到该款式对应:" + badSize + "尺码信息");
        }


        //对解析的数据进行筛选，只保留bom中存在部位的数据
        //忽略掉不在系统内基础数据的部位代码的数据
        List<ModelBomViewDto> bomViewDtoList = modelBomBiz.selectByArticleNoList(styleId, articleNoList);
        if (CollUtil.isEmpty(bomViewDtoList)) {
            throw new CheckedException("当前导入的款式下，bom为空");
        }
        if(allEscmPartCode != null){
            allEscmPartCode.addAll(bomViewDtoList.stream().map(ModelBomViewDto::getEscmPartCode).filter(StrUtil::isNotBlank).distinct().toList());
        }
        if (articleNoPartCodeListMap != null){
            articleNoPartCodeListMap.putAll(bomViewDtoList.stream().collect(Collectors.groupingBy(ModelBomViewDto::getOldArticleNo, Collectors.mapping(ModelBomViewDto::getPartCode, Collectors.toList()))));
        }

    }


    /**
     * 获取所有的订单尺码数量
     * @param batchId
     * @param styleId
     * @param articleNoList
     * @return
     */
    private Map<String, Map<String, Long>> getAllOrderMeasureAndNumber(String batchId, String styleId, List<String> articleNoList) {
        Map<String, Map<String, Long>> allOrderDetailsArticleNoGroup = new HashMap<>();

        //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        if (CollUtil.isEmpty(ruleCountryViewDtos)) {
            throw new ServiceException("找不到对应的国家信息");
        }
        List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
        if (CollUtil.isEmpty(orders)) {
            throw new ServiceException("找不到对应的国家订单信息");
        }
        List<String> orderIdList = orders.stream().map(Order::getId).toList();


        //计算所有订单数量列表  ----> 根据货号查询对应的货号下面的订单数据
        List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsService.queryByModelIdAndColorList(styleId, articleNoList, orderIdList);
        if (CollUtil.isNotEmpty(orderDetailsViewDtos)) {
            allOrderDetailsArticleNoGroup = orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getArticleNo, Collectors.groupingBy(OrderDetailsViewDto::getMeasures, Collectors.summingLong(OrderDetailsViewDto::getSumNumber))));
        }
        return allOrderDetailsArticleNoGroup;
    }


    /**
     * 获取已导入的部位 ---> 历史导入数据
     * @param batchId
     * @param styleId
     * @param articleNoList
     * @param markerPropArticleNoGroup
     * @param historyArticleNoAndMergePartCodeGroup
     * @param historyArticleNoAndPartCodeBedGroupMap
     */
    private void markerPropHistoryDataInit(String batchId, String styleId, List<String> articleNoList,
                                           Map<String, List<MarkerProp>> markerPropArticleNoGroup,
                                           Map<String, Set<String>> historyArticleNoAndMergePartCodeGroup,
                                           Map<String, Map<String, List<MarkerPropBedNum>>> historyArticleNoAndPartCodeBedGroupMap,
                                           String nePartCode,
                                           Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap,
                                           Map<String, MarkerPropBed> markerPropBedIdMap) {
        List<MarkerProp> historyMarkerProps = biz.queryList(MarkerPropQueryDto.builder()/*.nePartCode(nePartCode)*/.eqBatchId(batchId).eqStyleId(styleId).oldArticleNoList(articleNoList).build());


        //公共方法，如果需要过滤主身布种，需要过滤一下
        if (CollUtil.isNotEmpty(historyMarkerProps) && StrUtil.isNotBlank(nePartCode)){
            //查询主身布种
            Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(styleId).build());

            historyMarkerProps = historyMarkerProps.stream().filter(f -> !articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).toList();
        }


        if (CollUtil.isNotEmpty(historyMarkerProps)) {

            if (historyArticleNoAndMergePartCodeGroup != null){
                historyArticleNoAndMergePartCodeGroup.putAll(historyMarkerProps.stream().collect(Collectors.groupingBy(MarkerProp::getOldArticleNo, Collectors.mapping(g -> g.getPartCode() + (g.getPartCodeMemo() == null ? "" : g.getPartCodeMemo()), Collectors.toSet()))));
            }

            if (markerPropArticleNoGroup != null){
                markerPropArticleNoGroup.putAll(historyMarkerProps.stream().collect(Collectors.groupingBy(MarkerProp::getOldArticleNo)));
            }

            List<MarkerPropBed> markerPropBedList = bedBiz.queryList(MarkerPropBedQueryDto.builder().propIdList(historyMarkerProps.stream().map(MarkerProp::getId).toList()).build());
            if (CollUtil.isEmpty(markerPropBedList)) {
                throw new ServiceException("没有床次信息");
            }
            if (markerPropBedIdMap != null){
                markerPropBedIdMap.putAll(markerPropBedList.stream().collect(Collectors.toMap(MarkerPropBed::getId, Function.identity())));
            }


            List<String> markerPropIdList = historyMarkerProps.stream().map(MarkerProp::getId).toList();
            //计算当前所有已存在批次的数量列表
            List<MarkerPropBedNum> markerPropBedNums = bedNumBiz.queryList(MarkerPropBedNumQueryDto.builder().propIdList(markerPropIdList).articleNoList(articleNoList).build());
            if (CollUtil.isNotEmpty(markerPropBedNums)) {
                if (historyArticleNoAndPartCodeBedGroupMap != null){
                    historyArticleNoAndPartCodeBedGroupMap.putAll(markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getArticleNo, Collectors.groupingBy(MarkerPropBedNum::getPartCode))));
                }

                if (markerPropBedNumPropIdGroupMap != null){
                    markerPropBedNumPropIdGroupMap.putAll(markerPropBedNums.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getPropId)));

                }
            }
        }
    }


    /**
     * 混排处理
     * @param historyPartCodeAndBedNumMap
     * @param markerPropExportVos
     * @param poiMarkerProps
     * @param partCodeAllMeasuresAndNumberMap
     * @param pointMaxNum
     */
    private void mixMarkerHandle(Map<String, List<MarkerPropBedNum>> historyPartCodeAndBedNumMap, List<EasyPoiMarkerPropExportVo> markerPropExportVos, List<EasyPoiMarkerPropExportVo> poiMarkerProps, Map<String, Long> partCodeAllMeasuresAndNumberMap, Map<String, Integer> pointMaxNum) {
        //混排优先计算
        for (EasyPoiMarkerPropExportVo prop : poiMarkerProps.stream().filter(i -> CollUtil.isNotEmpty(i.getSizeMarkers()) && i.getSizeMarkers().size() > 1).toList()) {

            //所有尺码马克配比的键值对
            Map<String, Integer> measuresAndSizeMakerMap = prop.getSizeMarkers().stream().collect(Collectors.toMap(EasyPoiMarkerPropItemExportVo::getMeasures, EasyPoiMarkerPropItemExportVo::getMarkerPropNum));
            //唛架尺码列表
            Set<String> measureSet = measuresAndSizeMakerMap.keySet();

            //通过尺码拿到马克配比 -->  将总订单减去历史已排订单
            if (CollUtil.isNotEmpty(historyPartCodeAndBedNumMap)) {
                List<MarkerPropBedNum> batchPropNumList = historyPartCodeAndBedNumMap.get(prop.getPartCode());

                if (CollUtil.isNotEmpty(batchPropNumList)) {
                    //获取套装第一条数据即可
                    Map.Entry<String, List<MarkerPropBedNum>> listEntry = batchPropNumList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getArticleNo)).entrySet().iterator().next();
                    Map<String, List<MarkerPropBedNum>> batchMap = listEntry.getValue().stream().filter(i -> measureSet.contains(i.getMeasures())).collect(Collectors.groupingBy(MarkerPropBedNum::getMeasures));
                    //做减得到所有的订单数
                    batchMap.forEach((measure, bedNumList) -> {
                        Long orderSum = partCodeAllMeasuresAndNumberMap.get(measure);
                        if (orderSum == null) {
                            throw new ServiceException(measure + ":尺码没有订单数量");
                        }
                        partCodeAllMeasuresAndNumberMap.put(measure, orderSum - bedNumList.stream().mapToLong(MarkerPropBedNum::getQuality).sum());
                    });
                }
            }


            if (CollUtil.isNotEmpty(partCodeAllMeasuresAndNumberMap)) {
                //过滤当前唛架订单数最小的尺码(订单数除以唛架 取最小层数)
                Optional<Map.Entry<String, Long>> longEntryOptional = partCodeAllMeasuresAndNumberMap.entrySet()
                        .stream().filter(measure -> measureSet.contains(measure.getKey()))
                        .min(Comparator.comparing(entry -> BigDecimal.valueOf(entry.getValue()).divide(BigDecimal.valueOf(measuresAndSizeMakerMap.get(entry.getKey())), RoundingMode.UP).longValue()));

                if (longEntryOptional.isPresent()) {
                    //最小订单尺码
                    String minMeasure = longEntryOptional.get().getKey();

                    //订单剩余数量计算
                    BigDecimal currentNum = new BigDecimal(partCodeAllMeasuresAndNumberMap.get(minMeasure));
                    //获取当前的马克配比
                    int markerPropNum = measuresAndSizeMakerMap.get(minMeasure) == null ? 0 : measuresAndSizeMakerMap.get(minMeasure);
                    if (markerPropNum != 0) {
                        prop.setStorey(currentNum.divide(new BigDecimal(markerPropNum), RoundingMode.CEILING).intValue());
//                        pointMaxNum.merge(minMeasure,prop.getStorey() * markerPropNum,Integer::sum);
                    }

                    //计算已排
                    partCodeAllMeasuresAndNumberMap.forEach((measureKey, value) -> {
                        //因为是计算最小的订单数，所以层数重新减去
                        if (CollUtil.isNotEmpty(measuresAndSizeMakerMap) && measureSet.contains(measureKey)) {
                            //先保存混排的数据，再将总数量减去混排的数量
                            pointMaxNum.merge(measureKey,measuresAndSizeMakerMap.get(measureKey) * prop.getStorey(),Integer::sum);

                            partCodeAllMeasuresAndNumberMap.put(measureKey, value - pointMaxNum.getOrDefault(measureKey, 0));
                        }
                    });

                }

            }
            markerPropExportVos.add(prop);

        }
    }



    /**
     * 单排唛架
     * @param historyPartCodeAndBedNumMap
     * @param markerPropExportVos
     * @param poiMarkerProps
     * @param partCodeAllMeasuresAndNumberMap
     * @param pointMaxNum
     */
    private void singleMarkerHandle(Map<String, List<MarkerPropBedNum>> historyPartCodeAndBedNumMap, List<EasyPoiMarkerPropExportVo> markerPropExportVos, List<EasyPoiMarkerPropExportVo> poiMarkerProps, Map<String, Long> partCodeAllMeasuresAndNumberMap, Map<String, Integer> pointMaxNum) {
        for (EasyPoiMarkerPropExportVo prop : poiMarkerProps.stream().filter(i -> CollUtil.isNotEmpty(i.getSizeMarkers()) && i.getSizeMarkers().size() == 1).toList()) {

            String measures = prop.getSizeMarkers().get(0).getMeasures();
            BigDecimal sizeSum = new BigDecimal(prop.getSizeMarkers().get(0).getMarkerPropNum());
            //订单总数
            Long orderSum = 0L;
            if (CollUtil.isNotEmpty(partCodeAllMeasuresAndNumberMap) && partCodeAllMeasuresAndNumberMap.get(measures) != null) {
                orderSum = partCodeAllMeasuresAndNumberMap.get(measures);
                //没有这个尺码订单数据 --> 直接返回不处理
                if (orderSum == null) {
                    continue;
                }
            }

            //已排数
            long batchSum = 0L;
            if (CollUtil.isNotEmpty(historyPartCodeAndBedNumMap)) {
                List<MarkerPropBedNum> partCodeList = historyPartCodeAndBedNumMap.get(prop.getPartCode());
                if (CollUtil.isNotEmpty(partCodeList)) {
                    //获取套装第一条数据即可
                    Map.Entry<String, List<MarkerPropBedNum>> listEntry = partCodeList.stream().collect(Collectors.groupingBy(MarkerPropBedNum::getArticleNo)).entrySet().iterator().next();
                    batchSum = listEntry.getValue().stream().filter(i -> measures.equals(i.getMeasures())).mapToLong(MarkerPropBedNum::getQuality).sum();
                }
            }
//            //混排已排数
//            Long alreadySum = 0L;
//            if (CollUtil.isNotEmpty(pointMaxNum)) {
//                alreadySum = Long.valueOf(pointMaxNum.getOrDefault(measures, 0));
//            }

            //总订单 - 已排 - 混排已排
            BigDecimal currentSum = new BigDecimal(orderSum - batchSum);
            prop.setStorey(currentSum.divide(sizeSum, RoundingMode.CEILING).intValue());

            partCodeAllMeasuresAndNumberMap.put(measures, orderSum - pointMaxNum.getOrDefault(measures, 0));
            pointMaxNum.merge(measures,sizeSum.intValue() * prop.getStorey(),Integer::sum);

            markerPropExportVos.add(prop);
        }
    }


    /**
     * 导入唛架数据处理计算层数
     * @param importMarkerPropList
     * @param articleNo
     * @param allMeasuresAndNumberMap
     * @param historyCheckMergePartCodeList
     * @param historyPartCodeAndBedNumMap
     * @param markerPropExportVos
     */
    private void importPartMarkerHandle(List<EasyPoiMarkerPropExportVo> importMarkerPropList,
                                        String articleNo, Map<String, Long> allMeasuresAndNumberMap,
                                        Set<String> historyCheckMergePartCodeList,
                                        Map<String, List<MarkerPropBedNum>> historyPartCodeAndBedNumMap,
                                        List<EasyPoiMarkerPropExportVo> markerPropExportVos) {
        //按照布种分组
        Map<String, List<EasyPoiMarkerPropExportVo>> mergePartCodeGroupMarker = importMarkerPropList.stream().collect(Collectors.groupingBy(EasyPoiMarkerPropExportVo::getMergePartCode));
        //遍历唛架处理层数
        mergePartCodeGroupMarker.forEach(( mergePartCode, poiMarkerProps) -> {

            //取第一条数据
            EasyPoiMarkerPropExportVo easyPoiMarkerPropExportVo = poiMarkerProps.get(0);
            String importMergePartCode = easyPoiMarkerPropExportVo.getPartCode() + (easyPoiMarkerPropExportVo.getPartCodeMemo() == null ? "" : easyPoiMarkerPropExportVo.getPartCodeMemo());

            //校验重复导入对应的布种 （更新不需要校验，只有新增校验）
            if (CollUtil.isNotEmpty(historyCheckMergePartCodeList) && historyCheckMergePartCodeList.contains(importMergePartCode)) {
                throw new ServiceException("货号:" + articleNo + ",部位代码" + importMergePartCode + "请勿重复导入");
            }

            //这里拷贝一下，每个布种的尺码订单都是一样的
            Map<String, Long> partCodeAllMeasuresAndNumberMap = new HashMap<>();
            BeanUtil.copyProperties(allMeasuresAndNumberMap, partCodeAllMeasuresAndNumberMap);
            //记录混排已排数量（方便单排可以做处理）
            Map<String, Integer> pointMaxNum = new HashMap<>();
            //混排处理
            mixMarkerHandle(historyPartCodeAndBedNumMap, markerPropExportVos, poiMarkerProps, partCodeAllMeasuresAndNumberMap, pointMaxNum);
            //单排唛架
            singleMarkerHandle(historyPartCodeAndBedNumMap, markerPropExportVos, poiMarkerProps, partCodeAllMeasuresAndNumberMap, pointMaxNum);


        });


        if (CollUtil.isEmpty(markerPropExportVos) || markerPropExportVos.size() == 0) {
            throw new ServiceException("导入唛架,货号或者尺码匹配不到订单数据,布种:" + JSON.toJSONString(mergePartCodeGroupMarker.keySet()) + ",货号" + articleNo);
        }
    }


    /**
     * 新增床次、床次数量数据
     * @param styleId
     * @param propBedAddDtos
     * @param propBedNumAddDtos
     * @param valueMarkerPropExportVos
     * @param modelColourGroup
     * @param propAddDtoId
     */
    private void addBedAndBenNum(String styleId, List<MarkerPropBedAddDto> propBedAddDtos, List<MarkerPropBedNumAddDto> propBedNumAddDtos, List<EasyPoiMarkerPropExportVo> valueMarkerPropExportVos, ModelColourGroup modelColourGroup, String propAddDtoId) {

        AtomicInteger bedCodeAtomicInteger = new AtomicInteger(1);
        valueMarkerPropExportVos.forEach(prop -> {
            MarkerPropBedAddDto propBedAddDto = MarkerPropBedAddDto.builder().build();
            propBedAddDtos.add(propBedAddDto);
            propBedAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            propBedAddDto.setStyleId(styleId);
            propBedAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
            propBedAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
            propBedAddDto.setSuit(modelColourGroup.getSuit());
            propBedAddDto.setPropId(propAddDtoId);
            propBedAddDto.setPartCode(prop.getPartCode());
            propBedAddDto.setBedCode(bedCodeAtomicInteger.getAndIncrement());
            propBedAddDto.setMarkerUpdateStatus(Boolean.FALSE);
            //层数
            propBedAddDto.setStorey(prop.getStorey());
            //件份(马克配比)
            propBedAddDto.setMarker(prop.getSizeSum());
            //唛架长
            propBedAddDto.setMarkerLength(prop.getMarkerLength());
            propBedAddDto.setHistoryMarkerLength(prop.getMarkerLength());
            //用布量
            BigDecimal clothUsage = propBedAddDto.getMarkerLength().multiply(BigDecimal.valueOf(propBedAddDto.getStorey()));
            propBedAddDto.setClothUsage(clothUsage);
            propBedAddDto.setHistoryClothUsage(clothUsage);


            //唛架配比床次尺码数量
            List<EasyPoiMarkerPropItemExportVo> sizeMarkers = prop.getSizeMarkers();
            sizeMarkers.forEach(propItemExportVo -> {
                MarkerPropBedNumAddDto bedNumAddDto = MarkerPropBedNumAddDto.builder().build();
                propBedNumAddDtos.add(bedNumAddDto);

                bedNumAddDto.setStyleId(styleId);
                bedNumAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                bedNumAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                bedNumAddDto.setSuit(modelColourGroup.getSuit());
                bedNumAddDto.setPropId(propAddDtoId);
                bedNumAddDto.setPropBedId(propBedAddDto.getId());
                bedNumAddDto.setPartCode(prop.getPartCode());
                bedNumAddDto.setBedCode(propBedAddDto.getBedCode());
                bedNumAddDto.setMeasures(propItemExportVo.getMeasures());
                bedNumAddDto.setSizeMaker(Integer.parseInt(propItemExportVo.getSizeMaker()));
                bedNumAddDto.setQuality(new BigDecimal(bedNumAddDto.getSizeMaker()).multiply(new BigDecimal(propBedAddDto.getStorey())).longValue());
            });

        });
    }

    /**
     * 唛架更新处理
     * @param styleId
     * @param allDelMarkerPropBedNumIdList
     * @param allDelPropBedIdList
     * @param markerPropBedNumPropIdGroupMap
     * @param articleNo
     * @param partCodeGroupMarker
     * @param allMeasuresAndNumberMap
     * @param markerProp
     */
    private boolean markerUpdateHandle(String styleId, List<String> allDelMarkerPropBedNumIdList,
                                    List<String> allDelPropBedIdList, Map<String, List<MarkerPropBedNum>> markerPropBedNumPropIdGroupMap,
                                    String articleNo,
                                    Map<String, List<EasyPoiMarkerPropExportVo>> partCodeGroupMarker,
                                    Map<String, Long> allMeasuresAndNumberMap, MarkerProp markerProp) {
        //组装key值，看看是否需要更新(这边需要考虑A B合裁)
        String partCodeKey = markerProp.getPartCode() + (StrUtil.isBlank(markerProp.getPartCodeMemo()) ? "" : markerProp.getPartCodeMemo());
        //没有则不处理(更新)
        if (!partCodeGroupMarker.containsKey(partCodeKey)) {
            return false;
        }

        //这里计算计算层数借用一个方法，方法里面多处理了一遍遍历(只有一遍)
        List<EasyPoiMarkerPropExportVo> poiMarkerProps = partCodeGroupMarker.get(partCodeKey);
        List<EasyPoiMarkerPropExportVo> markerPropExportVos = new ArrayList<>();
        //导入唛架数据处理计算层数

        importPartMarkerHandle(poiMarkerProps, articleNo, allMeasuresAndNumberMap, null, null, markerPropExportVos);


        List<MarkerPropBedNum> propBedNumList = markerPropBedNumPropIdGroupMap.get(markerProp.getId());
        //删除原有的床次和床次明细
        allDelMarkerPropBedNumIdList.addAll(propBedNumList.stream().map(MarkerPropBedNum::getId).toList());
        allDelPropBedIdList.addAll(propBedNumList.stream().map(MarkerPropBedNum::getPropBedId).toList());


        //新增最新唛架数据

        List<MarkerPropBedAddDto> propBedAddDtos = new ArrayList<>();
        List<MarkerPropBedNumAddDto> propBedNumAddDtos = new ArrayList<>();

        //新增床次、床次数量数据
        addBedAndBenNum(styleId, propBedAddDtos, propBedNumAddDtos, markerPropExportVos,   ModelColourGroup.builder().colourArticleNo(markerProp.getArticleNo()).oldArticleNo(markerProp.getOldArticleNo()).suit(markerProp.getSuit()).build(),  markerProp.getId());
        bedBiz.batchAdd(propBedAddDtos);
        bedNumBiz.batchAdd(propBedNumAddDtos);
        //表示唛架更新过数据
        biz.updateById(MarkerProp.builder().id(markerProp.getId()).markerUpdateStatus(Boolean.TRUE).build());

        //删除床次、床次尺码数据
        bedBiz.removeBatchByIds(allDelPropBedIdList);
        bedNumBiz.removeBatchByIds(allDelMarkerPropBedNumIdList);

        return true;
    }



    /**
     * 唛架新增处理
     * @param batchId
     * @param styleId
     * @param articleNo
     * @param markerPropExportVos
     */
    private void markerAddHandle(String batchId, String styleId, String articleNo, List<EasyPoiMarkerPropExportVo> markerPropExportVos) {
        if (CollUtil.isNotEmpty(markerPropExportVos) && markerPropExportVos.size() > 0) {

            //查询对应货号下面的套装货号出来
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(styleId).oldArticleNo(articleNo).build());

            //解析查询对应的布种，所匹配的套装货号是什么，有的布种只对应其中一个套装
            List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(styleId).build());
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelBomIdList(modelBoms.stream().map(ModelBom::getId).toList()).oldArticleNo(articleNo).build());
            Map<String, List<ModelBomItem>> modelBomItemGroupMap = modelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));


            Map<String, List<ModelBom>> partCodeAndBom = modelBoms.stream().collect(Collectors.groupingBy(ModelBom::getPartCode));

            HashMap<String, List<ModelColourGroup>> partCodeAndColourListMap = new HashMap<>();
            //遍历，过滤出对应的布种对应具体套装货号
            partCodeAndBom.forEach((partCode, bomList)->{
                List<String> suitList = bomList.stream()
                        .map(modelBom -> modelBomItemGroupMap.get(modelBom.getId()))
                        .filter(Objects::nonNull)
                        .flatMap(Collection::stream)
                        .map(ModelBomItem::getSuit)
                        .filter(StrUtil::isNotBlank)
                        .toList();

                if (CollUtil.isNotEmpty(suitList) && !suitList.isEmpty()){
                    List<ModelColourGroup> colourGroups = modelColourGroups.stream().filter(modelColourGroup -> suitList.contains(modelColourGroup.getSuit())).toList();
                    partCodeAndColourListMap.put(partCode, colourGroups);
                }else {
                    partCodeAndColourListMap.put(partCode, modelColourGroups);
                }

            });




            //遍历导入数据处理
            List<MarkerPropAddDto> propAddDtos = new ArrayList<>();
            List<MarkerPropBedAddDto> propBedAddDtos = new ArrayList<>();
            List<MarkerPropBedNumAddDto> propBedNumAddDtos = new ArrayList<>();

            //唛架床次数据保存
            LinkedHashMap<String, List<EasyPoiMarkerPropExportVo>>  markerPropMergePartCodeMap = markerPropExportVos
                    .stream().collect(Collectors.groupingBy(EasyPoiMarkerPropExportVo::getMergePartCode, LinkedHashMap::new, Collectors.toList()));
            markerPropMergePartCodeMap.forEach((mergePartCode, valueMarkerPropExportVos) -> {

                List<ModelColourGroup> modelColourGroupList = partCodeAndColourListMap.get(mergePartCode);
                if (CollUtil.isEmpty(modelColourGroupList)){
                    return;
                }

                modelColourGroupList.forEach(modelColourGroup -> {
                    EasyPoiMarkerPropExportVo markerPropExportVo = valueMarkerPropExportVos.get(0);
                    //唛架
                    MarkerPropAddDto propAddDto = MarkerPropAddDto.builder().build();
                    propAddDtos.add(propAddDto);
                    propAddDto.setId(IdUtil.getSnowflakeNextIdStr());
                    propAddDto.setStyleId(styleId);
                    propAddDto.setBatchId(batchId);
                    propAddDto.setArticleNo(modelColourGroup.getColourArticleNo());
                    propAddDto.setOldArticleNo(modelColourGroup.getOldArticleNo());
                    propAddDto.setSuit(modelColourGroup.getSuit());
                    propAddDto.setPartCode(markerPropExportVo.getPartCode());
                    propAddDto.setPartCodeMemo(markerPropExportVo.getPartCodeMemo());
                    propAddDto.setMarkerUpdateStatus(Boolean.FALSE);
                    //床次
                    //新增床次、床次数量数据
                    addBedAndBenNum(styleId, propBedAddDtos, propBedNumAddDtos, valueMarkerPropExportVos, modelColourGroup, propAddDto.getId());
                });

            });


            biz.batchAdd(propAddDtos);
            bedBiz.batchAdd(propBedAddDtos);
            bedNumBiz.batchAdd(propBedNumAddDtos);
        }
    }




    private void markerImportPush(String batchId, String styleId, String content, List<String> roleList, String topic) {
        //根据唛架批次查询对应的国家订单数量 --> 查询批次关联的国家 与 订单的国家一一对应
        MarkerPropBatch markerPropBatch = markerPropBatchBiz.queryById(batchId);
        List<DataMergingRuleCountryViewDto> ruleCountryViewDtos = dataMergingRuleCountryClient.queryList(DataMergingRuleCountryQueryDto.builder().eqMergingRuleBrandId(markerPropBatch.getMergingRuleBrandId()).build());
        List<String> countryIdList = ruleCountryViewDtos.stream().map(DataMergingRuleCountryViewDto::getCountryId).toList();
        List<Order> orders = orderBiz.queryList(OrderQueryDto.builder().eqStyleId(styleId).countryIdList(countryIdList).build());
        //订单创建人员
        List<String> creatorList = orders.stream().map(Order::getCreator).distinct().toList();
        //接收消息
        pushMessage(content, roleList, topic,creatorList,List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
    }


    /**
     * 获取主身布种代码
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }
}