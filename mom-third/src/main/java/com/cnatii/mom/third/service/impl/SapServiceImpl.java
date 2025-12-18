package com.cnatii.mom.third.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.client.DataSeriesClient;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.add.DataSeriesAddDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.Source;
import com.cnatii.mom.common.third.dto.sap.*;
import com.cnatii.mom.third.service.SapService;
import com.cnatii.mom.third.thirdparty.sap.SapClient;
import com.cnatii.mom.third.thirdparty.sap.model.SAPResponseData;
import com.cnatii.mom.third.thirdparty.sap.model.SapGetItemResult;
import com.cnatii.mom.third.thirdparty.sap.model.SapMaterialDto;
import com.cnatii.mom.third.thirdparty.sap.model.SapResponseMessageDetail;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-19
 */
@Service
@Slf4j
public class SapServiceImpl implements SapService {

    private static final String DEST_ID = "DEST_ID";
    private static final String ZDICID_STRING = "ZDICID";
    private static final String TABLE_NAME = "TABLENAME";
    private static final String CURRENT_PAGE = "CURRENT_PAGE";
    private static final String PAGE_SIZE = "PAGE_SIZE";
    @Resource
    private SapClient sapClient;
    @Resource
    private DataMaterialClient materialClient;
    @Resource
    private DataSeriesClient seriesClient;


