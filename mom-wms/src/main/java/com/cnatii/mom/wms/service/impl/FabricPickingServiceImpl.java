package com.cnatii.mom.wms.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.CropInstructFormClient;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.PickingStatus;
import com.cnatii.mom.common.enums.crop.SpreaderStatus;
import com.cnatii.mom.common.enums.wms.OrderFrom;
import com.cnatii.mom.common.enums.wms.OutType;
import com.cnatii.mom.common.enums.wms.RelaxClothStatus;
import com.cnatii.mom.common.enums.wms.SendStatus;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.client.ProductCropPlanTimesClient;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanTimesQueryDto;
import com.cnatii.mom.common.product.dto.view.*;
import com.cnatii.mom.common.wms.dto.add.*;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingViewDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.wms.biz.*;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.mapper.FabricPickingDetailMapper;
import com.cnatii.mom.wms.mapper.FabricPickingMapper;
import com.cnatii.mom.wms.service.FabricPickingService;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 面料领料单 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Slf4j
@Transactional(rollbackFor = Exception.class)
@Service
public class FabricPickingServiceImpl implements FabricPickingService {

    @Resource
    private FabricPickingBiz fabricPickingBiz;

    @Resource
    private OutReceiptBiz outReceiptBiz;

    @Resource
    private StockReceiptBiz stockReceiptBiz;

    @Resource
    private RelaxClothBiz relaxClothBiz;

    @Resource
    private FabricPickingDetailBiz fabricPickingDetailBiz;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private CropInstructFormClient cropInstructFormClient;

    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private ProductCropPlanTimesClient productCropPlanTimesClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private FabricPickingHeaderBiz fabricPickingHeaderBiz;

    @Resource
    private RelaxClothDetailBiz relaxClothDetailBiz;

    @Resource
    private ProductModelClient modelClient;

    @Override
    public boolean add(FabricPickingAddDto fabricPickingAddDto) {

        boolean flag = fabricPickingBiz.add(fabricPickingAddDto);
        if (!flag) {
            throw new ServiceException("保存领料单失败");
        }

        boolean flagBatch = fabricPickingDetailBiz.batchAdd(fabricPickingAddDto.getFabricPickingDetailAddDtoList());
        if (!flagBatch) {
            throw new ServiceException("保存领料单明细失败");
        }
        return flagBatch;
    }

    /**
     * 添加批料
     *
     * @param fabricPickingAddDtoList 织物拣选添加到列表中
     * @return boolean
     * @author lifuhao
     * @date 2024/08/09 09:53:17
     */
    @Override
    public boolean addBatchMaterial(List<FabricPickingAddDto> fabricPickingAddDtoList) {
        // 裁剪任务下发领料单 都是一个领料单对应一个领料单明细 先初始化一下数据
        fabricPickingAddDtoList.forEach(this::handle);

        //查询已领过料的数据
        List<String> instructFormIdList = fabricPickingAddDtoList.stream().map(FabricPickingAddDto::getInstructFormId).toList();
        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().instructFormIdList(instructFormIdList).build());

        //校验是否全部领过料
        List<FabricPickingAddDto> fabricPickingAddDtos = fabricPickingAddDtoList;
        if (CollUtil.isNotEmpty(fabricPickings)) {
            if (fabricPickings.size() == fabricPickingAddDtoList.size()) {
                return true;
            }

            List<String> instructFormIds = fabricPickings.stream().map(FabricPicking::getInstructFormId).toList();
            fabricPickingAddDtos = fabricPickingAddDtoList.stream().filter(f -> !instructFormIds.contains(f.getInstructFormId())).toList();
        }

        //保存数据
        List<FabricPickingAddDto> fabricPickingList = fabricPickingBiz.batchAdd(fabricPickingAddDtos);
        if (CollectionUtil.isEmpty(fabricPickingList)) {
            return false;
        }

