package com.cnatii.mom.wms.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.NumberType;
import com.cnatii.mom.common.enums.wms.ReturnTaskStatus;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskDetailsReceiptAddDto;
import com.cnatii.mom.common.wms.dto.add.ReturnTaskReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.ReturnTaskReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.*;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskDetailsReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.ReturnTaskReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.StockDetailsReceiptViewDto;
import com.cnatii.mom.wms.biz.ReturnTaskDetailsReceiptBiz;
import com.cnatii.mom.wms.biz.ReturnTaskReceiptBiz;
import com.cnatii.mom.wms.biz.StockDetailsReceiptBiz;
import com.cnatii.mom.wms.entity.*;
import com.cnatii.mom.wms.service.ReturnTaskDetailsReceiptService;
import com.cnatii.mom.wms.service.ReturnTaskReceiptService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.bouncycastle.LICENSE;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 退货任务 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@Service
@RequiredArgsConstructor
public class ReturnTaskReceiptServiceImpl implements ReturnTaskReceiptService {

    private final ReturnTaskReceiptBiz biz;
    private final ReturnTaskDetailsReceiptBiz returnTaskDetailsReceiptBiz;
    private final ReturnTaskDetailsReceiptService returnTaskDetailsReceiptService;
    private final StockDetailsReceiptBiz stockDetailsReceiptBiz;
    @Resource
    private final ProductModelClient productModelClient;
    @Resource
    private final DataDictionaryDetailClient dataDictionaryDetailClient;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 09:46:06
     */
    @Override
    public Boolean add(ReturnTaskReceiptAddDto addDto) {

        if (CollUtil.isEmpty(addDto.getModelViewDtoList())) {
            throw new ServiceException("款式信息不能为空");
        }
        ModelViewDto modelViewDto = addDto.getModelViewDtoList().get(0);

        // 新增退货任务主表
        addDto.setId(IdUtil.getSnowflakeNextIdStr());
        addDto.setReturnTaskNumber(getNumber(NumberType.RT.getCode()));
        addDto.setReturnStatus(ReturnTaskStatus.TO_BEGIN.getCode());
        addDto.setModelCode(modelViewDto.getModelCode());
        addDto.setModelId(modelViewDto.getId());
        biz.add(addDto);

        // 新增退货任务明细表
        if (CollUtil.isEmpty(addDto.getReturnTaskDetails())) {
            throw new IllegalArgumentException("退货任务明细不能为空");
        }

        // 批量新增退货任务明细表
        returnDetailAddBatch(addDto);

        return Boolean.TRUE;
    }