    /**
     * 分页获取sap字典数据
     *
     * @param dictionaryType
     * @param tableName
     * @param currentPage
     * @param pageSize
     * @param fieldName
     * @param fieldValue
     * @return
     */
    private SAPResponseData<List<ThirdSapDictionaryDto>> getSapDicDataByPaging(String dictionaryType, String tableName, String currentPage, String pageSize, String fieldName, String fieldValue, String fieldValueh) {
        HashMap<String, Object> data = new HashMap<>();
        data.put(DEST_ID, "GMOM");
        data.put(ZDICID_STRING, dictionaryType);
        data.put(TABLE_NAME, tableName);
        data.put(CURRENT_PAGE, currentPage);
        data.put(PAGE_SIZE, pageSize);
        if (!StringUtils.isBlank(fieldName)) {
            HashMap<String, String> param = new HashMap<>();
            param.put("FIELDNAME", fieldName);
            param.put("FIELDVALUE", fieldValue);
            param.put("FIELDVALUEH", fieldValueh);
            data.put("ITEM", param);
        }
        SapResponseMessageDetail<SAPResponseData<List<ThirdSapDictionaryDto>>> resp = sapClient.businessPostHq("FC_DICTIONARY", "ZMT_ILO366_FC_DICTIONARY_REQ", data);
        //嵌套泛型json处理
        SAPResponseData<List<ThirdSapDictionaryDto>> result = JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<>() {
        });
        if (result.getItem() == null) {
            result.setItem(new ArrayList<>());
        } else {
            result.setItem(JSON.parseObject(JSON.toJSONString(result.getItem()), new TypeReference<>() {
            }));
        }
        return result;
    }

    private SAPResponseData<List<ThirdSapDictionaryDto>> getSapDicData(String dictionaryType, String tableName, String fieldName, String fieldValue, String fieldValueh) {
        return getSapDicDataByPaging(dictionaryType, tableName, "1", "10000", fieldName, fieldValue, fieldValueh);
    }

    @Override
    public List<ThirdSapDictionaryDto> getCountry() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC001", "T005T", null, null, null);
        return listSAPResponseData.getItem();
    }

    @Override
    public List<ThirdSapDictionaryDto> getSize() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC002", "ZTMM_SIZE", null, null, null);
        return listSAPResponseData.getItem();
    }

    @Override
    public List<ThirdSapDictionaryDto> getUnit() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC003", "T006A", null, null, null);
        return listSAPResponseData.getItem();
    }

    @Override
    public List<ThirdSapDictionaryDto> getBrand() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC004", "T6WFGT", null, null, null);
        return listSAPResponseData.getItem();
    }

    @Override
    public List<ThirdSapDictionaryDto> getMaterialClassify() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC005", "ZTMM_MAT_TYPE", null, null, null);
        return listSAPResponseData.getItem();
    }

    @Override
    public void syncSeries() {
        SAPResponseData<List<ThirdSapDictionaryDto>> listSAPResponseData = getSapDicData("FC006", "CABN", null, null, null);
        List<ThirdSapDictionaryDto> sapList = listSAPResponseData.getItem();
        syncSeries(TenantEnum.CHANGTING.getCode(), sapList);
        syncSeries(TenantEnum.TONGAN.getCode(), sapList);
    }

    private void syncSeries(String tenantId, List<ThirdSapDictionaryDto> sapList) {
        List<DataSeriesAddDto> list = new ArrayList<>();
        for (ThirdSapDictionaryDto data : sapList) {
            DataSeriesAddDto add = DataSeriesAddDto.builder()
                    .code(data.getValue01())
                    .name(data.getValue02())
                    .source(Source.SAP.getCode())
                    .delFlag(false)
                    .build();
            add.setTenantId(tenantId);
            list.add(add);
        }
        seriesClient.addOrUpdate(tenantId, list);
    }

    @Override
    public List<ThirdSapSupplierDto> getSupplier(List<ThirdSapGetSupplierParam> paramList) {
        HashMap<String, List<ThirdSapGetSupplierParam>> param = new HashMap<>(paramList.size());
        param.put("ITEM", paramList);
        SapResponseMessageDetail<SapGetItemResult> resp = sapClient.businessPost("XF_VENDOR", "SI_ILO365_VENDOR_IN_SYN", param);
        if (resp != null) {
            resp.setData(JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<SapGetItemResult<ThirdSapSupplierDto>>() {
            }));
        }
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapSupplierDto> list = resp.getData().getItem();
        return list == null ? new ArrayList<>() : list;
    }

    @Override
    public List<ThirdSapCustomDto> getCustom(List<ThirdSapGetCustomParam> paramList) {

        HashMap<String, List<ThirdSapGetCustomParam>> param = new HashMap<>(paramList.size());
        for (ThirdSapGetCustomParam item : paramList) {
            if (item.getKunnr() == null) {
                item.setKunnr("");
            }
            if (item.getName() == null) {
                item.setName("");
            }
            if (item.getCdate() == null) {
                item.setCdate("");
            }
            if (item.getBegdate() == null) {
                item.setIstotal("X");
            } else {
                item.setIstotal("");
            }
        }
        param.put("ITEM", paramList);
        SapResponseMessageDetail<SapGetItemResult<ThirdSapCustomDto>> resp = sapClient.businessPost("XF_CUSTOMER", "SI_ILO367_CUSTOMER_IN_SYN", param);
        if (resp != null) {
            resp.setData(JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<>() {
            }));
        }
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapCustomDto> list = resp.getData().getItem();
        return list == null ? new ArrayList<>() : list;
    }

    @Override
    public void syncMaterial(String jobTenantId, ThirdSapGetMaterialParam param) {
        param.setPageSize(10000);
        param.setCurrentPage(0);
        Integer page = syncMaterialJob(jobTenantId, param);
        while (!page.equals(0)) {
            param.setCurrentPage(page);
            page = syncMaterialJob(jobTenantId, param);
        }
    }

    /**
     * 同步销售订单
     *
     * @param param 参数
     * @return {@link ThirdSapSyncOrderDto }
     */
    @Override
    public List<ThirdSapSyncOrderDto> syncOrder(List<ThirdSapSyncOrderParam> param) {
        HashMap<String, List<ThirdSapSyncOrderParam>> paramMap = new HashMap<>(param.size());
        paramMap.put("DATA", param);
        SapResponseMessageDetail<SapGetItemResult<ThirdSapSyncOrderDto>> resp = sapClient.businessPost("FC_SALESORDER", "SI_ILO363_FC_SALESORDER_IN_SYN", paramMap);
        List<ThirdSapSyncOrderDto> list = new ArrayList<>();
        if (resp != null) {
            list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapSyncOrderDto.class);
            return list == null ? new ArrayList<>() : list;
        }
