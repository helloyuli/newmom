package com.cnatii.mom.pdm.service.impl;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.excel.utils.EasyPoiExcelUtil;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.biz.SampleClothingProgressBiz;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.cnatii.mom.pdm.service.SampleClothingProgressService;
import com.cnatii.mom.pdm.vo.output.EasyPoiSampleClothingProgressVO;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * 样衣进度服务实现类
 */
@Slf4j
@Service
public class SampleClothingProgressServiceImpl implements SampleClothingProgressService {

    @Resource
    private SampleClothingProgressBiz biz;
    @Resource
    private ModelDetailSizeBiz modelDetailSizeBiz;
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private SampleClothingProgressBiz sampleClothingProgressBiz;

    @Override
    public Boolean initProgressInfo(SampleClothingProgress initData) {
        try {
            return executeWithLock("sample_clothing_progress_init:" + initData.getModelId(),
                    () -> initSampleClothingProgress(initData),
                    "初始化进度信息", initData.getModelId());
        } catch (Exception e) {
            log.error("初始化进度信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateOrderInfo(String modelId, String merchandiser, String merchandiserName, LocalDateTime confirmContractDate) {
        try {
            return executeWithLock("sample_clothing_progress_order:" + modelId,
                    () -> updateOrderInfoInternal(modelId, merchandiser, merchandiserName, confirmContractDate),
                    "更新订单信息", modelId);
        } catch (Exception e) {
            log.error("更新订单信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updatePatternConfirmDate(String modelId, String patternMaker, String patternMakerName, LocalDateTime patternConfirmDate) {
        try {
            return executeWithLock("sample_clothing_progress_pattern:" + modelId,
                    () -> updatePatternConfirmDateInternal(modelId, patternMaker, patternMakerName, patternConfirmDate),
                    "更新打版确认日期", modelId);
        } catch (Exception e) {
            log.error("更新打版确认日期 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateMarkerInfo(String modelId, String markerMakerId, String markerMakerName, LocalDateTime markerMakerConfirmDate) {
        try {
            return executeWithLock("sample_clothing_progress_marker:" + modelId,
                    () -> updateMarkerInfoInternal(modelId, markerMakerId, markerMakerName, markerMakerConfirmDate),
                    "更新唛架信息", modelId);
        } catch (Exception e) {
            log.error("更新唛架信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateCropInfo(String modelId, String cropWorkshopId, String cropWorkshopCode, String cropWorkshopName, LocalDateTime cropRealityEndTime) {
        try {
            return executeWithLock("sample_clothing_progress_crop:" + modelId,
                    () -> updateCropInfoInternal(modelId, cropWorkshopId, cropWorkshopCode, cropWorkshopName, cropRealityEndTime),
                    "更新裁剪信息", modelId);
        } catch (Exception e) {
            log.error("更新裁剪信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateEmbroideryInfo(String modelId, LocalDate embroideryActualRecycleTime) {
        try {
            return executeWithLock("sample_clothing_progress_embroidery:" + modelId,
                    () -> updateEmbroideryInfoInternal(modelId, embroideryActualRecycleTime),
                    "更新印绣花信息", modelId);
        } catch (Exception e) {
            log.error("更新印绣花信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateSewingInfo(String modelId, LocalDateTime sewingStartTime, LocalDateTime sewingEndTime) {
        try {
            return executeWithLock("sample_clothing_progress_sewing:" + modelId,
                    () -> updateSewingInfoInternal(modelId, sewingStartTime, sewingEndTime),
                    "更新车缝信息", modelId);
        } catch (Exception e) {
            log.error("更新车缝信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public Boolean updateShipmentInfo(String modelId, LocalDateTime shipmentDate) {
        try {
            return executeWithLock("sample_clothing_progress_shipment:" + modelId,
                    () -> updateShipmentInfoInternal(modelId, shipmentDate),
                    "更新出货信息", modelId);
        } catch (Exception e) {
            log.error("更新出货信息 异常:{}", e.getMessage());
            return false;
        }
    }

    @Override
    public PageInfo<SampleClothingProgressViewDto> queryPageList(SampleClothingProgressQueryDto queryDto) {
        PageInfo<SampleClothingProgressViewDto> page = biz.queryPageList(queryDto);
        if (page == null || CollectionUtil.isEmpty(page.getList())) {
            return null;
        }

        List<SampleClothingProgressViewDto> list = page.getList();
        List<String> modelCodes = list.stream().map(SampleClothingProgressViewDto::getModelCode).distinct().toList();
        List<String> modelIdList = list.stream().map(SampleClothingProgressViewDto::getModelId).distinct().toList();

        List<ModelViewDto> productModelList = productModelClient.queryList(ModelQueryDto.builder().modelCodeList(modelCodes).build());
        List<ModelDetailSize> modelDetailSizes = modelDetailSizeBiz.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).build());

        Map<String, LocalDate> modelCode2DeliveryTimeMap = Optional.ofNullable(productModelList).orElse(List.of())
                .stream()
                .filter(f -> ObjUtil.isNotNull(f.getDeliveryDate()))
                .collect(Collectors.toMap(ModelViewDto::getModelId, ModelViewDto::getDeliveryDate));
        Map<String, Integer> modelId2QuantityMap = Optional.ofNullable(modelDetailSizes).orElse(List.of()).stream()
                .filter(f -> ObjUtil.isNotNull(f.getSampleingTaskId()) && ObjUtil.isNotNull(f.getQuantity()))
                .collect(Collectors.groupingBy(ModelDetailSize::getModelId, Collectors.summingInt(ModelDetailSize::getQuantity)));

        page.setList(list.stream().peek(e -> {
            e.setDeliveryTime(modelCode2DeliveryTimeMap.get(e.getModelId()));
            e.setTotalOrderNum(modelId2QuantityMap.getOrDefault(e.getModelId(), 0));
        }).toList());
        return page;
    }

    @Override
    public void exportExcel(SampleClothingProgressQueryDto queryDto, HttpServletResponse response) {
        queryDto.setIndex(1);
        queryDto.setSize(10000);
        PageInfo<SampleClothingProgressViewDto> page = this.queryPageList(queryDto);
        if (ObjUtil.isNull(page) || CollectionUtil.isEmpty(page.getList())) {
            throw new ServiceException("未查询到样衣进度数据");
        }

        List<EasyPoiSampleClothingProgressVO> easyPoiList = BeanUtil.copyToList(page.getList(), EasyPoiSampleClothingProgressVO.class);
        try {
            ExportParams exportParams = new ExportParams();
            exportParams.setType(ExcelType.XSSF);
            EasyPoiExcelUtil.exportExcel(easyPoiList, EasyPoiSampleClothingProgressVO.class, "样衣进度报表" + DateUtil.format(new Date(), DatePattern.PURE_DATETIME_PATTERN), exportParams, response);
        } catch (IOException e) {
            throw new CheckedException("样衣进度报表导出失败");
        }
    }

    /**
     * 执行带分布式锁的操作
     */
    private Boolean executeWithLock(String lockKey, Runnable asyncTask, String operationName, String modelId) {
        if (StrUtil.isBlank(modelId)) {
            throw new ServiceException("款式ID不能为空");
        }

        RLock lock = redissonClient.getLock(lockKey);
        try {
            boolean locked = lock.tryLock(5, 30, TimeUnit.SECONDS);
            if (!locked) {
                log.warn("获取分布式锁失败，lockKey: {}", lockKey);
                return false;
            }
            log.info("开始{}，modelId: {}", operationName, modelId);
            asyncTask.run();
            return true;
        } catch (InterruptedException e) {
            log.error("获取分布式锁被中断", e);
            Thread.currentThread().interrupt();
            return false;
        } catch (Exception e) {
            log.error("{}失败", operationName, e);
            return false;
        } finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    /**
     * 查询现有进度记录
     */
    private SampleClothingProgress queryExistingProgress(String modelId) {
        return sampleClothingProgressBiz.queryByModel(
                SampleClothingProgress.builder().modelId(modelId).build()
        );
    }

    /**
     * 执行更新操作
     */
    private void executeUpdate(String modelId, String operationName, Consumer<SampleClothingProgress> updateAction) {
        try {
            log.info("异步开始{}，modelId: {}", operationName, modelId);
            ModelViewDto modelViewDto = productModelClient.queryById(modelId);
            if (modelViewDto == null) {
                log.error("款式信息不存在，modelId: {}", modelId);
                return;
            }

            SampleClothingProgress existingProgress = queryExistingProgress(modelId);
            if (existingProgress == null) {
                log.warn("样衣进度记录不存在，无法{}，modelCode: {}", operationName, modelViewDto.getModelCode());
                return;
            }

            updateAction.accept(existingProgress);

            boolean success = sampleClothingProgressBiz.updateById(existingProgress);
            if (success) {
                log.info("{}成功，modelCode: {}", operationName, modelViewDto.getModelCode());
            } else {
                log.error("{}失败，modelCode: {}", operationName, modelViewDto.getModelCode());
            }
        } catch (Exception e) {
            log.error("异步{}异常，modelId: {}", operationName, modelId, e);
        }
    }

    public void initSampleClothingProgress(SampleClothingProgress initData) {
        try {
            String modelId = initData.getModelId();
            log.info("开始初始化样衣季度信息，modelId: {}", modelId);
            SampleClothingProgress existingProgress = queryExistingProgress(modelId);
            if (existingProgress != null) {
                log.info("样衣进度记录已存在，无需重复初始化，modelCode: {}", initData.getModelCode());
                return;
            }
            SampleClothingProgress progress = SampleClothingProgress.builder()
                    .modelId(modelId)
                    .modelCode(initData.getModelCode())
                    .styleClassifyId(initData.getStyleClassifyId())
                    .styleClassifyName(initData.getStyleClassifyName())
                    .brandId(initData.getBrandId())
                    .brandName(initData.getBrandName())
                    .quarterDictionaryDetailName(initData.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(initData.getQuarterDictionaryDetailCode())
                    .stageDictionaryDetailName(initData.getStageDictionaryDetailName())
                    .stageDictionaryDetailCode(initData.getStageDictionaryDetailCode())
                    .seriesId(initData.getSeriesId())
                    .seriesName(initData.getSeriesName())
                    .deliveryTime(initData.getDeliveryTime())
                    .build();

            boolean success = sampleClothingProgressBiz.save(progress);
            if (success) {
                log.info("样衣季度信息初始化成功，modelCode: {}", initData.getModelCode());
            } else {
                log.error("样衣季度信息初始化失败，modelCode: {}", initData.getModelCode());
            }
        } catch (Exception e) {
            log.error("初始化样衣季度信息异常，modelId: {}", initData.getModelId(), e);
        }
    }

    public void updateOrderInfoInternal(String modelId, String merchandiser, String merchandiserName, LocalDateTime confirmContractDate) {
        executeUpdate(modelId, "更新订单信息", existingProgress -> {
            if (existingProgress.getConfirmContractDate() == null) {
                existingProgress.setMerchandiser(merchandiser);
                existingProgress.setMerchandiserName(merchandiserName);
                existingProgress.setConfirmContractDate(confirmContractDate);
            }
        });
    }

    public void updatePatternConfirmDateInternal(String modelId, String patternMaker, String patternMakerName, LocalDateTime patternConfirmDate) {
        executeUpdate(modelId, "更新打版确认日期", existingProgress -> {
            if (existingProgress.getPatternConfirmDate() == null) {
                existingProgress.setPatternMaker(patternMaker);
                existingProgress.setPatternMakerName(patternMakerName);
                existingProgress.setPatternConfirmDate(patternConfirmDate);
            }
        });
    }

    public void updateMarkerInfoInternal(String modelId, String markerMakerId, String markerMakerName, LocalDateTime markerMakerConfirmDate) {
        executeUpdate(modelId, "更新唛架信息", existingProgress -> {
            if (StrUtil.isBlank(existingProgress.getMarkerMakerId()) && StrUtil.isBlank(existingProgress.getMarkerMakerName()) && markerMakerConfirmDate != null) {
                existingProgress.setMarkerMakerId(markerMakerId);
                existingProgress.setMarkerMakerName(markerMakerName);
                existingProgress.setMarkerMakerConfirmDate(markerMakerConfirmDate);
            }
        });
    }

    public void updateCropInfoInternal(String modelId, String cropWorkshopId, String cropWorkshopCode, String cropWorkshopName, LocalDateTime cropRealityEndTime) {
        executeUpdate(modelId, "更新裁剪信息", existingProgress -> {
            if (existingProgress.getCropWorkshopId() == null && existingProgress.getCropWorkshopCode() == null && existingProgress.getCropWorkshopName() == null && existingProgress.getCropRealityEndTime() == null) {
                existingProgress.setCropWorkshopId(cropWorkshopId);
                existingProgress.setCropWorkshopCode(cropWorkshopCode);
                existingProgress.setCropWorkshopName(cropWorkshopName);
                existingProgress.setCropRealityEndTime(cropRealityEndTime);
            }
        });
    }

    public void updateEmbroideryInfoInternal(String modelId, LocalDate embroideryActualRecycleTime) {
        executeUpdate(modelId, "更新印绣花信息", existingProgress -> {
            existingProgress.setEmbroideryActualRecycleTime(embroideryActualRecycleTime);
        });
    }

    public void updateSewingInfoInternal(String modelId, LocalDateTime sewingStartTime, LocalDateTime sewingEndTime) {
        executeUpdate(modelId, "更新车缝信息", existingProgress -> {
            existingProgress.setSewingStartTime(sewingStartTime);
            existingProgress.setSewingEndTime(sewingEndTime);
        });
    }

    public void updateShipmentInfoInternal(String modelId, LocalDateTime shipmentDate) {
        executeUpdate(modelId, "更新出货信息", existingProgress -> {
            existingProgress.setShipmentDate(shipmentDate);
        });
    }

} 