    private void returnDetailAddBatch(ReturnTaskReceiptAddDto addDto) {
        List<StockDetailsReceipt> updateStockDetailsReceiptList = new ArrayList<>();
        List<ReturnTaskDetailsReceiptAddDto> addReturnTaskDetailsReceiptDtoList = new ArrayList<>();
        for (StockDetailsReceiptViewDto stockDetailsReceiptViewDto : addDto.getReturnTaskDetails()) {
            ReturnTaskDetailsReceiptAddDto r = new ReturnTaskDetailsReceiptAddDto();
            r.setReturnTaskReceiptId(addDto.getId());
            r.setReturnDetailNumber(getNumber(NumberType.RO.getCode()));
            r.setReturnQuantity(stockDetailsReceiptViewDto.getStockQuantity());
            r.setReturnDetailStatus(0);
            r.setStockDetailsReceiptId(stockDetailsReceiptViewDto.getId());
            r.setShippingOrderDetailsId(stockDetailsReceiptViewDto.getShippingOrderDetailsId());
            addReturnTaskDetailsReceiptDtoList.add(r);


            // 更新库存明细的状态为退货
            updateStockDetailsReceiptList.add(StockDetailsReceipt.builder()
                    .id(stockDetailsReceiptViewDto.getId())
                    .returnStatus(1)
                    .build());
        }

        if (CollUtil.isNotEmpty(addReturnTaskDetailsReceiptDtoList)) {
            returnTaskDetailsReceiptBiz.batchAdd(addReturnTaskDetailsReceiptDtoList);
        }
        if (CollUtil.isNotEmpty(updateStockDetailsReceiptList)) {
            stockDetailsReceiptBiz.updateBatchById(updateStockDetailsReceiptList);
        }
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 10:49:15
     */
    @Override
    public void update(ReturnTaskReceiptModifyDto modifyDto) {

        // 更新退货任务主表
        biz.update(modifyDto);

        // 更新退货任务明细表
        if (CollUtil.isEmpty(modifyDto.getReturnTaskDetails())) {
            // 全部删除对应的明细
            deleteDetailAll(modifyDto);
            return;
        }

        // 提交过来的明细数据
        List<String> shippingOrderDetailsIds = modifyDto.getReturnTaskDetails().stream().map(StockDetailsReceiptViewDto::getShippingOrderDetailsId).distinct().toList();
        // 查询现有的退货任务明细
        List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = returnTaskDetailsReceiptBiz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().returnTaskReceiptId(modifyDto.getId()).build());
        List<String> oldShippingOrderDetailsIds = new ArrayList<>();
        if (CollUtil.isNotEmpty(returnTaskDetailsReceipts)) {
            oldShippingOrderDetailsIds = returnTaskDetailsReceipts.stream().map(ReturnTaskDetailsReceipt::getShippingOrderDetailsId).distinct().toList();
        }
        List<String> deleteIdList = oldShippingOrderDetailsIds.stream().filter(s -> !shippingOrderDetailsIds.contains(s)).toList();
        if (CollUtil.isNotEmpty(deleteIdList)) {
            List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts1 = returnTaskDetailsReceiptBiz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().shippingOrderDetailsIdList(deleteIdList).build());
            if (CollUtil.isNotEmpty(returnTaskDetailsReceipts1)) {
                List<String> stockDetailsReceiptIds = returnTaskDetailsReceipts1.stream().map(ReturnTaskDetailsReceipt::getStockDetailsReceiptId).distinct().toList();
                // 删除退货任务明细
                deleteReturnTaskDetail(stockDetailsReceiptIds);
            }
        }