//        if (resp.getData() == null) {
//            return new ArrayList<>();
//        }
//        List<ThirdSapSyncOrderDto> list = resp.getData().getItem();
        return list;
    }

    /**
     * 创建主数据推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapPushMaterialDto }>
     */
    @Override
    public List<ThirdSapPushMaterialDto> pushMaterialDto(List<ThirdSapPushMaterialParam> param) {
        List<SapResponseMessageDetail<SapGetItemResult<ThirdSapPushMaterialDto>>> resp = sapClient.businessPostNew("FC_MASTERDATA", "SI_ILO364_FC_MATMASTER_IN_SYN", param);
        List<ThirdSapPushMaterialDto> list = new ArrayList<>();
        if (resp != null) {
            // resp 拷贝到 list
            for (SapResponseMessageDetail<SapGetItemResult<ThirdSapPushMaterialDto>> item : resp) {
                if (item != null) {
                    ThirdSapPushMaterialDto dto = new ThirdSapPushMaterialDto();
                    BeanUtil.copyProperties(item, dto);
                    list.add(dto);
                }
            }
        }
        return list;
    }

    /**
     * 创建bom推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     */
    @Override
    public List<ThirdSapCreateBomDto> createBom(List<ThirdSapCreateBomParam> param) {
        SapResponseMessageDetail<SapGetItemResult<ThirdSapCreateBomDto>> resp = sapClient.businessPost("ILO556", "MT_ILO556_MATMASTER_REQ", param);
        if (resp != null) {
            resp.setData(JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<>() {
            }));
        }
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapCreateBomDto> list = resp.getData().getItem();
        return list == null ? new ArrayList<>() : list;
    }

    /**
     * 推送sap采购订单
     *
     * @param data 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderRspDto }>
     * @author lifuhao
     * @date 2024/06/29 16:19:34
     */
    @Override
    public List<ThirdSapPurchaseOrderRspDto> pushSapPurchaseOrder(List<ThirdSapPurchaseOrderDto> data) {
        HashMap<String, List<ThirdSapPurchaseOrderDto>> param = new HashMap<>(data.size());
        param.put("DATA", data);
        SapResponseMessageDetail<SapGetItemResult> resp = sapClient.businessPost("FC_POCREATE", "SI_ILO361_FC_POCREATE_IN_SYN", param);
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapPurchaseOrderRspDto> list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapPurchaseOrderRspDto.class);
        return list == null ? new ArrayList<>() : list;
    }

    /**
     * 推送sap采购订单收据
     *
     * @param data 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderReceiptRspDto }>
     * @author lifuhao
     * @date 2024/06/29 19:11:24
     */
    @Override
    public List<ThirdSapPurchaseOrderReceiptRspDto> pushSapPurchaseOrderReceipt(List<ThirdSapPurchaseOrderReceiptDto> data) {
        HashMap<String, List<ThirdSapPurchaseOrderReceiptDto>> param = new HashMap<>(data.size());
        param.put("DATA", data);
        SapResponseMessageDetail<SapGetItemResult> resp = sapClient.businessPost("FC_MIGO", "MT_ILO370_FC_MIGO_REQ", param);
        if (resp != null) {
            resp.setData(JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<SapGetItemResult<ThirdSapSupplierDto>>() {
            }));
        }
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapPurchaseOrderReceiptRspDto> list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapPurchaseOrderReceiptRspDto.class);
        return list == null ? new ArrayList<>() : list;
    }


    private Integer syncMaterialJob(String tenantId, ThirdSapGetMaterialParam param) {
        SapResponseMessageDetail<SAPResponseData<SapMaterialDto>> resp = sapClient.businessPost("FC_GET_MASTERDATA", "SI_ILO309_MASTERDATA_IN_SYN", param);
        if (resp != null) {
            resp.setData(JSON.parseObject(JSON.toJSONString(resp.getData()), new TypeReference<>() {
            }));
        }
        if (resp.getData() == null) {
            return 0;
        }
        List<DataMaterialAddDto> list = new ArrayList<>();
        List<SapMaterialDto> sapList = JSON.parseArray(JSON.toJSONString(resp.getData().getItem()), SapMaterialDto.class);
        if (sapList == null) {
            return 0;
        }
        log.info("获取SAP物料条数：" + sapList.size() + "下一页：" + resp.getData().getNextPage());
        for (SapMaterialDto data : sapList) {
            DataMaterialAddDto add = DataMaterialAddDto.builder()
                    .code(data.getCode())//编号
                    .escmCode(data.getBismt())//escm编码
                    .name(data.getName())//名称
                    .materialGroupNo(data.getMatkl())//物料组
                    .materialGroupNm(data.getWgbez())//物料组
                    .unit(data.getUnit())//单位
                    .color(data.getColor())//颜色
                    .positionCode(data.getZsybw())//部位
                    .bigCategoryCode(data.getZcl())//大类
                    .materialCategoryCode(data.getMtart())//面辅料分类
                    .midCategory(data.getZcl1())//中类
                    .midCategoryName(data.getZcl1Tx())//中类名称
                    .smallCategory(data.getZcl2())//小类
                    .smallCategoryName(data.getZcl2Tx())//小类名称
                    .commodityCode(data.getSpid())//商品编码
                    .season(data.getFshMgAt3())//季节
                    .component(data.getCf())//成分
                    .weight(data.getKz())//克重
                    .width(data.getFk())//门幅
                    .functionDescribe(data.getGnTx())//功能性描述
                    .arrangeDescribe(data.getHzTX())//后整理描述
                    .yarnCount(data.getZsz())//纱织
                    .density(data.getZmd())//密度
                    .zipperClose(data.getZip())//拉链开闭尾
                    .zipperModel(data.getZsize())//拉链型号
                    .accessoriesMaterial(data.getZcz())//辅料材质
                    .specsType(data.getZgg())//规格型号
                    .source(Source.SAP.getCode())
                    .attyp(data.getType())//物料类别
                    .delFlag(false)
                    .build();
            add.setTenantId(tenantId);
            list.add(add);
        }
        materialClient.addOrUpdate(list);
        return Integer.parseInt(resp.getData().getNextPage().trim());
    }


    /**
     * 推送sap同步工序路线
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapSyncProcessRouteParam }>
     */
    @Override
    public List<ThirdSapProcessRouteDto> pushProcessRoute(ThirdSapSyncProcessRouteParam param) {
        SapResponseMessageDetail<SapGetItemResult<ThirdSapProcessRouteDto>> resp = sapClient.businessPost("FC_ROUTING", "MT_ILO368_FC_ROUTING_REQ", param);
        if (resp.getData() == null) {
            return new ArrayList<>();
        }
        List<ThirdSapProcessRouteDto> list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapProcessRouteDto.class);
        return list == null ? new ArrayList<>() : list;
    }

    /**
     * 推送同安销售订单Sap
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapSyncOrderDto }>
     */
    @Override
    public List<ThirdSapSyncOrderDto> syncTaOrder(List<ThirdSapSyncTaOrderParam> param) {
        Map<String, List<ThirdSapSyncTaOrderParam>> paramMap = Map.of("DATA", param);
        SapResponseMessageDetail<SapGetItemResult<ThirdSapSyncOrderDto>> resp = sapClient.businessPost("FC_SALESORDER", "SI_ILO363_FC_SALESORDER_IN_SYN", paramMap);
        if (resp == null || resp.getData() == null) {
            return new ArrayList<>();
        }

        List<ThirdSapSyncOrderDto> list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapSyncOrderDto.class);
        return list != null ? list : new ArrayList<>();
    }

    @Override
    public List<ThirdSapSyncProductionOrderDto> pushTaProductionOrder(ThirdSapSyncTaProductionOrderParam param) {
        Map<String, ThirdSapSyncTaProductionOrderParam> paramMap = Map.of("DATA", param);
        SapResponseMessageDetail<SapGetItemResult<ThirdSapSyncProductionOrderDto>> resp = sapClient.businessPost("FC_PRODUCTIONORDER", "MT_ILO370_FC_MIGO_REQ", paramMap);

        List<ThirdSapSyncProductionOrderDto> list = JSON.parseArray(JSON.toJSONString(resp.getData()), ThirdSapSyncProductionOrderDto.class);
        return list != null ? list : new ArrayList<>();
    }
}

