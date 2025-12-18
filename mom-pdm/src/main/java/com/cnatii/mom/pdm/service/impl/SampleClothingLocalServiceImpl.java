package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.pinyin.PinyinUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.ScanCodeType;
import com.cnatii.mom.common.enums.hanger.RedisConstant;
import com.cnatii.mom.common.enums.pdm.LendStatus;
import com.cnatii.mom.common.enums.pdm.StockStatus;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingFlowLogAddDto;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingLoanAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLocalViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.redis.utils.RedisUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.event.SampleClothingStockEvent;
import com.cnatii.mom.pdm.mapper.SampleClothingLocalMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskProocessService;
import com.cnatii.mom.pdm.service.SampleClothingLocalService;
import com.cnatii.mom.pdm.service.WarehouseLocalService;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostAppVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.EasyPoiSampleClothingLocalVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.ModelStockQueryVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣库位表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class SampleClothingLocalServiceImpl implements SampleClothingLocalService {
    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private SampleClothingLocalBiz biz;

    @Resource
    private ModelDetailBarcodeBiz modelDetailBarcodeBiz;

    @Resource
    private WarehouseLocalService warehouseLocalService;

    @Resource
    private WarehouseLocalBiz warehouseLocalBiz;

    @Resource
    private WarehouseAreaBiz warehouseAreaBiz;

    @Resource
    private WarehouseBiz warehouseBiz;

    @Resource
    private SampleClothingFlowLogBiz sampleClothingFlowLogBiz;


    @Resource
    private SampleClothingLoanBiz sampleClothingLoanBiz;

    @Resource
    private AccountUserClient accountUserClient;

    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private ModelSamplingTaskProocessService modelSamplingTaskProocessService;

    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Resource
    private MessageClient messageClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Override
    public PageInfo<ObjectNode> modelStockPage(ModelStockQueryVo modelStockQueryVo) {

        ModelQueryDto queryDto = ModelQueryDto.builder().build();
        BeanUtil.copyProperties(modelStockQueryVo, queryDto);

        //远程查询符合条件的款式
        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(queryDto);
        if (CollUtil.isEmpty(modelViewDtoList)) {
            return null;
        }

        //样衣入库库位数据
        Map<String, List<SampleClothingLocal>> sampleClothingLocalGroup = new HashMap<>();
        List<String> modelIdList = modelViewDtoList.stream().map(ModelViewDto::getId).toList();
        List<SampleClothingLocal> sampleClothingLocals = biz.queryList(SampleClothingLocalQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(sampleClothingLocals)) {
            sampleClothingLocalGroup = sampleClothingLocals.stream().collect(Collectors.groupingBy(SampleClothingLocal::getModelId));
        }

        ArrayList<ObjectNode> objectNodes = new ArrayList<>(modelViewDtoList.size());

        Map<String, List<SampleClothingLocal>> finalSampleClothingLocalGroup = sampleClothingLocalGroup;
        modelViewDtoList.forEach(model -> {
            ObjectNode node = JsonUtils.createJson();
            //款号
            node.put("modelCode", model.getModelCode());
            //款id
            node.put("modelId", model.getId());
            node.put("id", model.getId());
            //品名
            node.put("styleClassifyName", model.getStyleClassifyName());
            //品牌
            node.put("brandName", model.getBrandName());
            //季度
            node.put("quarterDictionaryDetailName", model.getQuarterDictionaryDetailName());
            //阶段
            node.put("stageDictionaryDetailName", model.getStageDictionaryDetailName());
            //跟单员
            node.put("merchandiserName", model.getMerchandiserName());
            //版师
            node.put("patternMakerName", model.getPatternMakerName());
            node.put("productLine", model.getProductLine());

            //库存数据
            int totalInventory = 0;
            int stock = 0;
            int outbound = 0;
            int lend = 0;
            int scrap = 0;

            List<SampleClothingLocal> clothingLocals = finalSampleClothingLocalGroup.get(model.getId());
            if (CollUtil.isNotEmpty(clothingLocals)) {
                totalInventory = clothingLocals.size();
                //在库
                List<SampleClothingLocal> stockList = clothingLocals.stream().filter(f -> f.getStatus().equals(StockStatus.STOCK.getCode())).toList();
                if (CollUtil.isNotEmpty(stockList)) {
                    stock = stockList.size();
                }
                //出库
                List<SampleClothingLocal> outboundList = clothingLocals.stream().filter(f -> f.getStatus().equals(StockStatus.OUTBOUND.getCode())).toList();
                if (CollUtil.isNotEmpty(outboundList)) {
                    outbound = outboundList.size();
                }
                //借出
                List<SampleClothingLocal> lendList = clothingLocals.stream().filter(f -> f.getStatus().equals(StockStatus.LEND.getCode())).toList();
                if (CollUtil.isNotEmpty(lendList)) {
                    lend = lendList.size();
                }
                //报废
                List<SampleClothingLocal> scrapList = clothingLocals.stream().filter(f -> f.getStatus().equals(StockStatus.SCRAP.getCode())).toList();
                if (CollUtil.isNotEmpty(scrapList)) {
                    scrap = scrapList.size();
                }
            }

            //总入库
            node.put("totalInventory", totalInventory);
            //当前库存数
            node.put("stock", stock);
            //出库
            node.put("outbound", outbound);
            //借出数
            node.put("lend", lend);
            //报废数
            node.put("scrap", scrap);
            if (totalInventory > 0) {
                objectNodes.add(node);
            }

        });
        //计算分页数据
        PageInfo<ObjectNode> pageInfo = new PageInfo<>();
        pageInfo.setPageNum(modelStockQueryVo.getIndex());
        pageInfo.setPageSize(modelStockQueryVo.getSize());
        pageInfo.setTotal(objectNodes.size());
        pageInfo.setPages((int) Math.ceil((double) objectNodes.size() / modelStockQueryVo.getSize()));
        if (objectNodes.size() > modelStockQueryVo.getSize()) {
            pageInfo.setList(objectNodes.subList((modelStockQueryVo.getIndex() - 1) * modelStockQueryVo.getSize(), modelStockQueryVo.getSize()));
        } else {
            pageInfo.setList(objectNodes.subList((modelStockQueryVo.getIndex() - 1) * objectNodes.size(), objectNodes.size()));
        }

        return pageInfo;
    }

    /**
     * 款样衣列表-根据款id
     *
     * @param modelStockQueryVo
     * @return
     */
    @Override
    public List<SampleClothingLocalGetVo> stockList(ModelStockQueryVo modelStockQueryVo) {

        //按款id查询关联样衣数据
        List<SampleClothingLocal> sampleClothingLocals = biz.queryList(SampleClothingLocalQueryDto.builder().modelId(modelStockQueryVo.getModelId()).build());

        //没有库存信息返回为空的
        if (CollUtil.isEmpty(sampleClothingLocals)) {
            return null;
        }

        List<SampleClothingLocalGetVo> localGetVos = SampleClothingLocalMapper.INSTANCE.entityList2VoList(sampleClothingLocals);

        //查询样衣尺码颜色数据
        List<String> sampleNoList = sampleClothingLocals.stream().map(SampleClothingLocal::getSampleNo).toList();
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder().sampleNoList(sampleNoList).build());
        Map<String, ModelDetailBarcode> detailBarcodeMap = modelDetailBarcodes.stream().collect(Collectors.toMap(ModelDetailBarcode::getSampleNo, Function.identity()));

        //库区库位信息更新
        HashMap<String, HashMap<String, String>> warehouseMap = warehouseLocalService.queryWarehouseMap(WarehouseLocalQueryDto.builder()
                .idList(localGetVos.stream().map(SampleClothingLocalGetVo::getLocalId).toList()).build());

        //填充数据
        localGetVos.forEach(f -> {
            ModelDetailBarcode modelDetailBarcode = detailBarcodeMap.get(f.getSampleNo());
            if (modelDetailBarcode == null) {
                return;
            }

            f.setColorName(modelDetailBarcode.getColorName());
            f.setMeasure(modelDetailBarcode.getMeasure());
            f.setStatusName(StockStatus.getNameByCode(f.getStatus()));
            f.setKey(f.getId());

            HashMap<String, String> hashMap = warehouseMap.get(f.getLocalId());
            if (hashMap != null) {
                f.setWarehouseCode(hashMap.get("warehouseCode"));
                f.setWarehouseName(hashMap.get("warehouseName"));
                f.setAreaCode(hashMap.get("areaCode"));
                f.setAreaName(hashMap.get("areaName"));
                f.setLocalName(hashMap.get("localName"));
            }

        });
        return localGetVos;
    }


    /**
     * 根据条件分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    @Override
    public PageInfo<SampleClothingLocalGetVo> queryStockPage(SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        SampleClothingLocalQueryDto querySampleClothingLocalDto = queryInit(querySampleClothingLocalVo);
        if (querySampleClothingLocalDto == null) {
            return null;
        }

        //3、分页查数据
        PageInfo<SampleClothingLocalViewDto> dtoPageInfo = biz.querySampleClothingLocalPage(querySampleClothingLocalDto);
        if (dtoPageInfo == null) {
            return null;
        }

        //4、转换库数据
        List<SampleClothingLocalGetVo> getVoList = SampleClothingLocalMapper.INSTANCE.viewDtoList2Vo(dtoPageInfo.getList());
        initListResult(getVoList);

        //返回
        PageInfo<SampleClothingLocalGetVo> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(getVoList);
        return pageInfo;
    }

    /**
     * 查询出口库存清单
     *
     * @param querySampleClothingLocalVo 查询服装样品本地vo
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    @Override
    public List<SampleClothingLocalGetVo> queryExportStockList(SampleClothingLocalQueryVo querySampleClothingLocalVo) {

        SampleClothingLocalQueryDto querySampleClothingLocalDto = queryInit(querySampleClothingLocalVo);
        if (querySampleClothingLocalDto == null) {
            return null;
        }


        //3、分页查数据
        List<SampleClothingLocal> resultList = biz.queryList(querySampleClothingLocalDto);

        //4、转换库数据
        List<SampleClothingLocalGetVo> getVoList = SampleClothingLocalMapper.INSTANCE.entityList2VoList(resultList);
        initListResult(getVoList);

        return getVoList;

    }

    /**
     * 导出样衣库位表列表
     *
     * @param querySampleClothingLocalVo 查询服装样品本地vo
     * @param response                   响应
     */
    @Override
    public void exportStockList(SampleClothingLocalQueryVo querySampleClothingLocalVo, HttpServletResponse response) {
        List<SampleClothingLocalGetVo> sampleClothingLocalGetVos = this.queryExportStockList(querySampleClothingLocalVo);
        List<EasyPoiSampleClothingLocalVo> exporotList = SampleClothingLocalMapper.INSTANCE.getVoList2EasyPoiVoList(sampleClothingLocalGetVos);
        ExcelUtil.exportExcel(exporotList, LocalDate.now() + "库存明细导出", EasyPoiSampleClothingLocalVo.class, response);
    }

    /**
     * 样衣在库数量统计
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    @Override
    public Object queryStockCount(SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        ObjectNode node = JsonUtils.createJson();
        QueryWrapper<SampleClothingLocal> totalNumQueryWrapper = new QueryWrapper<>();
        //样衣数量直接是在库数量和借出数量，借出中的数量合计
        totalNumQueryWrapper.in("status", Arrays.asList(StockStatus.STOCK.getCode(), StockStatus.LEND.getCode(), StockStatus.RETURNING.getCode()));

        List<String> modelIdList = new ArrayList<>();
        if (StrUtil.isNotBlank(querySampleClothingLocalVo.getModelId())) {
            modelIdList.add(querySampleClothingLocalVo.getModelId());
        }
        if (StrUtil.isNotBlank(querySampleClothingLocalVo.getQuarterDictionaryDetailCode()) ||
                StrUtil.isNotBlank(querySampleClothingLocalVo.getBrandId())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getModelCode())) {
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder()
                    .likeModelCode(querySampleClothingLocalVo.getModelCode())
                    .quarterDictionaryDetailCode(querySampleClothingLocalVo.getQuarterDictionaryDetailCode())
                    .brandId(querySampleClothingLocalVo.getBrandId()).build());
            if (CollUtil.isEmpty(modelViewDtos)) {
                node.put("totalNum", 0);
                node.put("stock", 0);
                node.put("lend", 0);
                node.put("outbound", 0);
                node.put("historyStock", 0);
                node.put("scrap", 0);
                return node;
            }
            modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
        }
        if (CollUtil.isNotEmpty(modelIdList)) {
            totalNumQueryWrapper.in("model_id", modelIdList);
        }
        List<String> localIdList = null;
        if (StrUtil.isNotBlank(querySampleClothingLocalVo.getAreaId())) {
            List<WarehouseLocal> warehouseLocals = warehouseLocalBiz.queryList(WarehouseLocalQueryDto.builder()
                    .areaId(querySampleClothingLocalVo.getAreaId()).build());
            if (CollUtil.isNotEmpty(warehouseLocals)) {
                localIdList = warehouseLocals.stream().map(WarehouseLocal::getId).toList();
                totalNumQueryWrapper.in("local_id", localIdList);
            }
        }

        long count = biz.count(totalNumQueryWrapper);
        //总数量
        node.put("totalNum", count);
        //在库
        setStock(modelIdList, localIdList, node);
        //借出
        setLend(modelIdList, localIdList, node);
        //出库
        setOutbound(modelIdList, localIdList, node);
        //报废
        setScrap(modelIdList, localIdList, node);
        //历史入库数据
        setHistoryStock(modelIdList, localIdList, node);
        // 借出中
        setLendIn(modelIdList, localIdList, node);

        return node;
    }

    /**
     * @param modelIdList
     * @param localIdList
     * @param node
     */
    private void setLendIn(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", StockStatus.RETURNING.getCode());
        if (CollUtil.isNotEmpty(modelIdList)) {
            queryWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            queryWrapper.in("local_id", localIdList);
        }
        long stock = biz.count(queryWrapper);
        node.put("returning", stock);

    }

    private void setStock(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingLocal> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", StockStatus.STOCK.getCode());
        if (CollUtil.isNotEmpty(modelIdList)) {
            queryWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            queryWrapper.in("local_id", localIdList);
        }
        long stock = biz.count(queryWrapper);
        node.put("stock", stock);
    }

    private void setLend(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingLocal> queryWrapper;
        queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            queryWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            queryWrapper.in("local_id", localIdList);
        }
        queryWrapper.eq("status", StockStatus.LEND.getCode());
        long lend = biz.count(queryWrapper);
        node.put("lend", lend);
    }

    private void setOutbound(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingLocal> queryWrapper;
        queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            queryWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            queryWrapper.in("local_id", localIdList);
        }
        queryWrapper.eq("status", StockStatus.OUTBOUND.getCode());
        long outbound = biz.count(queryWrapper);
        node.put("outbound", outbound);
    }

    private void setScrap(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingLocal> queryWrapper;
        queryWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            queryWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            queryWrapper.in("local_id", localIdList);
        }
        queryWrapper.eq("status", StockStatus.SCRAP.getCode());
        long scrap = biz.count(queryWrapper);
        node.put("scrap", scrap);
    }

    private void setHistoryStock(List<String> modelIdList, List<String> localIdList, ObjectNode node) {
        QueryWrapper<SampleClothingFlowLog> historyStockWrapper = new QueryWrapper<>();
        if (CollUtil.isNotEmpty(modelIdList)) {
            historyStockWrapper.in("model_id", modelIdList);
        }
        if (CollUtil.isNotEmpty(localIdList)) {
            historyStockWrapper.in("local_id", localIdList);
        }
        historyStockWrapper.eq("status", StockStatus.STOCK.getCode());
        long historyStock = sampleClothingFlowLogBiz.count(historyStockWrapper);
        node.put("historyStock", historyStock);
    }


    @Override
    public PageInfo<SampleClothingLocalGetVo> queryStockLogPage(SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        SampleClothingLocalQueryDto querySampleClothingLocalDto = queryInit(querySampleClothingLocalVo);
        if (querySampleClothingLocalDto == null) {
            return null;
        }

        //3、分页查数据
        PageInfo<SampleClothingLocalViewDto> dtoPageInfo = biz.querySampleClothingLocalPage(querySampleClothingLocalDto);
        if (dtoPageInfo == null) {
            return null;
        }

        //4、转换库数据
        List<SampleClothingLocalGetVo> getVoList = SampleClothingLocalMapper.INSTANCE.viewDtoList2Vo(dtoPageInfo.getList());
        //4.1 查询款组装数据
        initListResult(getVoList);

        List<String> sampleNoList = getVoList.stream().map(SampleClothingLocalGetVo::getSampleNo).toList();
        //只查询出库即可，因为入库的人就是他的创建人
        List<SampleClothingFlowLog> clothingFlowLogs = sampleClothingFlowLogBiz.queryList(SampleClothingFlowLogQueryDto.builder()
                .sampleNoList(sampleNoList).status(StockStatus.OUTBOUND.getCode())
                .build());
        if (CollUtil.isNotEmpty(clothingFlowLogs)) {
            Map<String, List<SampleClothingFlowLog>> sampleNoGroupMap = clothingFlowLogs.stream()
                    .collect(Collectors.groupingBy(SampleClothingFlowLog::getSampleNo));
            getVoList.forEach(f -> {
                List<SampleClothingFlowLog> sampleClothingFlowLogs = sampleNoGroupMap.get(f.getSampleNo());
                if (CollUtil.isNotEmpty(sampleClothingFlowLogs)) {
                    SampleClothingFlowLog clothingFlowLog = sampleClothingFlowLogs.iterator().next();
                    f.setOutBoundName(clothingFlowLog.getCreateName());
                    f.setOutBoundTime(clothingFlowLog.getCreateTime());
                }
            });
        }

        //返回
        PageInfo<SampleClothingLocalGetVo> pageInfo = new PageInfo<>();
        BeanUtil.copyProperties(dtoPageInfo, pageInfo);
        pageInfo.setList(getVoList);
        return pageInfo;
    }


    @Override
    public void exportXls(HttpServletResponse response, SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //查询条件初始化
        SampleClothingLocalQueryDto querySampleClothingLocalDto = queryInit(querySampleClothingLocalVo);

        if (querySampleClothingLocalDto == null) {
            throw new ServiceException("查询不到导出数据");
        }

        List<SampleClothingLocal> list = biz.queryList(querySampleClothingLocalDto);
        if (CollUtil.isEmpty(list)) {
            throw new ServiceException("查询不到导出数据");
        }
        //组装返回数据
        List<SampleClothingLocalGetVo> getVoList = SampleClothingLocalMapper.INSTANCE.entityList2VoList(list);
        initListResult(getVoList);

        List<String> sampleNoList = getVoList.stream().map(SampleClothingLocalGetVo::getSampleNo).toList();
        //只查询出库即可，因为入库的人就是他的创建人
        List<SampleClothingFlowLog> clothingFlowLogs = sampleClothingFlowLogBiz.queryList(SampleClothingFlowLogQueryDto.builder().sampleNoList(sampleNoList).status(StockStatus.OUTBOUND.getCode()).build());
        if (CollUtil.isNotEmpty(clothingFlowLogs)) {
            Map<String, List<SampleClothingFlowLog>> sampleNoGroupMap = clothingFlowLogs.stream().collect(Collectors.groupingBy(SampleClothingFlowLog::getSampleNo));
            getVoList.forEach(f -> {
                List<SampleClothingFlowLog> sampleClothingFlowLogs = sampleNoGroupMap.get(f.getSampleNo());
                if (CollUtil.isNotEmpty(sampleClothingFlowLogs)) {
                    SampleClothingFlowLog clothingFlowLog = sampleClothingFlowLogs.iterator().next();
                    f.setOutBoundName(clothingFlowLog.getCreateName());
                    f.setOutBoundTime(clothingFlowLog.getCreateTime());
                }
            });
        }

        ExcelUtil.exportExcel(getVoList, "SampleClothingLocal", SampleClothingLocalGetVo.class, response);
    }


    /**
     * 样衣批量入库
     *
     * @param localPostVos
     * @return
     */
    @Override
    public Boolean batchAdd(List<SampleClothingLocalPostVo> localPostVos) {
        //1.防止前端叠加扫码会传重复的，这里做一个去重(针对样衣)
        if (CollUtil.isEmpty(localPostVos)) {
            throw new ServiceException("请扫码正确入库的样衣码");
        }

        //2.查询库位信息
        String localCode = localPostVos.iterator().next().getLocalCode();
        WarehouseLocal warehouseLocal = warehouseLocalBiz.queryByModel(WarehouseLocalQueryDto.builder().localCode(localCode).build());

        //校验库存
        checkWarehouse(warehouseLocal);

        //3.查询样衣是否重新入库，重新入库只需要更新状态
        List<SampleClothingLocal> clothingLocalList = biz.queryList(SampleClothingLocalQueryDto.builder()
                .sampleNoList(localPostVos.stream().map(SampleClothingLocalPostVo::getSampleNo).toList())
                .build());

        Map<String, SampleClothingLocal> sampleNoAndIdMap = new HashMap<>();
        if (CollUtil.isNotEmpty(clothingLocalList)) {
            sampleNoAndIdMap = clothingLocalList.stream().collect(Collectors.toMap(SampleClothingLocal::getSampleNo, Function.identity()));
        }

        //4.循环赋值逻辑数据
        List<SampleClothingLocal> clothingLocalAdds = new ArrayList<>();
        List<SampleClothingLocal> clothingLocalPuts = new ArrayList<>();

        handleclothingLocalAddAndUpdate(localPostVos, warehouseLocal, sampleNoAndIdMap, clothingLocalPuts, clothingLocalAdds);

        //新增入库表
        List<SampleClothingLocal> clothingLocalPdds = new ArrayList<>();
        if (CollUtil.isNotEmpty(clothingLocalAdds)) {
            biz.saveBatch(clothingLocalAdds);
            clothingLocalPdds.addAll(clothingLocalAdds);
        }

        //更新入库表
        if (CollUtil.isNotEmpty(clothingLocalPuts)) {
            biz.updateBatchById(clothingLocalPuts);
            clothingLocalPdds.addAll(clothingLocalPuts);
        }

        //新增入库日志表
        List<SampleClothingFlowLogAddDto> logAddDtos = BeanUtil.copyToList(clothingLocalPdds, SampleClothingFlowLogAddDto.class);
        QueryWrapper<SampleClothingFlowLog> logQueryWrapper = new QueryWrapper<>();
        logQueryWrapper.in("status", Arrays.asList(StockStatus.STOCK.getCode(), StockStatus.RETURN.getCode()));
        long count = sampleClothingFlowLogBiz.count(logQueryWrapper);
        AtomicLong atomicLong = new AtomicLong(count + 1);
        logAddDtos.forEach(f -> f.setLogCode("RK" + String.format("%04d", atomicLong.getAndIncrement())));
        sampleClothingFlowLogBiz.batchAdd(logAddDtos);

        //更改款详情二维码入库状态
        if (CollUtil.isEmpty(clothingLocalAdds)) {
            return true;
        }

        List<ModelDetailBarcode> detailBarcodeList = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder()
                .sampleNoList(clothingLocalAdds.stream().map(SampleClothingLocal::getSampleNo).toList())
                .build());
        if (CollUtil.isEmpty(detailBarcodeList)) {
            return true;
        }

        detailBarcodeList.forEach(f -> f.setStockStuts(Boolean.TRUE));
        boolean updateFlg = modelDetailBarcodeBiz.updateBatchById(detailBarcodeList);


        //样衣入库(判断样衣任务是否符合签收流程)
        List<String> taskIdList = detailBarcodeList.stream().map(ModelDetailBarcode::getSampleingTaskId).filter(StrUtil::isNotBlank).toList();
        if (CollUtil.isEmpty(taskIdList)) {
            return true;
        }

        //判断样衣全部入库,更新流程签收状态,更新流程签收
        modelSamplingTaskProocessService.updateSignFor(taskIdList);
        return updateFlg;
    }

    private static void handleclothingLocalAddAndUpdate(List<SampleClothingLocalPostVo> localPostVos, WarehouseLocal warehouseLocal, Map<String, SampleClothingLocal> sampleNoAndIdMap, List<SampleClothingLocal> clothingLocalPuts, List<SampleClothingLocal> clothingLocalAdds) {
        for (SampleClothingLocalPostVo postVo : localPostVos) {
            postVo.setLocalId(warehouseLocal.getId());
            postVo.setStatus(StockStatus.STOCK.getCode());

            if (!sampleNoAndIdMap.isEmpty() && sampleNoAndIdMap.get(postVo.getSampleNo()) != null) {
                SampleClothingLocal scLocal = sampleNoAndIdMap.get(postVo.getSampleNo());

                if (Objects.equals(scLocal.getStatus(), StockStatus.OUTBOUND.getCode())
                        || Objects.equals(scLocal.getStatus(), StockStatus.LEND.getCode())
                        || Objects.equals(scLocal.getStatus(), StockStatus.SCRAP.getCode())) {
                    scLocal.setStatus(StockStatus.STOCK.getCode());
                    clothingLocalPuts.add(scLocal);
                }
            } else {
                clothingLocalAdds.add(SampleClothingLocalMapper.INSTANCE.postVo2entity(postVo));
            }
        }
    }

    private void checkWarehouse(WarehouseLocal warehouseLocal) {
        //仓库、库区禁用，对应仓库下的库区、库区下的库位也都不能用
        List<String> erroList = new ArrayList<>();
        if (!warehouseLocal.getStatus()) {
            erroList.add("库位" + warehouseLocal.getLocalCode() + "已被禁用");
        }

        if (StrUtil.isNotBlank(warehouseLocal.getAreaId())) {
            WarehouseArea warehouseArea = warehouseAreaBiz.queryById(warehouseLocal.getAreaId());
            if (!warehouseArea.getStatus()) {
                erroList.add("库区" + warehouseArea.getAreaCode() + "已被禁用");
            }
        }
        if (StrUtil.isNotBlank(warehouseLocal.getWarehouseId())) {
            Warehouse warehouse = warehouseBiz.queryById(warehouseLocal.getWarehouseId());
            if (!warehouse.getStatus()) {
                erroList.add("仓库" + warehouse.getWarehouseCode() + "已被禁用");
            }
        }

        //有禁用抛出异常
        if (CollUtil.isNotEmpty(erroList)) {
            throw new ServiceException(String.join(",", erroList));
        }
    }

    /**
     * 样衣批量出库
     *
     * @param sampleClothingLocalPutVos
     * @return
     */
    @Override
    public Boolean batchUpdate(Integer stockStatus, List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {

        //防止用户归还的时候,归还到其他库位里面去，这里进行一个反查操作
        List<WarehouseLocal> warehouseLocals = getWarehouseLocals(sampleClothingLocalPutVos);
        Map<String, String> localCodeToIdMap = warehouseLocals.stream().collect(Collectors.toMap(WarehouseLocal::getLocalCode, WarehouseLocal::getId));

        //修改样衣出库状态
        List<SampleClothingLocalModifyDto> modifyDtoList = SampleClothingLocalMapper.INSTANCE.putVoList2Dto(sampleClothingLocalPutVos);
        initListStatusResult(stockStatus, modifyDtoList, localCodeToIdMap);
        Boolean updateFlg = biz.batchUpdate(modifyDtoList);
        if (StockStatus.RETURNING.getCode().equals(stockStatus) && updateFlg) {
            // 通知组长
            List<AccountUserViewDto> roleViewDtoList = accountUserRoleClient.queryUserList(AccountUserRoleQueryDto.
                    builder().roleNameList(CollUtil.toList(RoleEnum.YWCGW.getName())).build());
            if (CollUtil.isNotEmpty(roleViewDtoList)) {
                List<String> noticeUserIdList = roleViewDtoList.stream().map(AccountUserViewDto::getId).distinct().toList();
                String content = "样衣编号：" + String.join(",", modifyDtoList.stream().map(SampleClothingLocalModifyDto::getSampleNo)
                        .toList()) + "样衣归还中，请及时处理！";
                this.noticeMessage(TenantEnum.CHANGTING.getCode(), "样衣归还", content, noticeUserIdList);
            }
            return true;
        }

        //新增入库记录
        List<SampleClothingFlowLogAddDto> logAddDtos = BeanUtil.copyToList(modifyDtoList, SampleClothingFlowLogAddDto.class);

        //判断是出库或者入库记录
        List<Integer> statusList;
        String code = "";
        if (stockStatus.equals(StockStatus.RETURN.getCode()) || stockStatus.equals(StockStatus.STOCK.getCode())) {
            statusList = Arrays.asList(StockStatus.STOCK.getCode(), StockStatus.RETURN.getCode());
            code = "RK";
        } else {
            statusList = Arrays.asList(StockStatus.OUTBOUND.getCode(), StockStatus.LEND.getCode());
            code = "CK";
        }

        QueryWrapper<SampleClothingFlowLog> logQueryWrapper = new QueryWrapper<>();
        logQueryWrapper.in("status", statusList);
        //编号变更(递增)
        long count = sampleClothingFlowLogBiz.count(logQueryWrapper);
        AtomicLong atomicLong = new AtomicLong(count + 1);

        //新增入库日志表
        String finalCode = code;
        logAddDtos.forEach(f -> {
            f.setStatus(stockStatus);
            f.setLogCode(finalCode + String.format("%04d", atomicLong.getAndIncrement()));
            f.setCreator(null);
            f.setCreateName(null);
            f.setUpdater(null);
            f.setUpdateName(null);
            f.setUpdateTime(null);
        });
        Boolean addFlg = sampleClothingFlowLogBiz.batchAdd(logAddDtos);


        //如果是归还则回滚借出表的数据
        if (stockStatus.equals(StockStatus.RETURN.getCode())) {
            List<String> sampleNoList = modifyDtoList.stream().map(SampleClothingLocalModifyDto::getSampleNo).toList();
            List<SampleClothingLoan> clothingLoans = sampleClothingLoanBiz.queryList(SampleClothingLoanQueryDto.builder().sampleNoList(sampleNoList).build());
            clothingLoans.forEach(f -> f.setLoanStatus(LendStatus.RETURN.getCode()));
            sampleClothingLoanBiz.updateBatchById(clothingLoans);

            //归还校验库位是否有被禁用
            List<WarehouseLocal> locals = warehouseLocals.stream().filter(f -> !f.getStatus()).toList();
            if (CollUtil.isNotEmpty(locals)) {
                throw new ServiceException(locals.stream().map(WarehouseLocal::getLocalCode).collect(Collectors.joining(",")) + "库位已被禁用");
            }
        }

        //如果是借出 新增借出记录
        if (stockStatus.equals(StockStatus.LEND.getCode())) {
            //新增借出数据
            List<SampleClothingLoanAddDto> clothingLoanAddDtos = BeanUtil.copyToList(sampleClothingLocalPutVos, SampleClothingLoanAddDto.class);
            clothingLoanAddDtos.forEach(f -> {
                f.setLoanPersonId(LoginHelper.getUserId());
                f.setLoanPersonName(LoginHelper.getUsername());
                f.setLoanStatus(LendStatus.BORROW.getCode());
                f.setCreator(null);
                f.setCreateName(null);
                f.setUpdater(null);
                f.setUpdateName(null);
                f.setUpdateTime(null);
            });
            sampleClothingLoanBiz.batchAdd(clothingLoanAddDtos);
        }

        return updateFlg && addFlg;
    }

    private List<WarehouseLocal> getWarehouseLocals(List<SampleClothingLocalPutVo> sampleClothingLocalPutVos) {
        List<String> erroList = new ArrayList<>();
        //库位校验
        List<String> localCodeList = sampleClothingLocalPutVos.stream().map(SampleClothingLocalPutVo::getLocalCode).distinct().toList();
        List<WarehouseLocal> warehouseLocals = warehouseLocalBiz.queryList(WarehouseLocalQueryDto.builder().localCodeList(localCodeList).build());
        List<WarehouseLocal> warehouseLocalList = warehouseLocals.stream().filter(f -> !f.getStatus()).toList();
        if (CollUtil.isNotEmpty(warehouseLocalList)) {
            erroList.addAll(warehouseLocalList.stream().map(m -> "库位" + m.getLocalCode()).toList());
        }

        //库区校验
        List<String> areaIdList = warehouseLocals.stream().map(WarehouseLocal::getAreaId).toList();
        if (CollUtil.isNotEmpty(areaIdList)) {
            List<WarehouseArea> warehouseAreas = warehouseAreaBiz.queryList(WarehouseAreaQueryDto.builder().idList(areaIdList).build());
            if (CollUtil.isNotEmpty(warehouseAreas)) {
                List<WarehouseArea> areaList = warehouseAreas.stream().filter(f -> !f.getStatus()).toList();
                erroList.addAll(areaList.stream().map(m -> "库区" + m.getAreaCode()).toList());
            }
        }
        //仓库校验
        List<String> warehouseIdList = warehouseLocals.stream().map(WarehouseLocal::getWarehouseId).toList();
        if (CollUtil.isNotEmpty(warehouseIdList)) {
            List<Warehouse> warehouses = warehouseBiz.queryList(WarehouseQueryDto.builder().idList(warehouseIdList).build());
            if (CollUtil.isNotEmpty(warehouses)) {
                List<Warehouse> warehouseList = warehouses.stream().filter(f -> !f.getStatus()).toList();
                erroList.addAll(warehouseList.stream().map(m -> "仓库" + m.getWarehouseCode()).toList());
            }
        }
        //仓库、库区、库位又被禁用的需要抛出异常
        if (CollUtil.isNotEmpty(erroList) && !erroList.isEmpty()) {
            throw new ServiceException(String.join(",", erroList) + ",已被禁用");
        }
        return warehouseLocals;
    }


    /**
     * 通知消息
     *
     * @param topic            话题
     * @param content          内容
     * @param noticeUserIdList 注意用户id列表
     */
    private void noticeMessage(String tenantId, String topic, String content, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(tenantId);
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic(topic);
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(), Channel.STATION_MAIL.getCode()));
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        messageClient.addMessage(tmpAdd);
    }

    /**
     * 修改样衣出库状态
     *
     * @param stockStatus      库存状态
     * @param modifyDtoList    修改样衣出库状态
     * @param localCodeToIdMap 库位code对应id
     */
    private void initListStatusResult(Integer stockStatus, List<SampleClothingLocalModifyDto> modifyDtoList, Map<String, String> localCodeToIdMap) {
        modifyDtoList.forEach(f -> {
            //归还更改为在库
            if (stockStatus.equals(StockStatus.RETURN.getCode())) {
                //归还时库位可能会变
                f.setLocalId(localCodeToIdMap.get(f.getLocalCode()));
                f.setStatus(StockStatus.STOCK.getCode());
            } else if (StockStatus.RETURNING.getCode().equals(stockStatus)) {
                // 校验当前状态是不是已经在归还中
                if (Objects.equals(f.getStatus(), StockStatus.RETURNING.getCode())) {
                    throw new ServiceException("当前样衣" + f.getSampleNo() + "正在申请归还中！");
                }

                f.setStatus(StockStatus.RETURNING.getCode());
                f.setLocalId(localCodeToIdMap.get(f.getLocalCode()));
            } else {
                f.setStatus(stockStatus);
            }
        });
    }

    /**
     * 扫码出库查询待出库列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    @Override
    public List<SampleClothingLocalGetVo> queryList(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        //查询在库数据
        List<SampleClothingLocal> sampleClothingLocals = biz.queryList(querySampleClothingLocalDto);
        if (CollUtil.isEmpty(sampleClothingLocals)) {
            throw new ServiceException("请查看样衣是否借出、已出库、已更新过细码被删除二维码或不存在");
        }

        //转换库数据
        List<SampleClothingLocalGetVo> getVoList = SampleClothingLocalMapper.INSTANCE.entityList2VoList(sampleClothingLocals);
        initListResult(getVoList);

        return getVoList;
    }

    /**
     * 出库-扫码在库列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    @Override
    public List<SampleClothingLocalGetVo> queryOutBoundList(SampleClothingLocalQueryDto querySampleClothingLocalDto) {

        if (StrUtil.isNotBlank(querySampleClothingLocalDto.getSampleNo())) {
            SampleClothingLocal sampleClothingLocal = biz.queryByModel(SampleClothingLocalQueryDto.builder().sampleNo(querySampleClothingLocalDto.getSampleNo()).build());
            if (ObjectUtil.isEmpty(sampleClothingLocal)) {
                throw new ServiceException("请核对，样衣未入库，无法出库操作");
            }
            if (sampleClothingLocal.getStatus().equals(StockStatus.LEND.getCode())) {
                throw new ServiceException("请核对，样衣已借出，无法出库!");
            }
            if (sampleClothingLocal.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
                throw new ServiceException("请核对，样衣已出库，请勿重复出库!");
            }
        }

        querySampleClothingLocalDto.setStatus(StockStatus.STOCK.getCode());
        return this.queryList(querySampleClothingLocalDto);
    }

    /**
     * 借出-扫码查询在库列表
     *
     * @param queryDto
     * @return
     */
    @Override
    public List<SampleClothingLocalGetVo> queryStockList(SampleClothingLocalQueryDto queryDto) {
        //兼容出库和借出查询逻辑
        if (Objects.equals(queryDto.getStatus(), StockStatus.OUTBOUND.getCode())) {
            queryDto.setStatusList(Arrays.asList(StockStatus.STOCK.getCode(), StockStatus.BOXIN.getCode()));

            queryDto.setStatus(null);
        } else {
            queryDto.setStatusList(Arrays.asList(StockStatus.STOCK.getCode()));

            queryDto.setStatus(null);
        }

        if (StrUtil.isBlank(queryDto.getSampleNo())) {
            return this.queryList(queryDto);
        }

        //查询样衣信息
        SampleClothingLocal sampleClothingLocal = biz.queryByModel(SampleClothingLocalQueryDto.builder()
                .sampleNo(queryDto.getSampleNo())
                .build());
        if (ObjectUtil.isEmpty(sampleClothingLocal)) {
            throw new ServiceException("样衣编码:" + queryDto.getSampleNo() + "信息不存在");
        }

        if (!Objects.equals(sampleClothingLocal.getStatus(), StockStatus.STOCK.getCode())
                && !Objects.equals(queryDto.getStatus(), StockStatus.BOXIN.getCode())) {
            throw new ServiceException("样衣编码:" + queryDto.getSampleNo() + "库状态不符合");
        }

        return this.queryList(queryDto);
    }


    /**
     * 编辑样衣库存信息
     *
     * @param putSampleClothingLocalVo
     * @return
     */
    @Override
    public Boolean update(SampleClothingLocalPutVo putSampleClothingLocalVo) {

        SampleClothingLocalModifyDto modifyDto = SampleClothingLocalMapper.INSTANCE.putVo2Dto(putSampleClothingLocalVo);


        SampleClothingLocal sampleClothingLocal = biz.queryById(modifyDto.getId());

        //编辑库位
        WarehouseLocal warehouseLocal = warehouseLocalBiz.queryByModel(WarehouseLocalQueryDto.builder().localCode(modifyDto.getLocalCode()).build());
        modifyDto.setLocalId(warehouseLocal.getId());
        modifyDto.setUpdater(LoginHelper.getUserId());
        modifyDto.setUpdateName(LoginHelper.getUsername());
        modifyDto.setUpdateTime(LocalDateTime.now());

        //状态判断
        if (sampleClothingLocal.getStatus().equals(StockStatus.LEND.getCode()) && modifyDto.getStatus().equals(StockStatus.STOCK.getCode())) {
            throw new ServiceException("已借出状态不可再入库");
        }
        if (sampleClothingLocal.getStatus().equals(StockStatus.OUTBOUND.getCode()) && modifyDto.getStatus().equals(StockStatus.LEND.getCode())) {
            throw new ServiceException("已出库状态不可借出");
        }

        putSampleClothingLocalVo.setLocalId(warehouseLocal.getId());
        putSampleClothingLocalVo.setLocalCode(warehouseLocal.getLocalCode());
        putSampleClothingLocalVo.setModelId(sampleClothingLocal.getModelId());
        putSampleClothingLocalVo.setModelCode(sampleClothingLocal.getModelCode());

        //之前是入库，现在是借出
        if (modifyDto.getStatus().equals(StockStatus.LEND.getCode()) && sampleClothingLocal.getStatus().equals(StockStatus.STOCK.getCode())) {
            putSampleClothingLocalVo.setLoanPersonId(LoginHelper.getUserId());
            putSampleClothingLocalVo.setLoanPersonName(LoginHelper.getUsername());

            this.batchUpdate(StockStatus.LEND.getCode(), Collections.singletonList(putSampleClothingLocalVo));
        }
        //之前是借出、入库  现在是出库
        if (modifyDto.getStatus().equals(StockStatus.OUTBOUND.getCode())
                && (sampleClothingLocal.getStatus().equals(StockStatus.STOCK.getCode())
                || sampleClothingLocal.getStatus().equals(StockStatus.LEND.getCode()))) {

            this.batchUpdate(StockStatus.OUTBOUND.getCode(), Collections.singletonList(putSampleClothingLocalVo));
        }
        //之前是出库现在是入库
        if (modifyDto.getStatus().equals(StockStatus.STOCK.getCode()) &&
                sampleClothingLocal.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
            SampleClothingLocalPostVo clothingLocalPostVo = BeanUtil.copyProperties(putSampleClothingLocalVo, SampleClothingLocalPostVo.class);
            this.batchAdd(Collections.singletonList(clothingLocalPostVo));
        }


        return biz.update(modifyDto);
    }

    /**
     * 批量移动样衣
     *
     * @param param
     * @return
     */
    @Override
    public Boolean batchLocalMove(String param) {

        //解析数据
        JSONObject parseObject = JSON.parseObject(param);
        if (!parseObject.containsKey("localId") || !parseObject.containsKey("dataList")) {
            throw new ServiceException("库位为选择或者移库数据未空");
        }

        //解析库位、选择数据
        String localId = parseObject.getString("localId");
        List<String> dataList = JSON.parseArray(parseObject.getString("dataList"), String.class);
        WarehouseLocal warehouseLocal = warehouseLocalBiz.queryById(localId);
        //更新样衣库位表
        List<SampleClothingLocal> sampleClothingLocals = dataList.stream().map(id -> SampleClothingLocal.builder().id(id).localId(warehouseLocal.getId()).localCode(warehouseLocal.getLocalCode()).build()).toList();

        return biz.updateBatchById(sampleClothingLocals);
    }

    /**
     * 根据样衣编号查询样衣信息
     *
     * @param param
     * @return
     */
    @Override
    public SampleClothingLocalGetVo queryBySampleNo(String param) {

        JSONObject parseObject = JSON.parseObject(param);

        if (!parseObject.containsKey("sampleNo")) {
            throw new ServiceException("样衣编码必填");
        }
        String sampleNo = parseObject.getString("sampleNo");

        SampleClothingLocal sampleClothingLocal = biz.queryByModel(SampleClothingLocalQueryDto.builder().sampleNo(sampleNo).build());
        if (sampleClothingLocal == null) {
            return null;
        }
        SampleClothingLocalGetVo sampleClothingLocalGetVo = getSampleClothingLocalGetVo(sampleClothingLocal);

        SampleClothingLoan sampleClothingLoan = sampleClothingLoanBiz.queryByModel(SampleClothingLoanQueryDto.builder()
                .sampleNo(sampleNo).loanStatus(LendStatus.BORROW.getCode()).build());
        if (ObjectUtil.isNotEmpty(sampleClothingLoan)) {
            sampleClothingLocalGetVo.setLoanPersonName(sampleClothingLoan.getLoanPersonName());
        }

        return sampleClothingLocalGetVo;
    }


    /**
     * 查询借出列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    @Override
    public List<SampleClothingLocalGetVo> queryLendList(SampleClothingLocalQueryDto querySampleClothingLocalDto) {

        if (StrUtil.isNotBlank(querySampleClothingLocalDto.getSampleNo())) {
            SampleClothingLocal sampleClothingLocal = biz.queryByModel(SampleClothingLocalQueryDto.builder().sampleNo(querySampleClothingLocalDto.getSampleNo()).build());
            if (ObjectUtil.isEmpty(sampleClothingLocal)) {
                throw new ServiceException("请核对，样衣未入库，无法归还操作");
            }
            if (sampleClothingLocal.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
                throw new ServiceException("请核对，样衣已出库，无法归还操作!");
            }
            if (sampleClothingLocal.getStatus().equals(StockStatus.RETURN.getCode())) {
                throw new ServiceException("请核对，样衣已归还，请勿重复归还!");
            }
        }

        List<SampleClothingLocalGetVo> localGetVos = this.queryList(querySampleClothingLocalDto);
        if (localGetVos == null) {
            return null;
        }

        //归还扫码借出列表特殊处理信息
        List<String> sampleNoList = localGetVos.stream().map(SampleClothingLocalGetVo::getSampleNo).toList();
        List<SampleClothingLoan> sampleClothingLoans = sampleClothingLoanBiz.queryList(SampleClothingLoanQueryDto.builder()
                .loanPersonId(LoginHelper.getUserId())
                .sampleNoList(sampleNoList)
                .build());
        if (CollUtil.isEmpty(sampleClothingLoans)) {
            throw new ServiceException("请核对,您不是借出人,无法归还操作");
        }

        //需要过滤的数据，只有借出的轨迹链的人才可以归还
        Map<String, List<SampleClothingLoan>> loanGroup = sampleClothingLoans.stream().collect(Collectors.groupingBy(SampleClothingLoan::getSampleNo));
        List<SampleClothingLocalGetVo> filterGetVoList = new ArrayList<>();

        localGetVos.forEach(f -> {

            //样衣针对借出表是一对多的关系，按照创建时间正序查询，就可以查到随第一个借出的
            List<SampleClothingLoan> clothingLoans = loanGroup.get(f.getSampleNo());
            //过滤是是否支持当前登录人扫码归还(如果没有借出人则说明不是支持归还的)
            if (CollUtil.isNotEmpty(clothingLoans)) {
                Optional<SampleClothingLoan> clothingLoan = clothingLoans.stream().min(Comparator.comparing(SampleClothingLoan::getCreateTime));
                if (clothingLoan.isPresent()) {
                    //借出归还处理
                    SampleClothingLoan sampleClothingLoan = clothingLoan.get();
                    f.setReturnTime(sampleClothingLoan.getReturnTime());
                    f.setLoanPersonDate(sampleClothingLoan.getCreateTime());
                    f.setLoanPersonId(sampleClothingLoan.getLoanPersonId());
                    f.setLoanPersonName(sampleClothingLoan.getLoanPersonName());
                }
                //只返回支持当前登录人扫码归还的数据
                filterGetVoList.add(f);
            }
        });


        return filterGetVoList;
    }

    /**
     * 借出列表
     *
     * @param querySampleClothingLocalDto 查询参数
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    @Override
    public List<SampleClothingLocalGetVo> queryLoanOutList(SampleClothingLocalQueryDto querySampleClothingLocalDto) {
        List<SampleClothingLocalGetVo> localGetVos = this.queryLendList(querySampleClothingLocalDto);
        if (CollUtil.isEmpty(localGetVos)) {
            return null;
        }

        localGetVos.forEach(this::initSampleClothingStatus);
        return localGetVos;
    }

    /**
     * 申请归还
     *
     * @param modifyDto 修改参数
     * @return {@link Boolean }
     */
    @Override
    public Boolean applyReturn(SampleClothingLocalModifyDto modifyDto) {
        if (StrUtil.isBlank(modifyDto.getId())) {
            throw new ServiceException("请选择要归还的样衣");
        }
        SampleClothingLocal sampleClothingLocal = biz.queryById(modifyDto.getId());
        if (sampleClothingLocal == null) {
            throw new ServiceException("请核对，样衣不存在");
        }

        if (!StockStatus.RETURNING.getCode().equals(sampleClothingLocal.getStatus())) {
            throw new ServiceException("请核对，样衣状态不是归还中");
        }
        // 更改状态
        Integer status = StockStatus.RETURN.getCode();
        Integer stockCode = StockStatus.STOCK.getCode();
        biz.updateById(sampleClothingLocal.setStatus(stockCode));

        //新增入库记录
        SampleClothingFlowLogAddDto flowLogAddDto = BeanUtil.copyProperties(sampleClothingLocal, SampleClothingFlowLogAddDto.class);
        QueryWrapper<SampleClothingFlowLog> logQueryWrapper = new QueryWrapper<>();
        logQueryWrapper.eq("status", List.of(StockStatus.RETURN.getCode(), StockStatus.STOCK.getCode()));
        //编号变更(递增)
        long count = sampleClothingFlowLogBiz.count(logQueryWrapper) + 1;

        flowLogAddDto.setStatus(status)
                .setLogCode("RK" + String.format("%04d", count))
                .setCreator(null)
                .setCreateTime(null)
                .setCreateName(null)
                .setUpdater(null)
                .setUpdateTime(null)
                .setUpdateName(null);
        sampleClothingFlowLogBiz.add(flowLogAddDto);


        //归还则回滚借出表的数据
        List<SampleClothingLoan> clothingLoans = sampleClothingLoanBiz.queryList(SampleClothingLoanQueryDto.builder()
                .sampleNo(sampleClothingLocal.getSampleNo()).build());
        clothingLoans.forEach(f -> f.setLoanStatus(LendStatus.RETURN.getCode()));

        //归还校验库位是否有被禁用
        WarehouseLocal warehouseLocal = warehouseLocalBiz.queryByModel(WarehouseLocalQueryDto.builder()
                .localCode(sampleClothingLocal.getLocalCode()).build());
        if (warehouseLocal == null) {
            throw new ServiceException("库位查询不到");
        }
        if (!warehouseLocal.getStatus()) {
            throw new ServiceException(warehouseLocal.getLocalCode() + " 库位被禁用");
        }
        return sampleClothingLoanBiz.updateBatchById(clothingLoans);
    }


    /**
     * 查询样衣详情
     *
     * @param id
     * @return
     */
    @Override
    public SampleClothingLocalGetVo queryById(String id) {

        //查询详情
        SampleClothingLocal sampleClothingLocal = biz.queryById(id);
        if (ObjectUtil.isEmpty(sampleClothingLocal)) {
            return null;
        }

        SampleClothingLocalGetVo localGetVo = getSampleClothingLocalGetVo(sampleClothingLocal);

        // 样衣状态
        initSampleClothingStatus(localGetVo);

        return localGetVo;
    }

    /**
     * 样衣状态初始化
     *
     * @param localGetVo 样衣详情
     */
    private void initSampleClothingStatus(SampleClothingLocalGetVo localGetVo) {
        Integer status = localGetVo.getStatus();
        if (status == null) {
            return;
        }

        switch (status) {
            case 3: // StockStatus.LEND.getCode()
                localGetVo.setStatusName("未归还");
                break;
            case 4: // StockStatus.RETURN.getCode()
                localGetVo.setStatusName("已归还");
                break;
            case 8: // StockStatus.RETURNING.getCode()
                localGetVo.setStatusName("申请样衣归还");
                break;
            default:
                localGetVo.setStatusName(StockStatus.getNameByCode(status));
                break;
        }
    }

    /**
     * 获取样衣详情
     *
     * @param sampleClothingLocal
     * @return
     */
    private SampleClothingLocalGetVo getSampleClothingLocalGetVo(SampleClothingLocal sampleClothingLocal) {
        if (ObjectUtil.isEmpty(sampleClothingLocal)) {
            throw new ServiceException("未找到该样衣");
        }
        SampleClothingLocalGetVo localGetVo = SampleClothingLocalMapper.INSTANCE.entity2Vo(sampleClothingLocal);
        initListResult(Collections.singletonList(localGetVo));

        //查看样衣位置
        SampleClothingFlowLogQueryDto logQueryDto = SampleClothingFlowLogQueryDto.builder().build();
        logQueryDto.setSampleNo(sampleClothingLocal.getSampleNo());
        SampleClothingFlowLog clothingFlowLog = sampleClothingFlowLogBiz.queryByModel(logQueryDto);
        //最后操作人部门名称
        String creator = clothingFlowLog.getCreator();
        AccountUserViewDto userViewDto = accountUserClient.getUserById(creator);
        AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());
        if (ObjectUtil.isNotEmpty(accountDept) && ObjectUtil.isNotEmpty(clothingFlowLog)) {
            if (ObjectUtil.isNotEmpty(userViewDto)) {
                localGetVo.setPosition(clothingFlowLog.getCreateName() + "/" + userViewDto.getPhone() + "/" + accountDept.getName());
            } else {
                localGetVo.setPosition(clothingFlowLog.getCreateName() + "/" + accountDept.getName());
            }
            //操作人所在部门
            //操作时间
            localGetVo.setOperateTime(clothingFlowLog.getCreateTime());
        }


        return localGetVo;
    }

    /**
     * 查询样衣详情
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    private SampleClothingLocalQueryDto queryInit(SampleClothingLocalQueryVo querySampleClothingLocalVo) {
        //1、信息转换处理
        SampleClothingLocalQueryDto querySampleClothingLocalDto = SampleClothingLocalMapper.INSTANCE.queryVo2Dto(querySampleClothingLocalVo);

        //2 远程查询符合条件的款式
        if (StrUtil.isNotBlank(querySampleClothingLocalVo.getModelCode())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getStyleClassifyName())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getBrandId())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getStageDictionaryDetailCode())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getLikeModelCode())) {
            ModelQueryDto queryDto = ModelQueryDto.builder().build();
            BeanUtil.copyProperties(querySampleClothingLocalVo, queryDto);
            queryDto.setLikeModelCode(querySampleClothingLocalVo.getLikeModelCode());
            List<ModelViewDto> modelViewDtos = productModelClient.queryList(queryDto);
            if (CollUtil.isEmpty(modelViewDtos)) {
                return null;
            }
            List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
            querySampleClothingLocalDto.setModelIdList(modelIdList);
        }

        //查询时间区间
        if (CollUtil.isNotEmpty(querySampleClothingLocalVo.getQueryCreateTime()) && querySampleClothingLocalVo.getQueryCreateTime().size() == 2) {
            LocalDateTime startCreateTime = LocalDateTime.parse(querySampleClothingLocalVo.getQueryCreateTime().get(0) + " 00:00:00", DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));
            LocalDateTime endCreateTime = LocalDateTime.parse(querySampleClothingLocalVo.getQueryCreateTime().get(1) + " 23:59:59", DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD_HH_MM_SS));
            querySampleClothingLocalDto.setStartCreateTime(startCreateTime);
            querySampleClothingLocalDto.setEndCreateTime(endCreateTime);
        }


        //2.2 仓库、库区查询 库位id
        if (StrUtil.isNotBlank(querySampleClothingLocalVo.getWarehouseCode())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getAreaCode())
                || StrUtil.isNotBlank(querySampleClothingLocalVo.getAreaId())) {
            WarehouseLocalQueryDto localQueryDto = WarehouseLocalQueryDto.builder()
                    .id(querySampleClothingLocalVo.getLocalId())
                    .localCode(querySampleClothingLocalVo.getLocalCode())
                    .areaId(querySampleClothingLocalVo.getAreaId())
                    .areaCode(querySampleClothingLocalVo.getAreaCode())
                    .warehouseId(querySampleClothingLocalVo.getWarehouseId())
                    .warehouseCode(querySampleClothingLocalVo.getWarehouseCode())
                    .build();
            List<String> localIdList = warehouseLocalService.queryLocalIdList(localQueryDto);
            if (localIdList == null) {
                return null;
            }
            querySampleClothingLocalDto.setLocalIdList(localIdList);
        }
        return querySampleClothingLocalDto;
    }

    /**
     * 初始化返回集合
     *
     * @param getVoList
     */
    private void initListResult(List<SampleClothingLocalGetVo> getVoList) {
        //4.1 查询款组装数据
        List<String> modelIdList = getVoList.stream().map(SampleClothingLocalGetVo::getModelId).distinct().toList();
        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap;
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        } else {
            modelViewDtoMap = new HashMap<>();
        }

        //4.2 查询样衣尺码颜色数据
        List<String> sampleNoList = getVoList.stream().map(SampleClothingLocalGetVo::getSampleNo).toList();
        List<ModelDetailBarcode> modelDetailBarcodes = modelDetailBarcodeBiz.queryList(ModelDetailBarcodeQueryDto.builder()
                .sampleNoList(sampleNoList).build());
        Map<String, ModelDetailBarcode> detailBarcodeMap = modelDetailBarcodes.stream().collect(Collectors
                .toMap(ModelDetailBarcode::getSampleNo, Function.identity()));

        //4.3 库区数据
        List<String> localIdList = getVoList.stream().map(SampleClothingLocalGetVo::getLocalId).toList();

        //4.4 根据库位id反查仓库、库区数据(需要反查一下数据)
        HashMap<String, HashMap<String, String>> warehouseMap = warehouseLocalService.queryWarehouseMap(WarehouseLocalQueryDto.builder()
                .idList(localIdList).build());

        //4.5 组装数据
        for (SampleClothingLocalGetVo localGetVo : getVoList) {
            //控制按钮(1:查看轨迹,打印|2:查看轨迹)
            localGetVo.setBtnsStatus("2");

            //状态
            localGetVo.setStatusName(StockStatus.getNameByCode(localGetVo.getStatus()));
            if (localGetVo.getStatus().equals(StockStatus.STOCK.getCode())) {
                localGetVo.setStatusName_color("green");
            } else if (localGetVo.getStatus().equals(StockStatus.LEND.getCode())) {
                localGetVo.setStatusName_color("orange");
            } else if (localGetVo.getStatus().equals(StockStatus.OUTBOUND.getCode())) {
                localGetVo.setStatusName_color("yellow");
            } else if (localGetVo.getStatus().equals(StockStatus.RETURN.getCode())) {
                localGetVo.setStatusName_color("blue");
            } else if (localGetVo.getStatus().equals(StockStatus.BOXIN.getCode())) {
                localGetVo.setStatusName_color("cyan");
                localGetVo.setBtnsStatus("1");
            } else if (localGetVo.getStatus().equals(StockStatus.SCRAP.getCode())) {
                localGetVo.setStatusName_color("red");
            }

            //款数据
            if (CollUtil.isNotEmpty(modelViewDtoMap) && modelViewDtoMap.containsKey(localGetVo.getModelId())) {
                ModelViewDto modelViewDto = modelViewDtoMap.get(localGetVo.getModelId());
                localGetVo.setModelCode(modelViewDto.getModelCode());
                localGetVo.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                localGetVo.setBrandName(modelViewDto.getBrandName());
                localGetVo.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                localGetVo.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                localGetVo.setSexDictionaryDetailName(modelViewDto.getSexDictionaryDetailName());
                localGetVo.setUdClothingDictionaryDetailName(modelViewDto.getUdClothingDictionaryDetailName());
                localGetVo.setKnitWovenDictionaryDetailName(modelViewDto.getKnitWovenDictionaryDetailName());
                localGetVo.setImgUrlList(modelViewDto.getImgUrlList());
                localGetVo.setProductLine(modelViewDto.getProductLine());
            }

            //颜色尺码
            ModelDetailBarcode modelDetailBarcode = detailBarcodeMap.get(localGetVo.getSampleNo());
            if (ObjectUtil.isNotEmpty(modelDetailBarcode)) {
                localGetVo.setColorName(modelDetailBarcode.getColorName());
                localGetVo.setMeasure(modelDetailBarcode.getMeasure());
                localGetVo.setArticleNo(modelDetailBarcode.getArticleNo());
            }

            //库区数据
            HashMap<String, String> hashMap = warehouseMap.get(localGetVo.getLocalId());
            if (hashMap != null) {
                localGetVo.setWarehouseCode(hashMap.get("warehouseCode"));
                localGetVo.setWarehouseName(hashMap.get("warehouseName"));
                localGetVo.setAreaCode(hashMap.get("areaCode"));
                localGetVo.setAreaName(hashMap.get("areaName"));
                localGetVo.setLocalName(hashMap.get("localName"));
            }
            localGetVo.setLoanPersonId(LoginHelper.getUserId());
            localGetVo.setLoanPersonName(LoginHelper.getUsername());

            //装箱二维码组装
            localGetVo.setPackingCodeQr(ScanCodeType.SC.getCode() + localGetVo.getPackingCode());
        }
    }

    /**
     * 装箱
     *
     * @param putVo
     * @return
     */
    @Transactional
    @Override
    public Boolean packing(SampleClothingLocalPutVo putVo) {
        //1.查询出需要装箱的样衣信息
        List<SampleClothingLocal> sampleClothingLocals = biz.queryList(SampleClothingLocalQueryDto.builder()
                .idList(putVo.getIdList()).build());
        if (CollUtil.isEmpty(sampleClothingLocals)) {
            throw new ServiceException("未查询到需要装箱的样衣信息");
        }

        //2.判断是否有非库内状态的样衣
        List<SampleClothingLocal> sclqList = new ArrayList<>();
        for (SampleClothingLocal scl : sampleClothingLocals) {
            //入库状态和归还状态可以装箱
            if (!Objects.equals(scl.getStatus(), StockStatus.STOCK.getCode())
                    && !Objects.equals(scl.getStatus(), StockStatus.RETURN.getCode())) {
                throw new ServiceException("存在非库内状态的样衣,无法装箱,样衣号=" + scl.getSampleNo());
            }

            String packingCode = this.genPackingCode(scl.getModelId());
            scl.setPackingCode(packingCode);
            scl.setStatus(StockStatus.BOXIN.getCode());
            scl.setPackerId(LoginHelper.getUserId());
            scl.setPackingTime(LocalDateTime.now());
            scl.setPackerName(LoginHelper.getUsername());
            sclqList.add(scl);
        }

        //4.保存查询轨迹记录信息
        this.operateLog(sclqList, StockStatus.BOXIN.getCode());

        //5.更新装箱数据状态
        return biz.updateBatchById(sclqList);
    }

    /**
     * 生成装箱码
     *
     * @param modelId
     * @return
     */
    private String genPackingCode(String modelId) {
        if (modelId == null) {
            throw new ServiceException("modelId为空");
        }
        ModelViewDto modelViewDto = productModelClient.queryById(modelId);
        if (modelViewDto == null) {
            throw new ServiceException("没有找到对应的款式信息");
        }
        String brandName = modelViewDto.getBrandName();
        if (StrUtil.isBlank(brandName)) {
            throw new ServiceException("品牌名称为空，无法生成装箱码");
        }
        String brandInitial = getBrandInitial(brandName);
        if (StrUtil.isBlank(brandInitial)) {
            throw new ServiceException("品牌首字母获取失败");
        }
        String currDate = DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN);
        String redisKey = GlobalConstants.GLOBAL_REDIS_KEY + RedisConstant.PACKING_CODE_NUM + brandInitial + currDate;
        long val = RedisUtils.incrAtomicValue(redisKey);
        String serial = String.format("%04d", val); // 补齐四位流水
        String packingCode = brandInitial + currDate + serial;
        // 一天后过期
        RedisUtils.expire(redisKey, Duration.ofDays(1));
        return packingCode;
    }

    /**
     * 获取品牌码前缀：
     * 规则：从左到右遍历品牌名，遇汉字取拼音首字母，遇英文字母或数字直接取大写，累计两个有效字母后停止。
     *
     * @param brandName 品牌名称
     * @return 品牌码前缀
     */
    private String getBrandInitial(String brandName) {
        if (StrUtil.isBlank(brandName)) {
            throw new ServiceException("品牌名称为空，无法生成品牌码前缀");
        }
        String trimmed = brandName.trim();
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = 0; i < trimmed.length() && count < 2; i++) {
            char c = trimmed.charAt(i);
            if (String.valueOf(c).matches("[\u4e00-\u9fa5]")) {
                // 汉字，取拼音首字母
                String py = PinyinUtil.getFirstLetter(String.valueOf(c), "");
                if (StrUtil.isNotBlank(py)) {
                    sb.append(py.toUpperCase());
                    count++;
                }
            } else if (Character.isLetterOrDigit(c)) {
                // 英文或数字，直接取大写
                sb.append(Character.toUpperCase(c));
                count++;
            } // 其他字符跳过
        }
        if (sb.length() == 0) {
            throw new ServiceException("品牌名称无有效字符，无法生成品牌码前缀");
        }
        return sb.toString();
    }

    /**
     * 新增轨迹记录
     *
     * @param status     状态(1-入库 2-出库 3-借出 4-归还 5-装箱 6-报废)
     * @param addDtoList
     * @return
     */
    private Boolean operateLog(List<SampleClothingLocal> addDtoList, Integer status) {
        List<SampleClothingFlowLogAddDto> flowLogAddDtoList = new ArrayList<>();

        //初始化的数据
        addDtoList.forEach(addDto -> {
            SampleClothingFlowLogAddDto flowLogAddDto = new SampleClothingFlowLogAddDto();
            BeanUtil.copyProperties(addDto, flowLogAddDto);
            flowLogAddDto.setStatus(status);
            flowLogAddDtoList.add(flowLogAddDto);
        });

        return sampleClothingFlowLogBiz.batchAdd(flowLogAddDtoList);
    }

    /**
     * 库存明细操作
     *
     * @param
     * @return
     */
    @Transactional
    @Override
    public Boolean inventoryDetailsOpera(SampleClothingLocalPutVo putVo) {
        //1.获取样衣信息
        List<SampleClothingLocal> sampleClothingLocals = biz.queryList(SampleClothingLocalQueryDto.builder()
                .idList(putVo.getIdList())
                .build());
        if (CollUtil.isEmpty(sampleClothingLocals)) {
            throw new ServiceException("样衣信息不存在");
        }

        //2.判断是否有非状态内操作的样衣数据
        for (SampleClothingLocal scl : sampleClothingLocals) {
            StockStatus stockStatus = StockStatus.getByCode(putVo.getStatus());
            if (stockStatus == null) {
                throw new ServiceException("无效的样衣状态操作");
            }
            checkStatus(stockStatus, scl);
            //如果是归还和移库状态则更新样衣为入库状态
            if (Objects.equals(StockStatus.MOVING.getCode(), putVo.getStatus())
                    || Objects.equals(StockStatus.RETURN.getCode(), putVo.getStatus())) {
                scl.setStatus(StockStatus.STOCK.getCode());
            } else {
                scl.setStatus(putVo.getStatus());
            }

            if (StrUtil.isNotBlank(putVo.getLocalId())) {
                scl.setLocalId(putVo.getLocalId());
                WarehouseLocal warehouseLocal = warehouseLocalBiz.queryById(putVo.getLocalId());
                scl.setLocalCode(warehouseLocal.getLocalCode());
            }
        }

        //3.保存操作轨迹记录
        this.operateLog(sampleClothingLocals, putVo.getStatus());

        //4.更新样衣信息
        boolean updateBatchById = biz.updateBatchById(sampleClothingLocals);

        if (Objects.equals(StockStatus.OUTBOUND.getCode(), putVo.getStatus())) {
            eventPublisher.publishEvent(new SampleClothingStockEvent(this, sampleClothingLocals.stream().map(a -> a.getModelId()).collect(Collectors.toSet()), LocalDateTime.now()));
        }

        return updateBatchById;
    }

    private static void checkStatus(StockStatus stockStatus, SampleClothingLocal scl) {
        List<Integer> statusList = new ArrayList<>();
        switch (stockStatus) {
            //入库操作(出库|报废|借出状态)
            case STOCK:
                stock(scl, statusList);
                break;
            //出库操作(入库|归还|装箱状态)
            case OUTBOUND:
                outbound(scl, statusList);
                break;
            //借出操作(入库|归还状态)
            case LEND:
                lend(scl, statusList);
                break;
            //归还操作(借出状态)
            case RETURN:
                verifyReturn(scl);
                break;
            //装箱操作(入库|归还状态)
            case BOXIN:
                boxin(scl);
                break;
            //报废操作(装箱|入库|归还状态)
            case SCRAP:
                scrap(scl, statusList);
                break;
            //移库操作(入库|归还状态)
            case MOVING:
                moving(scl, statusList);
                break;
            default:
                throw new ServiceException("样衣状态操作不支持");
        }
    }

    /**
     * 归还操作(借出状态) 校验
     * @param scl
     */
    private static void verifyReturn(SampleClothingLocal scl) {
        if (!Objects.equals(StockStatus.LEND.getCode(), scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非借出状态无法归还");
        }
    }

    /**
     * 装箱操作(入库|归还状态)
     * @param scl
     */
    private static void boxin(SampleClothingLocal scl) {
        if ((!Objects.equals(StockStatus.STOCK.getCode(), scl.getStatus())
                && !Objects.equals(StockStatus.RETURN.getCode(), scl.getStatus()))) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非入库|归还状态无法装箱");
        }
    }

    /**
     * 移库操作(入库|归还状态)
     * @param scl
     * @param statusList
     */
    private static void moving(SampleClothingLocal scl, List<Integer> statusList) {
        statusList.add(StockStatus.STOCK.getCode());
        statusList.add(StockStatus.RETURN.getCode());
        if (!statusList.contains(scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非入库|归还状态无法移库");
        }
    }

    /**
     * 报废操作(装箱|入库|归还状态)
     * @param scl
     * @param statusList
     */
    private static void scrap(SampleClothingLocal scl, List<Integer> statusList) {
        statusList.add(StockStatus.STOCK.getCode());
        statusList.add(StockStatus.RETURN.getCode());
        statusList.add(StockStatus.BOXIN.getCode());
        if (!statusList.contains(scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "装箱|入库|归还状态无法报废");
        }
    }

    /**
     * 借出操作(入库|归还状态)
     * @param scl
     * @param statusList
     */
    private static void lend(SampleClothingLocal scl, List<Integer> statusList) {
        statusList.add(StockStatus.STOCK.getCode());
        statusList.add(StockStatus.RETURN.getCode());
        if (!statusList.contains(scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非入库|归还状态无法借出");
        }
    }

    /**
     * 出库状态
     * @param scl
     * @param statusList
     */
    private static void outbound(SampleClothingLocal scl, List<Integer> statusList) {
        statusList.add(StockStatus.STOCK.getCode());
        statusList.add(StockStatus.RETURN.getCode());
        statusList.add(StockStatus.BOXIN.getCode());
        if (!statusList.contains(scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非入库|归还|装箱状态无法出库");
        }
    }

    /**
     * 入库状态
     * @param scl
     * @param statusList
     */
    private static void stock(SampleClothingLocal scl, List<Integer> statusList) {
        statusList.add(StockStatus.OUTBOUND.getCode());
        statusList.add(StockStatus.SCRAP.getCode());
        statusList.add(StockStatus.LEND.getCode());
        if (!statusList.contains(scl.getStatus())) {
            throw new ServiceException("样衣编号:" + scl.getSampleNo() + "非出库|报废|借出状态无法入库");
        }
    }

    /**
     * 根据样衣号查询样衣信息
     */
    @Override
    public List<SampleClothingLocalGetVo> queryBySampleNoForApp(SampleClothingLocalQueryVo queryVo) {
        //1、查询样衣信息
        List<SampleClothingLocal> sampleClothingLocalList = biz.queryList(SampleClothingLocalQueryDto.builder()
                .sampleNo(queryVo.getSampleNo())
                .status(queryVo.getStatus())
                .statusList(queryVo.getStatusList())
                .localCode(queryVo.getLocalCode())
                .isPackingQuery(queryVo.getIsPackingQuery())
                .build());
        if (CollUtil.isEmpty(sampleClothingLocalList)) {
            throw new ServiceException("没有符合操作的样衣数据");
        }

        //2、初始化样衣信息
        List<SampleClothingLocalGetVo> sampleClothingLocalGetVoList = new ArrayList<>();
        sampleClothingLocalList.forEach(sampleClothingLocal -> {
            sampleClothingLocalGetVoList.add(getSampleClothingLocalGetVo(sampleClothingLocal));
        });

        return sampleClothingLocalGetVoList;
    }

    /**
     * 批量绑定
     *
     * @param postVo
     * @return
     */
    @Override
    public Boolean batchBinding(SampleClothingLocalPostAppVo postVo) {
        //1.查询可以装箱的样衣信息
        List<SampleClothingLocal> sclList = biz.queryList(SampleClothingLocalQueryDto.builder()
                .sampleNoList(postVo.getSampleNoList())
                .status(StockStatus.STOCK.getCode())
                .build());
        if (CollUtil.isEmpty(sclList)) {
            throw new ServiceException("样衣非入库状态不可装箱");
        }

        //2.初始化需要装箱的样衣信息
        sclList.forEach(sampleClothingLocal -> {
            sampleClothingLocal.setStatus(StockStatus.BOXIN.getCode());
            sampleClothingLocal.setPackingCode(postVo.getPackingCode());
            sampleClothingLocal.setPackingTime(LocalDateTime.now());
            sampleClothingLocal.setPackerId(LoginHelper.getUserId());
            sampleClothingLocal.setPackerName(LoginHelper.getUsername());
        });

        //3.保存操作轨迹记录
        this.operateLog(sclList, StockStatus.BOXIN.getCode());

        //4.批量更新装箱数据
        return biz.batchUpdateByDo(sclList);
    }

    /**
     * 批量报废
     *
     * @param postVo
     * @return
     */
    @Override
    public Boolean batchScrap(SampleClothingLocalPostAppVo postVo) {
        //1.查询可以报废的样衣信息
        List<SampleClothingLocal> sclList = biz.queryList(SampleClothingLocalQueryDto.builder()
                .sampleNoList(postVo.getSampleNoList())
                .statusList(Arrays.asList(StockStatus.STOCK.getCode(), StockStatus.RETURN.getCode(), StockStatus.BOXIN.getCode()))
                .build());
        if (CollUtil.isEmpty(sclList)) {
            throw new ServiceException("样衣存在非装箱|入库|归还状态无法报废");
        }

        //2.初始化报废数据
        sclList.forEach(sampleClothingLocal -> {
            sampleClothingLocal.setStatus(StockStatus.SCRAP.getCode());
        });

        //3.保存操作轨迹记录
        this.operateLog(sclList, StockStatus.SCRAP.getCode());

        //4.批量更新报废数据
        return biz.batchUpdateByDo(sclList);
    }
}
