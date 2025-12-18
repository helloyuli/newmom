package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailBarcodeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingFlowLogQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WarehouseLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingFlowLogViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailBarcodeBiz;
import com.cnatii.mom.pdm.biz.SampleClothingFlowLogBiz;
import com.cnatii.mom.pdm.biz.SampleClothingLocalBiz;
import com.cnatii.mom.pdm.entity.ModelDetailBarcode;
import com.cnatii.mom.pdm.entity.SampleClothingFlowLog;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.mapper.SampleClothingFlowLogMapper;
import com.cnatii.mom.pdm.service.SampleClothingFlowLogService;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import com.cnatii.mom.pdm.vo.output.SampleClothingFlowLogGetVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingFlowLogQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣流向日志 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class SampleClothingFlowLogServiceImpl implements SampleClothingFlowLogService {

    private final SampleClothingFlowLogBiz biz;
    private final SampleClothingLocalBiz clothingLocalBiz;
    private final ProductModelClient productModelClient;
    private final ModelDetailBarcodeBiz modelDetailBarcodeBiz;
    private final WarehouseLocalService warehouseLocalService;
    private final AccountUserClient accountUserClient;
    private final AccountDeptClient accountDeptClient;


    /**
     * 日志流向列表
     *
     * @param querySampleClothingFlowLogVo
     * @return
     */
    @Override
    public PageInfo<SampleClothingFlowLogGetVo> flowLogPage(SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo) {
        //1.查询条件初始化
        SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto = queryInit(querySampleClothingFlowLogVo);
        if (querySampleClothingFlowLogDto == null) {
            return null;
        }

        //2、分页查数据
        PageInfo<SampleClothingFlowLogViewDto> dtoPageInfo = biz.querySampleClothingFlowLogPage(querySampleClothingFlowLogDto);
        if (dtoPageInfo == null) {
            return null;
        }

        //3、转换库数据
        List<SampleClothingFlowLogGetVo> getVoList = SampleClothingFlowLogMapper.INSTANCE.viewDtoList2Vo(dtoPageInfo.getList());
        initListResult(getVoList);

        //出库状态查询出库备注
        if (querySampleClothingFlowLogDto.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
            List<SampleClothingLocal> sampleClothingLocals = clothingLocalBiz.queryList(SampleClothingLocalQueryDto.builder()
                    .status(StockStatus.OUTBOUND.getCode())
                    .sampleNoList(getVoList.stream().map(SampleClothingFlowLogGetVo::getSampleNo).collect(Collectors.toList()))
                    .build());
            Map<String, SampleClothingLocal> sampleNoAndMemoMap = sampleClothingLocals.stream().collect(Collectors.toMap(SampleClothingLocal::getSampleNo,
                    Function.identity(), (v1, v2) -> v1));
            getVoList.forEach(f -> {
                //过滤比较备注
                SampleClothingLocal clothingLocal = sampleNoAndMemoMap.get(f.getSampleNo());
                if (ObjectUtil.isNotEmpty(clothingLocal)) {
                    f.setMemo(clothingLocal.getMemo());
                }
            });
        }

        //返回
        PageInfo<SampleClothingFlowLogGetVo> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(getVoList);
        return pageInfo;
    }


    /**
     * 日志流向导出
     *
     * @param response
     * @param querySampleClothingFlowLogVo
     */
    @Override
    public void exportXls(HttpServletResponse response, SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo) {


        //查询条件初始化
        SampleClothingFlowLogQueryDto flowLogQueryDto = queryInit(querySampleClothingFlowLogVo);
        if (flowLogQueryDto == null) {
            throw new ServiceException("查询不到导出数据");
        }

        List<SampleClothingFlowLog> list = biz.queryList(flowLogQueryDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("查询不到导出数据");
        }
        //组装返回数据
        List<SampleClothingFlowLogGetVo> getVoList = SampleClothingFlowLogMapper.INSTANCE.entityList2VoList(list);
        initListResult(getVoList);

        //根据状态赋值文件名
        String excelName = "样衣" + StockStatus.getNameByCode(querySampleClothingFlowLogVo.getStatus()) + "记录";
        ExcelUtil.exportExcel(getVoList, excelName, SampleClothingFlowLogGetVo.class, response);
    }

    /**
     * 根据样衣编号查询样衣流转日志记录(查看轨迹)
     *
     * @param sampleNo
     * @return
     */
    @Override
    public Object queryBySampleNo(String sampleNo) {
        SampleClothingFlowLogQueryDto flowLogQueryDto = SampleClothingFlowLogQueryDto.builder().sampleNo(sampleNo).build();
        flowLogQueryDto.setSortColumn("+id");
        List<SampleClothingFlowLog> sampleClothingFlowLogs = biz.queryList(flowLogQueryDto);
        if (CollUtil.isEmpty(sampleClothingFlowLogs)) {
            return null;
        }

        //4.4 根据库位id反查仓库、库区数据(需要反查一下数据)
        List<String> localIdList = sampleClothingFlowLogs.stream().map(SampleClothingFlowLog::getLocalId).toList();
        HashMap<String, HashMap<String, String>> warehouseMap = warehouseLocalService.queryWarehouseMap(WarehouseLocalQueryDto.builder().idList(localIdList).build());

        //用户部门
        List<String> userIdList = sampleClothingFlowLogs.stream().map(SampleClothingFlowLog::getCreator).toList();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
        Map<String, AccountUserViewDto> userViewDtoMap = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));

        Map<String, AccountDeptViewDto> deptViewDtoMap = new HashMap<>();
        List<String> deptIdList = userViewDtos.stream().map(AccountUserViewDto::getDeptId).toList();
        List<AccountDeptViewDto> deptClientAll = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        if (CollUtil.isNotEmpty(deptClientAll)) {
            deptViewDtoMap = deptClientAll.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        }

        List<ObjectNode> objectNodes = new ArrayList<>();
        for (SampleClothingFlowLog flowLog : sampleClothingFlowLogs) {
            ObjectNode node = JsonUtils.createJson();
//            node.put("status", "process");
            node.put("status", "process");

            List<ObjectNode> description = new ArrayList<>();
            ObjectNode objectNode = JsonUtils.createJson();
            String statusName = StockStatus.getNameByCode(flowLog.getStatus());
            objectNode.put("name", statusName + "时间");
            objectNode.put("value", CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, flowLog.getCreateTime()));
            description.add(objectNode);

            objectNode = JsonUtils.createJson();
            objectNode.put("name", statusName + "人");
            objectNode.put("value", flowLog.getCreateName());
            description.add(objectNode);

            objectNode = JsonUtils.createJson();

            if (flowLog.getStatus().equals(StockStatus.STOCK.getCode()) || flowLog.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
                objectNode.put("name", "仓库");
                HashMap<String, String> map = warehouseMap.get(flowLog.getLocalId());
                if (map != null) {
                    objectNode.put("value", map.get("warehouseName"));
                } else {
                    objectNode.put("value", "");
                }
            } else {
                objectNode.put("name", "部门");
                AccountUserViewDto userViewDto = userViewDtoMap.get(flowLog.getCreator());
                if (userViewDto != null && deptViewDtoMap != null) {
                    AccountDeptViewDto deptViewDto = deptViewDtoMap.get(userViewDto.getDeptId());
                    if (ObjectUtil.isNotEmpty(deptViewDto)) {
                        objectNode.put("value", deptViewDto.getName());
                    } else {
                        objectNode.put("value", "");
                    }
                } else {
                    objectNode.put("value", "");
                }
            }
            description.add(objectNode);

            node.putPOJO("description", description);

            objectNodes.add(node);
        }

        return objectNodes;
    }

    /**
     * 查询条件初始化
     *
     * @param querySampleClothingFlowLogVo
     * @return
     */
    private SampleClothingFlowLogQueryDto queryInit(SampleClothingFlowLogQueryVo querySampleClothingFlowLogVo) {
        //信息转换处理
        SampleClothingFlowLogQueryDto querySampleClothingFlowLogDto = SampleClothingFlowLogMapper.INSTANCE.queryVo2Dto(querySampleClothingFlowLogVo);

        //查询时间区间
        if (CollUtil.isNotEmpty(querySampleClothingFlowLogVo.getQueryCreateTime()) && querySampleClothingFlowLogVo.getQueryCreateTime().size() == 2) {
            LocalDateTime startCreateTime = LocalDateTime.parse(querySampleClothingFlowLogVo.getQueryCreateTime().get(0)
                    + " 00:00:00", DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));
            LocalDateTime endCreateTime = LocalDateTime.parse(querySampleClothingFlowLogVo.getQueryCreateTime().get(1)
                    + " 23:59:59", DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));
            querySampleClothingFlowLogDto.setStartCreateTime(startCreateTime);
            querySampleClothingFlowLogDto.setEndCreateTime(endCreateTime);
        }

        // 仓库、库区查询 库位id
        if (StrUtil.isNotBlank(querySampleClothingFlowLogVo.getWarehouseCode()) || StrUtil.isNotBlank(querySampleClothingFlowLogVo.getAreaCode())) {
            List<String> localIdList = warehouseLocalService.queryLocalIdList(WarehouseLocalQueryDto.builder()
                    .warehouseCode(querySampleClothingFlowLogVo.getWarehouseCode())
                    .build());
            if (localIdList == null) {
                return null;
            }
            querySampleClothingFlowLogDto.setLocalIdList(localIdList);
        }
        return querySampleClothingFlowLogDto;
    }


    /**
     * 组装返回数据
     *
     * @param getVoList
     * @return
     */
    private void initListResult(List<SampleClothingFlowLogGetVo> getVoList) {

        //4.1 查询款组装数据
        List<String> modelIdList = getVoList.stream().map(SampleClothingFlowLogGetVo::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap;
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        } else {
            modelViewDtoMap = new HashMap<>();
        }

        //4.2 查询样衣尺码颜色数据
        List<String> sampleNoList = getVoList.stream().map(SampleClothingFlowLogGetVo::getSampleNo).toList();
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder().sampleNoList(sampleNoList).build());
        Map<String, ModelDetailBarcode> detailBarcodeMap = modelDetailBarcodes.stream().collect(Collectors.toMap(ModelDetailBarcode::getSampleNo, Function.identity()));

        //4.3 库区数据
        List<String> localIdList = getVoList.stream().map(SampleClothingFlowLogGetVo::getLocalId).toList();

        //4.4 根据库位id反查仓库、库区数据(需要反查一下数据)
        HashMap<String, HashMap<String, String>> warehouseMap = warehouseLocalService.queryWarehouseMap(WarehouseLocalQueryDto.builder().idList(localIdList).build());


        //用户部门
        List<String> userIdList = getVoList.stream().map(SampleClothingFlowLogGetVo::getCreator).toList();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIdList).build());
        Map<String, AccountUserViewDto> userViewDtoMap = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));

        Map<String, AccountDeptViewDto> deptViewDtoMap = new HashMap<>();
        List<String> deptIdList = userViewDtos.stream().map(AccountUserViewDto::getDeptId).toList();
        List<AccountDeptViewDto> deptClientAll = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        if (CollUtil.isNotEmpty(deptClientAll)) {
            deptViewDtoMap = deptClientAll.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, Function.identity()));
        }

        //4.5 组装数据
        for (SampleClothingFlowLogGetVo localGetVo : getVoList) {

            //状态
            localGetVo.setStatusName(StockStatus.getNameByCode(localGetVo.getStatus()));

            //款数据
            ModelViewDto modelViewDto = modelViewDtoMap.get(localGetVo.getModelId());
            if (modelViewDto != null) {
                localGetVo.setModelCode(modelViewDto.getModelCode());
                localGetVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                localGetVo.setBrandName(modelViewDto.getBrandName());
                localGetVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                localGetVo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                localGetVo.setTopicName(modelViewDto.getTopicName());
            }

            //颜色货号尺码
            ModelDetailBarcode modelDetailBarcode = detailBarcodeMap.get(localGetVo.getSampleNo());
            if (modelDetailBarcode != null) {
                localGetVo.setColorName(modelDetailBarcode.getColorName());
                localGetVo.setArticleNo(modelDetailBarcode.getArticleNo());
                localGetVo.setMeasure(modelDetailBarcode.getMeasure());
            }

            //库区数据
            HashMap<String, String> hashMap = warehouseMap.get(localGetVo.getLocalId());
            if (hashMap != null) {
                localGetVo.setWarehouseName(hashMap.get("warehouseName"));
                localGetVo.setAreaCode(hashMap.get("areaCode"));
                localGetVo.setAreaName(hashMap.get("areaName"));
                localGetVo.setWarehouseCode(hashMap.get("warehouseCode"));
                localGetVo.setWarehouseCode(hashMap.get("warehouseCode"));
                localGetVo.setLocalName(hashMap.get("localName"));
            }

            //所属部门
            AccountUserViewDto userViewDto = userViewDtoMap.get(localGetVo.getCreator());
            if (userViewDto == null) {
                continue;
            }

            AccountDeptViewDto deptViewDto = deptViewDtoMap.get(userViewDto.getDeptId());
            if (ObjectUtil.isNotEmpty(deptViewDto)) {
                localGetVo.setDeptName(deptViewDto.getName());
            }
        }

    }
}