        List<String> materialCodeList = new ArrayList<>();
        List<String> modelIdList = new ArrayList<>();
        fabricPickingList.forEach(fabricPickingAddDto -> {
            modelIdList.add(fabricPickingAddDto.getModelId());
            fabricPickingAddDto.getFabricPickingDetailAddDtoList().forEach(fabricPickingDetailAddDto -> {
                materialCodeList.add(fabricPickingDetailAddDto.getMaterialCode());
            });
        });

        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity(), (k1, k2) -> k1));
        }
        // 获取bom数据 判断是否有松布时间 有时间则生成松布任务单
        Map<String, List<ModelBomViewDto>> modelBomMap = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).materialCodeList(materialCodeList).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            modelBomMap = modelBomViewDtos.stream().filter(m -> m.getLooseFabricTiming() != null).collect(Collectors.groupingBy(m -> m.getModelId() + "_" + m.getMaterialCode() + "_" + m.getEscmPartCode()));
        }

        fabricPickingList.stream().forEach(fabricPickingAddDto -> {
            fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream().forEach(fabricPickingDetailAddDto -> {
                fabricPickingDetailAddDto.setFabricPickingId(fabricPickingAddDto.getId());
            });
        });

        List<OutReceiptAddDto> addOutReceiptDtoList = new ArrayList<>();
        Map<String, RelaxClothAddDto> relaxClothMap = new HashMap<>();
        Map<String, List<ModelBomViewDto>> finalModelBomMap = modelBomMap;
        Map<String, ModelViewDto> finalModelViewDtoMap = modelViewDtoMap;

        // 根据款+颜色+国家+物料编码分组,要做汇总
        Map<String, List<FabricPickingAddDto>> fabricPickingMap = fabricPickingList.stream().filter(f -> f.getInstructFormId() != null)
                .collect(Collectors.groupingBy(f -> f.getModelCode() + "-" + f.getColor() + "-" + f.getCountry() + "-" + f.getFabricPickingDetailAddDtoList().get(0).getMaterialCode()));

        fabricPickingMap.forEach((k, v) -> {
            BigDecimal appCodeAll = new BigDecimal("0");
            for (FabricPickingAddDto fabricPickingAddDto : v) {
                BigDecimal appCode = fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream()
                        .filter(f -> f.getAppCode() != null)
                        .map(FabricPickingDetailAddDto::getAppCode)
                        .reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2, BigDecimal.ROUND_HALF_UP);
                appCodeAll = appCodeAll.add(appCode);
            }

            FabricPickingAddDto fabricPickingAddDto = v.get(0);
            if (CollUtil.isNotEmpty(fabricPickingAddDtoList)) {
                fabricPickingAddDto.setPickingTime(fabricPickingAddDtoList.get(0).getPickingTime());
            }
            FabricPickingDetailAddDto fabricPickingDetailAddDto = fabricPickingAddDto.getFabricPickingDetailAddDtoList().get(0);

            // 生成领料单汇总表主表数据
            FabricPickingHeaderAddDto fabricPickingHeaderAddDto = new FabricPickingHeaderAddDto();
            fabricPickingHeaderAddDto.setModelId(fabricPickingAddDto.getModelId());
            fabricPickingHeaderAddDto.setModelCode(fabricPickingAddDto.getModelCode());
            fabricPickingHeaderAddDto.setMaterialCode(fabricPickingDetailAddDto.getMaterialCode());
            fabricPickingHeaderAddDto.setMaterialName(fabricPickingDetailAddDto.getMaterialName());
            fabricPickingHeaderAddDto.setColor(fabricPickingAddDto.getColor());
            fabricPickingHeaderAddDto.setArticleNo(fabricPickingAddDto.getArticleNo());
            fabricPickingHeaderAddDto.setStatus(0);
            fabricPickingHeaderAddDto.setInventoryUnit(fabricPickingDetailAddDto.getInventoryUnit());
            fabricPickingHeaderAddDto.setAppNumber(appCodeAll);
            fabricPickingHeaderAddDto.setPickingTime(fabricPickingAddDto.getPickingTime());
            fabricPickingHeaderAddDto.setWorkshop("配套部");
            FabricPickingHeader fabricPickingHeader = fabricPickingHeaderBiz.addByDto(fabricPickingHeaderAddDto);

            for (FabricPickingAddDto pickingAddDto : v) {
                pickingAddDto.setFabricPickingHeaderId(fabricPickingHeader.getId());
            }
            fabricPickingBiz.updateBatchById(FabricPickingMapper.INSTANCE.addDtoList2Entity(v));

            fabricPickingAddDto.setFabricPickingHeaderId(fabricPickingHeader.getId());
            // 这里只是借用这个字段放个值，无逻辑！！！
            fabricPickingAddDto.setAppNumber(appCodeAll);
            // 处理 生成仓储出库单数据
            getOutReceiptAddList(fabricPickingAddDto, fabricPickingDetailAddDto, addOutReceiptDtoList, relaxClothMap, finalModelBomMap, finalModelViewDtoMap);

        });

        handel(addOutReceiptDtoList, relaxClothMap);

        fabricPickingList.forEach(fabricPickingAddDto -> {
            boolean flagBatch = fabricPickingDetailBiz.batchAdd(fabricPickingAddDto.getFabricPickingDetailAddDtoList());
            if (!flagBatch) {
                throw new ServiceException("保存领料单明细失败");
            }
        });
        return Boolean.TRUE;
    }

    private void handel(List<OutReceiptAddDto> addOutReceiptDtoList, Map<String, RelaxClothAddDto> relaxClothMap) {
        try {
            // 处理 松布管理数据
            List<RelaxClothAddDto> relaxClothAddDtos = new ArrayList<>();
            if (CollUtil.isNotEmpty(addOutReceiptDtoList)) {
                // 保存仓储的松布任务和出库单
                List<OutReceiptViewDto> outReceiptViewDtos = outReceiptBiz.batchAdd(addOutReceiptDtoList);
                for (OutReceiptViewDto outReceiptViewDto : outReceiptViewDtos) {
                    if (relaxClothMap.containsKey(outReceiptViewDto.getOutReceiptCode())) {
                        RelaxClothAddDto relaxClothAddDto = relaxClothMap.get(outReceiptViewDto.getOutReceiptCode());
                        relaxClothAddDto.setOutReceiptId(outReceiptViewDto.getId());
                        relaxClothAddDtos.add(relaxClothAddDto);
                    }
                }
            }
            if (CollUtil.isNotEmpty(relaxClothAddDtos)) {
                relaxClothBiz.batchAdd(relaxClothAddDtos);
            }
        } catch (Exception e) {
            log.error("生成仓储出库单失败:{}", e.getMessage());
            throw new ServiceException(e.getMessage());
        }
    }

    private void handle(FabricPickingAddDto fabricPickingAddDto) {
        fabricPickingAddDto.setOrderFrom(OrderFrom.AUTO.getValue());
        fabricPickingAddDto.setStatus(SendStatus.OFFSEND.getValue());
        // 获取物料基础信息
        List<String> codes = fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream().map(FabricPickingDetailAddDto::getMaterialCode).collect(Collectors.toList());
        List<DataMaterialViewDto> dataMaterialViewDtoList = dataMaterialClient.queryByCode(codes);

        fabricPickingAddDto.getFabricPickingDetailAddDtoList().forEach(fabricPickingDetailAddDto -> {
            //数据取值与裁剪任务单的数据---> 面料单和任务单是一对一的关系
            fabricPickingDetailAddDto.setAppCode(fabricPickingAddDto.getAppNumber());
            fabricPickingDetailAddDto.setAppNumber(fabricPickingAddDto.getAppNumber());

            //更新单位信息 --> 正常来说领料单生成那边就会同步单位过来的
            if (StrUtil.isBlank(fabricPickingDetailAddDto.getInventoryUnit())) {
                if (CollectionUtil.isNotEmpty(dataMaterialViewDtoList)) {
                    dataMaterialViewDtoList.forEach(dataMaterialViewDto -> {
                        if (dataMaterialViewDto.getCode().equals(fabricPickingDetailAddDto.getMaterialCode())) {
                            fabricPickingDetailAddDto.setInventoryUnit(dataMaterialViewDto.getUnit());
                        }
                    });
                }
            }
        });
    }


    @Override
    public boolean addBatch(List<FabricPickingAddDto> fabricPickingAddDtoList) {

        fabricPickingAddDtoList.forEach(fabricPickingAddDto -> {
//
//            ProductCropPlanTimesViewDto productCropPlanTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder()
//                    .cropCode(fabricPickingAddDto.getCropCode())
//                    .eqArticleNo(fabricPickingAddDto.getArticleNo())
//                    .eqPartCode(fabricPickingAddDto.getPartCode())
//                    .cropTimes(fabricPickingAddDto.getCropTimes()).build());
//
            handle(fabricPickingAddDto);

        });

        //查询已领过料的数据
        List<String> instructFormIdList = fabricPickingAddDtoList.stream().map(FabricPickingAddDto::getInstructFormId).toList();
        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().instructFormIdList(instructFormIdList).build());

        //校验是否全部领过料
        List<FabricPickingAddDto> fabricPickingAddDtos = fabricPickingAddDtoList;
        if (CollUtil.isNotEmpty(fabricPickings)) {
            if (fabricPickings.size() == fabricPickingAddDtoList.size()) {
                return true;
            }

            List<String> instructFormIds = fabricPickings.stream().map(FabricPicking::getInstructFormId).toList();
            fabricPickingAddDtos = fabricPickingAddDtoList.stream().filter(f -> !instructFormIds.contains(f.getInstructFormId())).toList();
        }

        //保存数据
        List<FabricPickingAddDto> fabricPickingList = fabricPickingBiz.batchAdd(fabricPickingAddDtos);
        if (CollectionUtil.isEmpty(fabricPickingList)) {
            return false;
        }


        List<String> materialCodeList = new ArrayList<>();
        List<String> modelIdList = new ArrayList<>();
        fabricPickingList.stream().forEach(fabricPickingAddDto -> {
            modelIdList.add(fabricPickingAddDto.getModelId());
            fabricPickingAddDto.getFabricPickingDetailAddDtoList().forEach(fabricPickingDetailAddDto -> {
                materialCodeList.add(fabricPickingDetailAddDto.getMaterialCode());
            });
        });

        List<ModelViewDto> modelViewDtos = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity(), (k1, k2) -> k1));
        }
        // 获取bom数据 判断是否有松布时间 有时间则生成松布任务单
        Map<String, List<ModelBomViewDto>> modelBomMap = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).materialCodeList(materialCodeList).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            modelBomMap = modelBomViewDtos.stream().filter(m -> m.getLooseFabricTiming() != null).collect(Collectors.groupingBy(m -> m.getModelId() + "_" + m.getMaterialCode() + "_" + m.getEscmPartCode()));
        }

        Map<String, List<StockReceipt>> stockReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(materialCodeList)) {
            // 获取仓储库存信息
            List<StockReceipt> stockReceipts = stockReceiptBiz.queryList(StockReceiptQueryDto.builder().materialCodeList(materialCodeList).build());
            if (CollUtil.isNotEmpty(stockReceipts)) {
                stockReceiptMap = stockReceipts.stream().collect(Collectors.groupingBy(s -> s.getModelCode() + s.getArticleNo() + s.getMaterialCode()));
            }
        }


        fabricPickingList.stream().forEach(fabricPickingAddDto -> {
            fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream().forEach(fabricPickingDetailAddDto -> {
                fabricPickingDetailAddDto.setFabricPickingId(fabricPickingAddDto.getId());

                // 处理 生成仓储出库单数据
//                getOutReceiptAddList(fabricPickingAddDto, fabricPickingDetailAddDto, finalStockReceiptMap, addOutReceiptDtoList, relaxClothMap, finalModelBomMap, finalModelViewDtoMap);
            });
        });

        List<OutReceiptAddDto> addOutReceiptDtoList = new ArrayList<>();
        Map<String, RelaxClothAddDto> relaxClothMap = new HashMap<>();
        Map<String, List<StockReceipt>> finalStockReceiptMap = stockReceiptMap;
        Map<String, List<ModelBomViewDto>> finalModelBomMap = modelBomMap;
        Map<String, ModelViewDto> finalModelViewDtoMap = modelViewDtoMap;