        // 过滤要新增的明细
        List<String> finalOldShippingOrderDetailsIds = oldShippingOrderDetailsIds;
        List<StockDetailsReceiptViewDto> stockDetailsReceiptViewDtos = modifyDto.getReturnTaskDetails().stream().filter(s -> !finalOldShippingOrderDetailsIds.contains(s.getShippingOrderDetailsId())).toList();
        if (CollUtil.isNotEmpty(stockDetailsReceiptViewDtos)) {
            // 批量新增退货任务明细表
            ReturnTaskReceiptAddDto addDto = new ReturnTaskReceiptAddDto();
            addDto.setReturnTaskDetails(stockDetailsReceiptViewDtos);
            addDto.setId(modifyDto.getId());
            returnDetailAddBatch(addDto);
        }
    }

    /**
     * 查询返回任务接收页面
     *
     * @param queryDto 查询返回任务收据数据
     * @return {@link PageInfo }<{@link ReturnTaskReceiptViewDto }>
     * @author lifuhao
     * @date 2024/12/29 15:57:15
     */
    @Override
    public PageInfo<ReturnTaskReceiptViewDto> queryReturnTaskReceiptPage(ReturnTaskReceiptQueryDto queryDto) {

        // 创建时间区间
        if (CollUtil.isNotEmpty(queryDto.getCreateTimeList())) {
            List<String> dayDates = queryDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(0)).atStartOfDay();
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToYMD(dayDates.get(1)).atStartOfDay();
            queryDto.setStartCreateTime(LocalDateTimeUtil.getDayStart(startDateTime));
            queryDto.setEndCreateTime(LocalDateTimeUtil.getDayEnd(endDateTime));
        }
        PageInfo<ReturnTaskReceiptViewDto> returnTaskReceiptViewDtoPageInfo = biz.queryReturnTaskReceiptPage(queryDto);
        if (returnTaskReceiptViewDtoPageInfo == null) {
            return null;
        }

        List<String> returnTaskReceiptIds = returnTaskReceiptViewDtoPageInfo.getList().stream().map(ReturnTaskReceiptViewDto::getId).distinct().toList();
        Map<String, List<ReturnTaskDetailsReceiptViewDto>> returnTaskDetailsReceiptMap = new HashMap<>();
        if (CollUtil.isNotEmpty(returnTaskReceiptViewDtoPageInfo.getList())) {
            // 查询退货任务明细
            List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceipts = returnTaskDetailsReceiptService.queryList(ReturnTaskDetailsReceiptQueryDto.builder().returnTaskReceiptIdList(returnTaskReceiptIds).build());
            if (CollUtil.isNotEmpty(returnTaskDetailsReceipts)) {
                returnTaskDetailsReceiptMap = returnTaskDetailsReceipts.stream().collect(Collectors.groupingBy(ReturnTaskDetailsReceiptViewDto::getReturnTaskReceiptId));
            }
        }

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉  一选 头版,首样,二选 销样 大货样衣等等
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().notStageDictionaryDetailCodeList(dictCodeList)
                .modelCodeList(returnTaskReceiptViewDtoPageInfo.getList().stream().map(ReturnTaskReceiptViewDto::getModelCode).distinct().toList()).build());
        Map<String, List<ModelViewDto>> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.groupingBy(ModelViewDto::getId));
        }


        // 处理返回数据
        for (ReturnTaskReceiptViewDto returnTaskReceiptViewDto : returnTaskReceiptViewDtoPageInfo.getList()) {
            // 0:待开始 1:进行中 2:已完成 3:已取消
            returnTaskReceiptViewDto.setReturnStatusName(ReturnTaskStatus.getNameByCode(returnTaskReceiptViewDto.getReturnStatus()));
            if (Objects.equals(returnTaskReceiptViewDto.getReturnStatus(), 0)) {
                returnTaskReceiptViewDto.setReturnStatusName_color("red");
            }
            if (Objects.equals(returnTaskReceiptViewDto.getReturnStatus(), 1)) {
                returnTaskReceiptViewDto.setReturnStatusName_color("blue");
            }
            if (Objects.equals(returnTaskReceiptViewDto.getReturnStatus(), 2)) {
                returnTaskReceiptViewDto.setReturnStatusName_color("green");
            }
            if (Objects.equals(returnTaskReceiptViewDto.getReturnStatus(), 3)) {
                returnTaskReceiptViewDto.setReturnStatusName_color("gold");
            }
            returnTaskReceiptViewDto.setBtnsStatus(returnTaskReceiptViewDto.getReturnStatus());
            if (returnTaskDetailsReceiptMap.containsKey(returnTaskReceiptViewDto.getId())) {
                List<ReturnTaskDetailsReceiptViewDto> returnTaskDetailsReceipts = returnTaskDetailsReceiptMap.get(returnTaskReceiptViewDto.getId());
                int completeSize = returnTaskDetailsReceipts.stream().filter(s -> Objects.equals(s.getReturnDetailStatus(), 1)).toList().size();
                returnTaskReceiptViewDto.setReturnProgress(completeSize + "/" + returnTaskDetailsReceipts.size());
                returnTaskReceiptViewDto.setReturnTaskDetails(returnTaskDetailsReceipts);
            }
            if (modelViewDtoMap.containsKey(returnTaskReceiptViewDto.getModelId())) {
                returnTaskReceiptViewDto.setModelViewDtoList(modelViewDtoMap.get(returnTaskReceiptViewDto.getModelId()));
            }
        }

        return returnTaskReceiptViewDtoPageInfo;
    }

    /**
     * 取消退货任务
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/29 17:15:03
     */
    @Override
    public Boolean cancelReturnTask(ReturnTaskReceiptModifyDto modifyDto) {

        List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = returnTaskDetailsReceiptBiz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().returnTaskReceiptId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(returnTaskDetailsReceipts)) {
            // 修改对应的库存明细状态
            deleteReturnTaskDetail(returnTaskDetailsReceipts.stream().map(ReturnTaskDetailsReceipt::getStockDetailsReceiptId).distinct().toList());
        }
        modifyDto.setReturnStatus(ReturnTaskStatus.CANCELLED.getCode());
        biz.update(modifyDto);

        return Boolean.TRUE;
    }

    private void deleteReturnTaskDetail(List<String> deleteIdList) {
        List<StockDetailsReceipt> updateStockDetailsReceiptList = new ArrayList<>();
        if (CollUtil.isNotEmpty(deleteIdList)) {
            // 修改对应的库存明细状态
            for (String id : deleteIdList) {
                // 更新库存明细的状态为退货
                updateStockDetailsReceiptList.add(StockDetailsReceipt.builder()
                        .id(id)
                        .returnStatus(0)
                        .build());
            }

            // 删除退货任务明细
            UpdateWrapper<ReturnTaskDetailsReceipt> updateWrapper = new UpdateWrapper<>();
            updateWrapper.in("stock_details_receipt_id", deleteIdList);
            updateWrapper.set("del_flag", 1);
            returnTaskDetailsReceiptBiz.update(updateWrapper);
        }
        if (CollUtil.isNotEmpty(updateStockDetailsReceiptList)) {
            stockDetailsReceiptBiz.updateBatchById(updateStockDetailsReceiptList);
        }
    }

    /**
     * 全部删除详细信息
     *
     * @param modifyDto 修改数据
     * @author lifuhao
     * @date 2024/12/29 15:51:24
     */
    private void deleteDetailAll(ReturnTaskReceiptModifyDto modifyDto) {
        List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = returnTaskDetailsReceiptBiz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().returnTaskReceiptId(modifyDto.getId()).build());
        List<String> stockDetailsReceiptIds = returnTaskDetailsReceipts.stream().map(ReturnTaskDetailsReceipt::getStockDetailsReceiptId).distinct().toList();
        deleteReturnTaskDetail(stockDetailsReceiptIds);
    }


    /**
     * 生成编码 prefix前缀
     *
     * @param prefix 前缀
     * @return {@link String }
     * @author lifuhao
     * @date 2024/10/29 20:16:24
     */
    public String getNumber(String prefix) {

        if (StrUtil.isBlank(prefix)) {
            throw new ServiceException("标识不能为空");
        }
        String datePart = LocalDate.now().format(DATE_FORMATTER);
        SecureRandom random = new SecureRandom();
        int i = random.nextInt(9000);
        //补0
        String iStr = String.format("%04d", i);
        //生成单号
        String number = prefix + datePart + iStr;

        if (NumberType.RT.getCode().equals(prefix)) {
            List<ReturnTaskReceipt> returnTaskReceipts = biz.queryList(ReturnTaskReceiptQueryDto.builder().returnTaskNumber(number).build());
            if (CollUtil.isNotEmpty(returnTaskReceipts)) {
                getNumber(prefix);
            }
        }
        if (NumberType.RO.getCode().equals(prefix)) {
            List<ReturnTaskDetailsReceipt> returnTaskDetailsReceipts = returnTaskDetailsReceiptBiz.queryList(ReturnTaskDetailsReceiptQueryDto.builder().returnDetailNumber(number).build());
            if (CollUtil.isNotEmpty(returnTaskDetailsReceipts)) {
                getNumber(prefix);
            }
        }
        return number;
    }
}