//        Map<String, String> instructFormViewDtoMap= new HashMap<>();
//        List<CropInstructFormViewDto> formViewDtos = cropInstructFormClient.queryInitList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
//        if (CollUtil.isEmpty(formViewDtos)) {
//            instructFormViewDtoMap = formViewDtos.stream().collect(Collectors.toMap(c -> c.getId(), c -> c.getCountry()));
//        }

//        log.info("裁剪任务国家信息获取:"+"instructFormViewDtoMap:{}", JSONUtil.toJsonStr(instructFormViewDtoMap));
//        Map<String, String> finalInstructFormViewDtoMap = instructFormViewDtoMap;
        Map<String, List<FabricPickingAddDto>> fabricPickingMap = fabricPickingList.stream().filter(f -> f.getInstructFormId() != null)
                .collect(Collectors.groupingBy(f -> f.getModelCode() + "-" + f.getColor() + "-" + f.getCountry() + "-" + f.getFabricPickingDetailAddDtoList().get(0).getMaterialCode()));

//        log.info("分组之后的数据:"+"fabricPickingMap:{}", JSONUtil.toJsonStr(fabricPickingMap));
        fabricPickingMap.forEach((k, v) -> {
            BigDecimal appCodeAll = new BigDecimal("0");
            for (FabricPickingAddDto fabricPickingAddDto : v) {
                BigDecimal appCode = fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream()
                        .filter(f -> f.getAppCode() != null)
                        .map(FabricPickingDetailAddDto::getAppCode)
                        .reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2, BigDecimal.ROUND_HALF_UP);
                appCodeAll = appCodeAll.add(appCode);
            }

            FabricPickingAddDto fabricPickingAddDto = v.get(0);
            fabricPickingAddDto.setAppNumber(appCodeAll);
            if (CollUtil.isNotEmpty(fabricPickingAddDtoList)) {
                fabricPickingAddDto.setPickingTime(fabricPickingAddDtoList.get(0).getPickingTime());
            }
            FabricPickingDetailAddDto fabricPickingDetailAddDto = fabricPickingAddDto.getFabricPickingDetailAddDtoList().get(0);
            fabricPickingDetailAddDto.setAppCode(appCodeAll);

            // 处理 生成仓储出库单数据
//            getOutReceiptAddList(fabricPickingAddDto, fabricPickingDetailAddDto, finalStockReceiptMap, addOutReceiptDtoList, relaxClothMap, finalModelBomMap, finalModelViewDtoMap);

        });

        handel(addOutReceiptDtoList, relaxClothMap);

        fabricPickingList.stream().forEach(fabricPickingAddDto -> {
            boolean flagBatch = fabricPickingDetailBiz.batchAdd(fabricPickingAddDto.getFabricPickingDetailAddDtoList());
            if (!flagBatch) {
                throw new ServiceException("保存领料单明细失败");
            }
        });

//        String instructFormId = fabricPickingAddDtoList.stream().findFirst().get().getInstructFormId();
//        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().eqInstructFormId(instructFormId).build());
//
//        if (CollectionUtil.isEmpty(fabricPickings)) {
//            List<FabricPickingAddDto> fabricPickingList = fabricPickingBiz.batchAdd(fabricPickingAddDtoList);
//            if (CollectionUtil.isEmpty(fabricPickingList)) {
//                throw new ServiceException("保存领料单失败");
//            }
//
//            fabricPickingList.stream().forEach(fabricPickingAddDto -> {
//                fabricPickingAddDto.getFabricPickingDetailAddDtoList().stream().forEach(fabricPickingDetailAddDto -> {
//                    fabricPickingDetailAddDto.setFabricPickingId(fabricPickingAddDto.getId());
//                });
//            });
//
//            fabricPickingList.stream().forEach(fabricPickingAddDto -> {
//                boolean flagBatch = fabricPickingDetailBiz.batchAdd(fabricPickingAddDto.getFabricPickingDetailAddDtoList());
//                if (!flagBatch) {
//                    throw new ServiceException("保存领料单明细失败");
//                }
//            });
//        } else {
//            log.warn("已领料过:{}", JSONUtil.toJsonStr(fabricPickings));
//        }

        return true;
    }

    /**
     * 出库收据添加列表
     *
     * @param fabricPickingAddDto       织物挑选添加dto
     * @param fabricPickingDetailAddDto 面料挑拣细节增加dto
     * @param addOutReceiptDtoList      将收据数据添加到列表
     * @author lifuhao
     * @date 2024/06/17 21:21:22
     */
    private void getOutReceiptAddList(FabricPickingAddDto fabricPickingAddDto, FabricPickingDetailAddDto fabricPickingDetailAddDto,
                                      List<OutReceiptAddDto> addOutReceiptDtoList, Map<String, RelaxClothAddDto> relaxClothMap,
                                      Map<String, List<ModelBomViewDto>> modelBomMap, Map<String, ModelViewDto> modelViewDtoMap) {

//        String key = fabricPickingAddDto.getModelCode() + fabricPickingAddDto.getArticleNo() + fabricPickingDetailAddDto.getMaterialCode();


        OutReceiptAddDto outReceiptAddDto = new OutReceiptAddDto();
        outReceiptAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
        outReceiptAddDto.setOutReceiptCode(getOutReceiptCode("CK"));
        outReceiptAddDto.setOutReceiptType("2");
        outReceiptAddDto.setRelaxClothResultStatus(RelaxClothStatus.NOT_PACK_CLOTH_STATUS.getCode());
        outReceiptAddDto.setOutStatus(false);
//        outReceiptAddDto.setStockQuantity(stockQuantity);
        outReceiptAddDto.setOutQuantity(fabricPickingAddDto.getAppNumber());
        outReceiptAddDto.setSpareQuantity(fabricPickingAddDto.getAppNumber());
        outReceiptAddDto.setMaterialName(fabricPickingDetailAddDto.getMaterialName());
        outReceiptAddDto.setMaterialCode(fabricPickingDetailAddDto.getMaterialCode());
        outReceiptAddDto.setModelCode(fabricPickingAddDto.getModelCode());
        outReceiptAddDto.setArticleNo(fabricPickingAddDto.getArticleNo());
        outReceiptAddDto.setFabricPickingId(fabricPickingAddDto.getId());
        outReceiptAddDto.setInstructFormId(fabricPickingAddDto.getInstructFormId());
        outReceiptAddDto.setPickingTime(fabricPickingAddDto.getPickingTime());
        outReceiptAddDto.setColor(fabricPickingAddDto.getColor());
        outReceiptAddDto.setFabricPickingHeaderId(fabricPickingAddDto.getFabricPickingHeaderId());
        addOutReceiptDtoList.add(outReceiptAddDto);

        if (fabricPickingAddDto.getModelId() != null && fabricPickingDetailAddDto.getPartCode() != null && fabricPickingDetailAddDto.getMaterialCode() != null) {
            // bom中有松布时间 生成松布任务单
            String modelkey = fabricPickingAddDto.getModelId() + "_" + fabricPickingDetailAddDto.getMaterialCode() + "_" + fabricPickingDetailAddDto.getPartCode();
            if (modelBomMap.containsKey(modelkey)) {
                List<ModelBomViewDto> modelBomViewDtos = modelBomMap.get(modelkey);
                if (modelBomViewDtos.size() >= 1) {
                    ModelBomViewDto modelBomViewDto = modelBomViewDtos.get(0);
                    if (modelBomViewDto.getLooseFabricTiming() != null) {
                        RelaxClothAddDto relaxClothAddDto = new RelaxClothAddDto();
                        relaxClothAddDto.setTenantId(TenantEnum.CHANGTING.getCode());
                        relaxClothAddDto.setRelaxClothCode(getRelaxClothCode("SB"));
                        relaxClothAddDto.setCropCode(fabricPickingAddDto.getCropCode());
                        relaxClothAddDto.setModelCode(fabricPickingAddDto.getModelCode());
                        relaxClothAddDto.setColor(fabricPickingAddDto.getColor());
                        relaxClothAddDto.setArticleNo(fabricPickingAddDto.getArticleNo());
                        relaxClothAddDto.setMaterialCode(fabricPickingDetailAddDto.getMaterialCode());
                        relaxClothAddDto.setMaterialName(fabricPickingDetailAddDto.getMaterialName());
                        relaxClothAddDto.setUnit(fabricPickingDetailAddDto.getInventoryUnit());
                        relaxClothAddDto.setRelaxClothDays(modelBomViewDto.getLooseFabricTiming());
                        relaxClothAddDto.setCropTimes(fabricPickingAddDto.getCropTimes());
                        relaxClothAddDto.setAppNumber(fabricPickingAddDto.getAppNumber());
                        relaxClothAddDto.setRelaxClothResultStatus(RelaxClothStatus.NOT_PACK_CLOTH_STATUS.getCode());
                        if (fabricPickingAddDto.getPickingTime() != null && relaxClothAddDto.getRelaxClothDays() != null) {
                            relaxClothAddDto.setPickingTime(fabricPickingAddDto.getPickingTime());
                            relaxClothAddDto.setRelaxClothTime(relaxClothAddDto.getPickingTime().atStartOfDay().minusHours(relaxClothAddDto.getRelaxClothDays()).minusHours(24));
                        }
                        if (modelViewDtoMap.containsKey(fabricPickingAddDto.getModelId())) {
                            ModelViewDto modelViewDto = modelViewDtoMap.get(fabricPickingAddDto.getModelId());
                            relaxClothAddDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                        }
                        relaxClothMap.put(outReceiptAddDto.getOutReceiptCode(), relaxClothAddDto);
                    }
                }
            }
        }
    }

    @Override
    public List<FabricPickingDetailViewDto> queryFabricPicking(FabricPickingQueryDto cropInfoQueryDto) {

        FabricPicking fabricPicking = fabricPickingBiz.queryByModel(FabricPickingQueryDto.builder().eqInstructFormId(cropInfoQueryDto.getEqInstructFormId()).build());

        if (fabricPicking == null) {
            return null;
        }
        List<FabricPickingDetail> fabricPickingDetailList = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingId(fabricPicking.getId()).build());

        return FabricPickingDetailMapper.INSTANCE.entityList2ViewDtoList(fabricPickingDetailList);
    }

    @Override
    public FabricPickingViewDto queryFabricPickingByInstructForm(FabricPickingQueryDto cropInfoQueryDto) {
        FabricPicking fabricPicking = fabricPickingBiz.queryByModel(FabricPickingQueryDto.builder().eqInstructFormId(cropInfoQueryDto.getEqInstructFormId()).build());
        if (fabricPicking == null) {
            return null;
        }
        FabricPickingViewDto fabricPickingViewDto = FabricPickingMapper.INSTANCE.entity2ViewDto(fabricPicking);
        String name = OutType.getNameByCode(fabricPickingViewDto.getOutType());
        fabricPickingViewDto.setOutTypeName(name);
        return fabricPickingViewDto;
    }

    /**
     *  查询面料领料单同步裁剪任务单分页
     * @param queryFabricPickingDto
     * @return
     */
    @Override
    public PageInfo<FabricPickingViewDto> queryPickingAndInstructFormPage(FabricPickingQueryDto queryFabricPickingDto) {

        // 获取订单批次查询条件
        if (getQueryDto(queryFabricPickingDto)){
            return null;
        }

        PageInfo<FabricPickingViewDto> pageInfo = fabricPickingBiz.queryFabricPickingPage(queryFabricPickingDto);
        if (pageInfo == null) {
            return null;
        }

        List<FabricPickingViewDto> infoList = pageInfo.getList();
        List<String> instructFormIdList = infoList.stream().map(FabricPickingViewDto::getInstructFormId).filter(StrUtil::isNotBlank).toList();
        if (CollUtil.isEmpty(instructFormIdList) || instructFormIdList.size() == 0) {
            return pageInfo;
        }

        List<CropInstructFormViewDto> formViewDtos = cropInstructFormClient.queryInitList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        if (CollUtil.isEmpty(formViewDtos)) {
            return pageInfo;
        }

        //裁剪计划裁次列表
        Map<String, ProductCropPlanTimesViewDto> cropPlanTimesViewDtoMap = getStringProductCropPlanTimesViewDtoMap(infoList);
        // 领料单明细
        Map<String, List<FabricPickingDetail>> fabricPickingGroup = getFabricPickingGroupMap(infoList);
        // 获取款式bom数据
        Map<String, List<ModelBomViewDto>> modelBomViewDtoMap = getModelBomViewDtoMap(infoList);

        Map<String, List<FabricPickingViewDto>> fabricPickingGroupMap = infoList.stream().collect(Collectors.groupingBy(s -> s.getArticleNo() + "-" + s.getPartCode()));
        Map<String, CropInstructFormViewDto> instructFormViewDtoMap = formViewDtos.stream().collect(Collectors.toMap(CropInstructFormViewDto::getId, Function.identity()));
        Map<String, ProductCropPlanTimesViewDto> finalCropPlanTimesViewDtoMap = cropPlanTimesViewDtoMap;
        Map<String, List<FabricPickingDetail>> finalFabricPickingGroup = fabricPickingGroup;
        Map<String, List<ModelBomViewDto>> finalModelBomViewDtoMap = modelBomViewDtoMap;
        initResult(infoList, fabricPickingGroupMap, instructFormViewDtoMap, finalCropPlanTimesViewDtoMap, finalFabricPickingGroup, finalModelBomViewDtoMap);

        return pageInfo;
    }

    /**
     * 初始化返回结果
     * @param infoList 面料领料单DTO
     * @param fabricPickingGroupMap 面料领料单分组
     * @param instructFormViewDtoMap 裁剪任务单
     * @param finalCropPlanTimesViewDtoMap 裁剪计划裁次表DTO
     * @param finalFabricPickingGroup 领料单明细
     * @param finalModelBomViewDtoMap 款式bom
     */
    private void initResult(List<FabricPickingViewDto> infoList, Map<String, List<FabricPickingViewDto>> fabricPickingGroupMap,
                            Map<String, CropInstructFormViewDto> instructFormViewDtoMap, Map<String, ProductCropPlanTimesViewDto> finalCropPlanTimesViewDtoMap, 
                            Map<String, List<FabricPickingDetail>> finalFabricPickingGroup, Map<String, List<ModelBomViewDto>> finalModelBomViewDtoMap) {
        infoList.forEach(f -> {
            if (fabricPickingGroupMap.containsKey(f.getArticleNo() + "-" + f.getPartCode())) {
                List<FabricPickingViewDto> fabricPickingViewDtos = fabricPickingGroupMap.get(f.getArticleNo() + "-" + f.getPartCode());
                BigDecimal appNumberSum = fabricPickingViewDtos.stream().filter(s -> s.getAppNumber() != null).map(FabricPickingViewDto::getAppNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
                f.setAppNumberSum(appNumberSum);
            }
            CropInstructFormViewDto instructFormViewDto = instructFormViewDtoMap.get(f.getInstructFormId());
            if (instructFormViewDto != null) {
                f.setCropTaskCode(instructFormViewDto.getCropTaskCode());
                f.setQuarterDictionaryDetailName(instructFormViewDto.getQuarterDictionaryDetailName());
                f.setStageDictionaryDetailName(instructFormViewDto.getStageDictionaryDetailName());
                f.setMaterialCode(instructFormViewDto.getMaterialCode());
                f.setMaterialName(instructFormViewDto.getMaterialName());
                // f.setItemColour(instructFormViewDto.getItemColour());
                f.setWorkshopName(instructFormViewDto.getWorkshopName());
                f.setSpreaderName(instructFormViewDto.getSpreaderName());
                f.setSizeMarkerJoint(instructFormViewDto.getSizeMarkerJoint());
                f.setStyleClassifyName(instructFormViewDto.getStyleClassifyName());
                f.setSpreaderStatusName(SpreaderStatus.getNameByCode(instructFormViewDto.getSpreaderStatus()));
                f.setPartCode(instructFormViewDto.getShowPartCode());
                f.setCountry(instructFormViewDto.getCountry());
                f.setItemColour(instructFormViewDto.getItemColour());
                f.setColourDetails(instructFormViewDto.getColourDetails());
                f.setBatchName(instructFormViewDto.getBatchName());
            }

            String name = OutType.getNameByCode(f.getOutType());
            f.setOutTypeName(name);

            String fromName = OrderFrom.getNameByCode(f.getOrderFrom());
            f.setOrderFromName(fromName);

            String status = SendStatus.getNameByCode(f.getStatus());
            f.setStatusName(status);

            // 裁剪计划裁次表赋值处理
            cropPlanTimes(finalCropPlanTimesViewDtoMap, f);

            // 已发数量赋值
            issuerNumber(finalFabricPickingGroup, f);

            // 合裁布种赋值处理
            jointCuttingPartCode(finalModelBomViewDtoMap, f);
        });
    }

    /**
     * 裁剪计划裁次表赋值处理
     * @param finalCropPlanTimesViewDtoMap 裁剪计划裁次表DTO
     * @param f 面料领料单DTO
     */
    private void cropPlanTimes(Map<String, ProductCropPlanTimesViewDto> finalCropPlanTimesViewDtoMap, FabricPickingViewDto f) {
        if (finalCropPlanTimesViewDtoMap.containsKey(f.getCropPlanTimesId())){
            ProductCropPlanTimesViewDto planTimesViewDto = finalCropPlanTimesViewDtoMap.get(f.getCropPlanTimesId());
            List<ProductCropPlanTimesDetailViewDto> timesDetailList = planTimesViewDto.getTimesDetailList();
            if (CollUtil.isNotEmpty(timesDetailList) && timesDetailList.size() > 0) {
                //计算唛架信息
                ProductCropPlanTimesDetailViewDto timesDetailViewDto = timesDetailList.get(0);
                //码克长 损耗
                f.setMarkerPropLength(timesDetailViewDto.getMarkerPropLength());
                f.setYardLength(timesDetailViewDto.getYardLength());
                //层数
                f.setCurrentStorey(timesDetailViewDto.getCurrentStorey());
                //布种规格
                f.setFabricSpecs(planTimesViewDto.getFabricSpecs());

                //尺码拼接
                String measuresJoin = timesDetailList.stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).collect(Collectors.joining("/"));
                f.setMeasuresJoin(measuresJoin);
                //唛架配比拼接
                String sizeMarkerJoin = timesDetailList.stream().map(ProductCropPlanTimesDetailViewDto::getSizeMarker).map(Object::toString).collect(Collectors.joining("/"));
                f.setSizeMarkerJoin(sizeMarkerJoin);
                //唛架长度
                f.setMarkerLengthJoin(String.valueOf(timesDetailList.get(0).getMarkerLength()));
                //唛架配比求和
                int sizeMarkerSum = timesDetailList.stream().mapToInt(ProductCropPlanTimesDetailViewDto::getSizeMarker).sum();
                //裁剪件数合计  (唛架 * 层数)
                Integer cropNumberSum = sizeMarkerSum * timesDetailViewDto.getCurrentStorey();
                f.setCropNumberSum(cropNumberSum);
            }
        }
    }

    /**
     * 已发数量赋值
     * @param finalFabricPickingGroup 领料单明细
     * @param f 面料领料单DTO
     */
    private static void issuerNumber(Map<String, List<FabricPickingDetail>> finalFabricPickingGroup, FabricPickingViewDto f) {
        List<FabricPickingDetail> fabricPickingDetails = finalFabricPickingGroup.get(f.getId());
        if (CollUtil.isNotEmpty(fabricPickingDetails)) {
            FabricPickingDetail fabricPickingDetail = fabricPickingDetails.get(0);
            f.setInventoryUnit(fabricPickingDetail.getInventoryUnit());
            BigDecimal issuedNumber = BigDecimal.ZERO;
            for (FabricPickingDetail pickingDetail : fabricPickingDetails) {
                if (pickingDetail.getIssuedNumber() != null) {
                    issuedNumber = pickingDetail.getIssuedNumber().add(issuedNumber);
                }
            }
            f.setIssuedNumber(issuedNumber);
        }
    }

    /**
     * 合裁布种处理
     * @param finalModelBomViewDtoMap 款式bom
     * @param f 面料领料单
     */
    private static void jointCuttingPartCode(Map<String, List<ModelBomViewDto>> finalModelBomViewDtoMap, FabricPickingViewDto f) {
        if (f.getPartCode().contains("/")) {
            String[] split = f.getPartCode().split("/");
            List<String> partCodeList = new ArrayList<>();
            for (String s : split) {
                String key = f.getModelId() + "-" + f.getMaterialName() + "-" + s;
                if (finalModelBomViewDtoMap.containsKey(key)) {
                    ModelBomViewDto modelBomViewDto = finalModelBomViewDtoMap.get(key).get(0);
                    f.setFabricFinish(modelBomViewDto.getFabricFinish());
                    f.setFabricFunctionality(modelBomViewDto.getFabricFunctionality());
                    f.setWidth(modelBomViewDto.getWidth());
                    partCodeList.add(modelBomViewDto.getEscmPartCode());
                } else {
                    partCodeList.add(s);
                }
            }
            if (CollUtil.isNotEmpty(partCodeList)) {
                f.setEscmPartCode(String.join("/", partCodeList));
            }
        } else {
            // 非合裁布种
            String key = f.getModelId() + "-" + f.getMaterialName() + "-" + f.getPartCode();
            if (finalModelBomViewDtoMap.containsKey(key)) {
                ModelBomViewDto modelBomViewDto = finalModelBomViewDtoMap.get(key).get(0);
                f.setFabricFinish(modelBomViewDto.getFabricFinish());
                f.setFabricFunctionality(modelBomViewDto.getFabricFunctionality());
                f.setWidth(modelBomViewDto.getWidth());
                f.setEscmPartCode(modelBomViewDto.getEscmPartCode());
            }
        }
    }

    private Map<String, List<ModelBomViewDto>> getModelBomViewDtoMap(List<FabricPickingViewDto> infoList) {
        Map<String, List<ModelBomViewDto>> modelBomViewDtoMap = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder()
                .modelIdList(infoList.stream()
                        .map(FabricPickingViewDto::getModelId).distinct().collect(Collectors.toList())).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            modelBomViewDtoMap = modelBomViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getMaterialName() + "-" + s.getPartCode()));
        }
        return modelBomViewDtoMap;
    }

    /**
     * 获取领料单明细
     * @param infoList 面料领料单DTO
     * @return
     */
    private Map<String, List<FabricPickingDetail>> getFabricPickingGroupMap(List<FabricPickingViewDto> infoList) {
        List<String> fabricPickingIdList = infoList.stream().map(FabricPickingViewDto::getId).collect(Collectors.toList());
        Map<String, List<FabricPickingDetail>> fabricPickingGroup = new HashMap<>();
        if (CollUtil.isNotEmpty(fabricPickingIdList)){
            List<FabricPickingDetail> pickingDetails = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingIdList(fabricPickingIdList).build());
            if (CollUtil.isNotEmpty(pickingDetails)) {
                fabricPickingGroup = pickingDetails.stream().collect(Collectors.groupingBy(FabricPickingDetail::getFabricPickingId));
            }
        }
        return fabricPickingGroup;
    }

    private Map<String, ProductCropPlanTimesViewDto> getStringProductCropPlanTimesViewDtoMap(List<FabricPickingViewDto> infoList) {
        List<String> cropPlanTimesIdList = infoList.stream().map(FabricPickingViewDto::getCropPlanTimesId).collect(Collectors.toList());
        Map<String, ProductCropPlanTimesViewDto> cropPlanTimesViewDtoMap = new HashMap<>();
        List<ProductCropPlanTimesViewDto> planTimesViewDtos = productCropPlanTimesClient.queryList(ProductCropPlanTimesQueryDto.builder().idList(cropPlanTimesIdList).build());
        if (CollUtil.isNotEmpty(planTimesViewDtos)) {
            cropPlanTimesViewDtoMap = planTimesViewDtos.stream().collect(Collectors.toMap(ProductCropPlanTimesViewDto::getId, Function.identity()));
        }
        return cropPlanTimesViewDtoMap;
    }

    private boolean getQueryDto(FabricPickingQueryDto queryFabricPickingDto) {
        if (StrUtil.isNotBlank(queryFabricPickingDto.getBatchNo())) {
            CropInstructFormQueryDto formQueryDto = CropInstructFormQueryDto.builder()
                    .flowingId(queryFabricPickingDto.getFlowingId()).partCode(queryFabricPickingDto.getPartCode())
                    .articleNo(queryFabricPickingDto.getArticleNo()).batchNo(queryFabricPickingDto.getBatchNo()).build();
            List<CropInstructFormViewDto> formViewDtos = cropInstructFormClient.queryInitList(formQueryDto);
            if (CollUtil.isEmpty(formViewDtos)) {
                return true;
            }
            List<String> instructFormIdList = formViewDtos.stream().map(CropInstructFormViewDto::getId).toList();
            queryFabricPickingDto.setInstructFormIdList(instructFormIdList);
        }
        return false;
    }

    /**
     * 根据id查询打印情况
     *
     * @param id
     * @return
     */
    @Override
    public Object queryPrintById(String id) {

        FabricPicking fabricPicking = fabricPickingBiz.queryById(id);

        //已发数量
        BigDecimal issuedNumber = BigDecimal.ZERO;
        //物料code
        String materialCode = "";
        //物料名称
        String materialName = "";
        //物料颜色
        String materialColor = "";
        //单位
        String inventoryUnit = "";

        List<FabricPickingDetail> pickingDetails = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingId(id).build());
        if (CollUtil.isNotEmpty(pickingDetails)) {
            FabricPickingDetail fabricPickingDetail = pickingDetails.get(0);

            //已发数量
            issuedNumber = fabricPickingDetail.getIssuedNumber();
            //物料code
            materialCode = fabricPickingDetail.getMaterialCode();
            //物料名称
            materialName = fabricPickingDetail.getMaterialName();
            //物料颜色
            materialColor = fabricPickingDetail.getMaterialColor();
            //单位
            inventoryUnit = fabricPickingDetail.getInventoryUnit();
        }

        //色组
        String colourDictionaryDetailName = "";
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().eqModelId(fabricPicking.getModelId()).colourArticleNo(fabricPicking.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtoList)) {
            colourDictionaryDetailName = modelColourGroupViewDtoList.get(0).getColourDictionaryDetailName();
        }

        //唛架数 sizeMarkerJoint
        String sizeMarkerJoint = "";
        //尺码/顺序号
        String sizeOrderNum = fabricPicking.getSizeOrderNum();
        //裁剪任务id
        Integer flowingId = fabricPicking.getFlowingId();

        CropInstructFormViewDto cropInstructFormViewDto = cropInstructFormClient.queryByModel(CropInstructFormQueryDto.builder().id(fabricPicking.getInstructFormId()).build());
        if (ObjectUtil.isNotEmpty(cropInstructFormViewDto)) {

            sizeMarkerJoint = cropInstructFormViewDto.getSizeMarkerJoint();
            if (StrUtil.isBlank(sizeOrderNum)) {
                sizeOrderNum = cropInstructFormViewDto.getSizeOrderNum();
            }
            if (flowingId == null) {
                flowingId = cropInstructFormViewDto.getFlowingId();
            }
        }

        String quarterDictionaryDetailName = "";
        ModelViewDto modelViewDto = productModelClient.queryById(fabricPicking.getModelId());
        if (ObjectUtil.isNotEmpty(modelViewDto)) {
            quarterDictionaryDetailName = modelViewDto.getQuarterDictionaryDetailName();
        }

        //款号
        String modelCode = fabricPicking.getModelCode();
        //货号
        String articleNo = fabricPicking.getArticleNo();

        //布种
        String partCode = fabricPicking.getPartCode();


        //应用码数
        BigDecimal appNumber = fabricPicking.getAppNumber();


        ObjectNode printObject = JsonUtils.createJson();
        printObject.put("modelCode", modelCode);
        printObject.put("articleNo", articleNo);
        printObject.put("partCode", partCode);
        printObject.put("flowingId", flowingId);
        printObject.put("sizeOrderNum", sizeOrderNum);
        printObject.put("quarterDictionaryDetailName", quarterDictionaryDetailName);
        printObject.put("sizeMarkerJoint", sizeMarkerJoint);
        printObject.put("colourDictionaryDetailName", colourDictionaryDetailName);
        printObject.put("appNumber", appNumber);

        printObject.put("issuedNumber", issuedNumber);
        printObject.put("materialCode", materialCode);
        printObject.put("materialName", materialName);
        printObject.put("materialColor", materialColor);
        printObject.put("inventoryUnit", inventoryUnit);


        //唛架信息
        BigDecimal markerPropLength = BigDecimal.ZERO;
        Integer currentStorey = 0;
        String measuresJoin = "";
        String sizeMarkerJoin = "";
        int cropNumberSum = 0;

        ProductCropPlanTimesViewDto planTimesViewDto = productCropPlanTimesClient.queryModel(ProductCropPlanTimesQueryDto.builder().id(fabricPicking.getCropPlanTimesId()).build());
        if (ObjectUtil.isNotEmpty(planTimesViewDto)) {
            List<ProductCropPlanTimesDetailViewDto> timesDetailList = planTimesViewDto.getTimesDetailList();
            if (CollUtil.isNotEmpty(timesDetailList) && timesDetailList.size() > 0) {
                //计算唛架信息
                ProductCropPlanTimesDetailViewDto timesDetailViewDto = timesDetailList.get(0);
                //码克长 损耗
                markerPropLength = timesDetailViewDto.getMarkerPropLength();
                //层数
                currentStorey = timesDetailViewDto.getCurrentStorey();

                //尺码拼接
                measuresJoin = timesDetailList.stream().map(ProductCropPlanTimesDetailViewDto::getMeasures).collect(Collectors.joining("/"));
                //唛架配比拼接
                sizeMarkerJoin = timesDetailList.stream().map(ProductCropPlanTimesDetailViewDto::getSizeMarker).map(Object::toString).collect(Collectors.joining("/"));

                //唛架配比求和
                int sizeMarkerSum = timesDetailList.stream().mapToInt(ProductCropPlanTimesDetailViewDto::getSizeMarker).sum();
                //裁剪件数合计  (唛架 * 层数)
                cropNumberSum = sizeMarkerSum * currentStorey;

            }
        }
        printObject.put("markerPropLength", markerPropLength);
        printObject.put("currentStorey", currentStorey);
        printObject.put("measuresJoin", measuresJoin);
        printObject.put("sizeMarkerJoin", sizeMarkerJoin);
        printObject.put("cropNumberSum", cropNumberSum);

        return printObject;
    }


    /**
     * 出库单单号，根据规则自动生成（规则CK+4位年+2位月+2位日+4位流水号，例如：CK202403010001）
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getOutReceiptCode(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String outReceiptCode = prefix + datePart + iStr;

        List<OutReceipt> outReceipts = outReceiptBiz.queryList(OutReceiptQueryDto.builder().eqOutReceiptCode(outReceiptCode).build());
        if (CollUtil.isNotEmpty(outReceipts)) {
            getOutReceiptCode(prefix);
        }
        return outReceiptCode;
    }

    /**
     * 松布单单号，根据规则自动生成（规则CK+4位年+2位月+2位日+4位流水号，例如：CK202403010001）
     *
     * @param prefix 标识
     * @return {@link String}
     */
    private String getRelaxClothCode(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String relaxClothCode = prefix + datePart + iStr;

        List<RelaxCloth> relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().eqRelaxClothCode(relaxClothCode).build());
        if (CollUtil.isNotEmpty(relaxCloths)) {
            getOutReceiptCode(prefix);
        }
        return relaxClothCode;
    }

    /**
     * 删除面料领料单
     *
     * @param id
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean deleteFabricPicking(String id) {
        deleteBatchFabricPicking(Arrays.asList(id));
        return Boolean.TRUE;
    }

    /**
     * 删除批量织物拣选
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/10/11 18:51:11
     */
    @Override
    public Boolean deleteBatchFabricPicking(List<String> idList) {
        List<FabricPicking> fabricPickings = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(fabricPickings)) {
            return false;
        }
        FabricPickingHeader fabricPickingHeader = new FabricPickingHeader();
        List<OutReceipt> outReceipts = new ArrayList<>();
        List<RelaxCloth> relaxCloths = new ArrayList<>();
        if (StrUtil.isNotBlank(fabricPickings.get(0).getFabricPickingHeaderId())) {
            fabricPickingHeader = fabricPickingHeaderBiz.queryById(fabricPickings.get(0).getFabricPickingHeaderId());
            outReceipts = deleteBatchGetOutReceipts(fabricPickingHeader, outReceipts);
            relaxCloths = deleteBatchGetRelaxCloths(outReceipts, relaxCloths);
        }
        fabricPickingBiz.removeByIds(idList);

        List<FabricPickingDetail> fabricPickingDetailList = fabricPickingDetailBiz.queryList(FabricPickingDetailQueryDto.builder().fabricPickingIdList(idList).build());
        if (CollUtil.isNotEmpty(fabricPickingDetailList)) {
            fabricPickingDetailBiz.removeByIds(fabricPickingDetailList.stream().map(FabricPickingDetail::getId).toList());
        }

        BigDecimal fabricPickingAppNumber = fabricPickings.stream().map(FabricPicking::getAppNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
        deleteFabricPickingHeader(fabricPickingHeader, fabricPickingAppNumber);

        deleteOutReceipt(outReceipts, fabricPickingAppNumber);
        deleteRelaxCloth(relaxCloths, fabricPickingAppNumber);

        List<String> instructFormIdList = fabricPickings.stream().map(FabricPicking::getInstructFormId).distinct().toList();
        List<CropInstructFormViewDto> cropInstructFormViewDtos = cropInstructFormClient.queryList(CropInstructFormQueryDto.builder().idList(instructFormIdList).build());
        updateCropInstructForm(cropInstructFormViewDtos);

        return Boolean.TRUE;
    }

    @Override
    public PageInfo<FabricPickingViewDto> querySummaryPickingAndInstructFormPage(FabricPickingQueryDto queryDto) {
        if (queryDto.getPickingTime() != null) {
            List<FabricPickingHeader> fabricPickingHeaders = fabricPickingHeaderBiz.queryList(FabricPickingHeaderQueryDto.builder().pickingTime(queryDto.getPickingTime()).build());
            if (CollUtil.isNotEmpty(fabricPickingHeaders)) {
                List<String> headIdList = fabricPickingHeaders.stream().map(FabricPickingHeader::getId).toList();
                queryDto.setFabricPickingHeaderIdList(headIdList);
            }
        }
        // 阶段
        if (StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {
            List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().stageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode()).build());
            if (CollUtil.isNotEmpty(modelViewDtos)) {
                List<String> modelIdList = modelViewDtos.stream().map(ModelViewDto::getId).toList();
                queryDto.setModelIdList(modelIdList);
            }
        }
        PageInfo<FabricPickingViewDto> fabricPickingViewDtoPageInfo = fabricPickingBiz.queryFabricPickingPageCustomized(queryDto);
        if (fabricPickingViewDtoPageInfo == null) {
            return null;
        }
        List<FabricPickingViewDto> fabricPickingViewDtos = fabricPickingViewDtoPageInfo.getList();
        List<String> modelIdList = fabricPickingViewDtos.stream().map(FabricPickingViewDto::getModelId).distinct().toList();

        List<ModelViewDto> modelViewDtos = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtos)) {
            modelViewDtoMap = modelViewDtos.stream().collect(Collectors.toMap(ModelViewDto::getModelId, Function.identity()));
        }

        HashMap<String, String> articleNoAndSuit = new HashMap<>();
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            articleNoAndSuit.putAll(modelColourGroupViewDtos.stream().map(m -> m.setSuit(StrUtil.isBlank(m.getSuit()) ? "" : m.getSuit())).collect(Collectors.toMap(m -> m.getModelId() + "-" + m.getColourArticleNo(), ModelColourGroupViewDto::getSuit, (k1, k2) -> k2)));
        }

        Map<String, List<ModelBomViewDto>> modelBomViewDtoMap = new HashMap<>();
        List<ModelBomViewDto> modelBomViewDtos = productModelBomClient.queryList(ModelBomQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelBomViewDtos)) {
            modelBomViewDtoMap = modelBomViewDtos.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getMaterialCode() + "-" + s.getPartCode()));
        }

        Map<String, List<ModelBomViewDto>> finalModelBomViewDtoMap = modelBomViewDtoMap;
        Map<String, ModelViewDto> finalModelViewDtoMap = modelViewDtoMap;
        fabricPickingViewDtos.forEach(fabricPickingViewDto -> {
//            if (StrUtil.isNotBlank(fabricPickingViewDto.getId())) {
//                fabricPickingViewDto.setIdList(Arrays.stream(fabricPickingViewDto.getId().split(",")).toList());
//            }

            if (finalModelViewDtoMap.containsKey(fabricPickingViewDto.getModelId())) {
                ModelViewDto modelViewDto = finalModelViewDtoMap.get(fabricPickingViewDto.getModelId());
                fabricPickingViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                fabricPickingViewDto.setModelCode(modelViewDto.getModelCode());
                fabricPickingViewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                fabricPickingViewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                fabricPickingViewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            }

            String key = fabricPickingViewDto.getModelId() + "-" + fabricPickingViewDto.getMaterialCode() + "-" + fabricPickingViewDto.getPartCode();
            if (finalModelBomViewDtoMap.containsKey(key)) {
                ModelBomViewDto modelBomViewDto = finalModelBomViewDtoMap.get(key).get(0);
                fabricPickingViewDto.setFabricFunctionality(modelBomViewDto.getFabricFunctionality());
                fabricPickingViewDto.setFabricFinish(modelBomViewDto.getFabricFinish());
                fabricPickingViewDto.setInventoryUnit(modelBomViewDto.getUnit());
                fabricPickingViewDto.setPartCode(modelBomViewDto.getPartCode());
            }
            String key2 = fabricPickingViewDto.getModelId() + "-" + fabricPickingViewDto.getArticleNo();
            if (articleNoAndSuit.containsKey(key2)) {
                fabricPickingViewDto.setSuit(articleNoAndSuit.get(key2));
            }
        });
        return fabricPickingViewDtoPageInfo;
    }

    private void updateCropInstructForm(List<CropInstructFormViewDto> cropInstructFormViewDtos) {
        if (CollUtil.isNotEmpty(cropInstructFormViewDtos)) {
            List<CropInstructFormModifyDto> c = new ArrayList<>();
            for (CropInstructFormViewDto cropInstructFormViewDto : cropInstructFormViewDtos) {
                CropInstructFormModifyDto r = new CropInstructFormModifyDto();
                r.setId(cropInstructFormViewDto.getId());
                r.setPickingStatus(PickingStatus.ONPICKING.getValue());
                c.add(r);
            }
            cropInstructFormClient.updateBatch(c);
        }
    }

    private void deleteRelaxCloth(List<RelaxCloth> relaxCloths, BigDecimal fabricPickingAppNumber) {
        if (CollUtil.isNotEmpty(relaxCloths)) {
            RelaxCloth relaxCloth = relaxCloths.get(0);
            relaxCloth.setAppNumber(relaxCloth.getAppNumber().subtract(fabricPickingAppNumber));
            if (relaxCloth.getAppNumber() != null && relaxCloth.getAppNumber().compareTo(BigDecimal.ZERO) <= 0) {
                relaxClothBiz.removeById(relaxCloth.getId());
            } else {
                relaxClothBiz.updateById(relaxCloth);
            }
            if (outReceiptBiz.queryById(relaxCloth.getOutReceiptId()) == null) {
                relaxClothBiz.removeById(relaxCloth.getId());
            }
        }
    }

    private void deleteOutReceipt(List<OutReceipt> outReceipts, BigDecimal fabricPickingAppNumber) {
        if (CollUtil.isNotEmpty(outReceipts)) {
            OutReceipt outReceipt = outReceipts.get(0);
            outReceipt.setOutQuantity(outReceipt.getOutQuantity().subtract(fabricPickingAppNumber));
            outReceipt.setSpareQuantity(outReceipt.getSpareQuantity().subtract(fabricPickingAppNumber));
            if (outReceipt.getOutQuantity() != null && outReceipt.getOutQuantity().compareTo(BigDecimal.ZERO) <= 0) {
                outReceiptBiz.removeById(outReceipt.getId());
            } else {
                outReceiptBiz.updateById(outReceipt);
            }
            if (fabricPickingHeaderBiz.queryById(outReceipt.getFabricPickingHeaderId()) == null) {
                outReceiptBiz.removeById(outReceipt.getId());
            }
        }
    }

    private void deleteFabricPickingHeader(FabricPickingHeader fabricPickingHeader, BigDecimal fabricPickingAppNumber) {
        if (!Objects.isNull(fabricPickingHeader)) {
            fabricPickingHeader.setAppNumber(fabricPickingHeader.getAppNumber().subtract(fabricPickingAppNumber));
            if (fabricPickingHeader.getAppNumber() != null && fabricPickingHeader.getAppNumber().compareTo(BigDecimal.ZERO) <= 0) {
                fabricPickingHeaderBiz.removeById(fabricPickingHeader.getId());
            } else {
                fabricPickingHeaderBiz.updateById(fabricPickingHeader);
            }
            List<FabricPicking> fabricPickingList = fabricPickingBiz.queryList(FabricPickingQueryDto.builder().fabricPickingHeaderId(fabricPickingHeader.getId()).build());
            if (CollUtil.isEmpty(fabricPickingList)) {
                fabricPickingHeaderBiz.removeById(fabricPickingHeader.getId());
            }
        }
    }

    private List<OutReceipt> deleteBatchGetOutReceipts(FabricPickingHeader fabricPickingHeader, List<OutReceipt> outReceipts) {
        if (!Objects.isNull(fabricPickingHeader) && Objects.equals(fabricPickingHeader.getStatus(), SendStatus.ONSEND.getValue())) {
            if (Objects.equals(fabricPickingHeader.getStatus(), SendStatus.ONSEND.getValue())) {
                throw new ServiceException("领料单已经领料，不可删除");
            }
            outReceipts = outReceiptBiz.queryList(OutReceiptQueryDto.builder().fabricPickingHeaderId(fabricPickingHeader.getId()).build());

        }
        return outReceipts;
    }

    private List<RelaxCloth> deleteBatchGetRelaxCloths(List<OutReceipt> outReceipts, List<RelaxCloth> relaxCloths) {
        if (CollUtil.isNotEmpty(outReceipts)) {
            relaxCloths = relaxClothBiz.queryList(RelaxClothQueryDto.builder().outReceiptId(outReceipts.get(0).getId()).build());
            if (CollUtil.isNotEmpty(relaxCloths)) {
                List<RelaxClothDetail> relaxClothDetails = relaxClothDetailBiz.queryList(RelaxClothDetailQueryDto.builder().relaxClothId(relaxCloths.get(0).getId()).build());
                if (CollUtil.isNotEmpty(relaxClothDetails)) {
                    throw new ServiceException("对应出库单已经开始松布 无法删除");
                }
            }
        }
        return relaxCloths;
    }

}
