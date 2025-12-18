package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.LocalDateTimeUtil;
import com.cnatii.mom.common.data.client.DataDictionaryClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.pdm.client.PdmModelDetailSizeClient;
import com.cnatii.mom.common.product.dto.add.InspectionAddDto;
import com.cnatii.mom.common.product.dto.add.InspectionDetailsAddDto;
import com.cnatii.mom.common.product.dto.modify.InspectionDetailsModifyDto;
import com.cnatii.mom.common.product.dto.modify.InspectionModifyDto;
import com.cnatii.mom.common.product.dto.query.InspectionQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.InspectionViewDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import com.cnatii.mom.product.biz.InspectionBiz;
import com.cnatii.mom.product.biz.InspectionDetailsBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.entity.Inspection;
import com.cnatii.mom.product.entity.InspectionDetails;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.mapper.InspectionDetailsMapper;
import com.cnatii.mom.product.service.InspectionService;
import com.cnatii.mom.product.service.OrderDetailsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.Collections.reverseOrder;

/**
 * <p>
 * 巡检管理主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-09-12
 */
@Service
@RequiredArgsConstructor
public class InspectionServiceImpl implements InspectionService {
    private final InspectionBiz biz;
    private final InspectionDetailsBiz inspectionDetailsBiz;
    private final ModelBiz modelBiz;
    private final OrderDetailsService orderDetailsService;
    @Resource
    private final HangerLineClient hangerLineClient;
    @Resource
    private final DataDictionaryDetailClient dataDictionaryDetailClient;



    /**
     * 添加
     *
     * @param inspectionAddDto 检查添加数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/12 20:26:27
     */
    @Override
    public Boolean add(InspectionAddDto inspectionAddDto) {
        // 巡检单号生成
        if (StrUtil.isEmpty(inspectionAddDto.getInspectionNumber())){
            String number = getNumber();
            inspectionAddDto.setInspectionNumber(number);
        }
        // 排序
        List<Inspection> inspections = biz.queryList(InspectionQueryDto.builder().build());
        String id = biz.add(inspectionAddDto.setTenantId(TenantEnum.CHANGTING.getCode())
                .setSort(inspections.size() + 1));

        if (CollUtil.isNotEmpty(inspectionAddDto.getInspectionDetails())){
            for (InspectionDetailsAddDto inspectionDetail : inspectionAddDto.getInspectionDetails()) {
                 inspectionDetail.setProductInspectionId(id);
                 inspectionDetail.setTenantId(TenantEnum.CHANGTING.getCode());
            }
            inspectionDetailsBiz.batchAdd(inspectionAddDto.getInspectionDetails());
        }
        return Boolean.TRUE;
    }

    /**
     * 查询检查页面
     *
     * @param queryInspectionDto 查询检验数据
     * @return {@link PageInfo }<{@link InspectionViewDto }>
     * @author lifuhao
     * @date 2024/09/12 21:31:14
     */
    @Override
    public PageInfo<InspectionViewDto> queryInspectionPage(InspectionQueryDto queryInspectionDto) {
        if (StrUtil.isNotBlank(queryInspectionDto.getStyleClassifyName())||StrUtil.isNotBlank(queryInspectionDto.getModelCode())){
            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().styleClassifyName(queryInspectionDto.getStyleClassifyName())
                    .modelCode(queryInspectionDto.getModelCode()).build());
            if (CollUtil.isEmpty(modelList)){
                return null;
            }
            List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();
            queryInspectionDto.setModelIdList(modelIdList);
            queryInspectionDto.setModelCode(null);
        }

        if (CollUtil.isNotEmpty(queryInspectionDto.getCreateTimeList())){
            List<String> dayDates = queryInspectionDto.getCreateTimeList();
            LocalDateTime startDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(0).toString());
            LocalDateTime endDateTime = LocalDateTimeUtil.convertStringToLDT(dayDates.get(1).toString());
            queryInspectionDto.setStartCreateTime(startDateTime);
            queryInspectionDto.setEndCreateTime(endDateTime);
        }

        PageInfo<InspectionViewDto> inspectionViewDtoPageInfo = biz.queryInspectionPage(queryInspectionDto);
        if (inspectionViewDtoPageInfo == null){
            return null;
        }
        // 数据封装
        initInspectionList(inspectionViewDtoPageInfo);
        return inspectionViewDtoPageInfo;
    }

    /**
     * 初始化检查列表
     *
     * @param inspectionViewDtoPageInfo 查看页面信息
     * @author lifuhao
     * @date 2024/09/13 14:49:52
     */
    private void initInspectionList(PageInfo<InspectionViewDto> inspectionViewDtoPageInfo) {
        Map<String, List<OrderDetailsViewDto>> orderDetailsViewDtoMap = new HashMap<>();
        Map<String, Model> modelMap = new HashMap<>();
        List<String> modelIdList = inspectionViewDtoPageInfo.getList().stream().map(InspectionViewDto::getModelId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)){
            // 订单数量键值对
            List<OrderDetailsViewDto> orderDetailsViewDtos = orderDetailsService.queryList(OrderDetailsQueryDto.builder().styleIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(orderDetailsViewDtos)){
                orderDetailsViewDtoMap = orderDetailsViewDtos.stream().collect(Collectors.groupingBy(OrderDetailsViewDto::getStyleId));
            }
            // 款式信息键值对
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)){
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, item -> item));
            }
        }
        // 产线信息键值对
        Map<String, HangerLineViewDto> hangerLineViewDtoMap = new HashMap<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            hangerLineViewDtoMap = hangerLineViewDtos.stream().collect(Collectors.toMap(HangerLineViewDto::getId, item -> item));
        }

        // 数据字典键值对
        Map<String, DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoMap = new HashMap<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient
                .queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.INSPECTION_TYPE.getCode()).build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)){
            dataDictionaryDetailViewDtoMap = dataDictionaryDetailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, item -> item));
        }

        for (InspectionViewDto inspectionViewDto : inspectionViewDtoPageInfo.getList()) {
            // 订单数量
            if (orderDetailsViewDtoMap.containsKey(inspectionViewDto.getModelId())){
                List<OrderDetailsViewDto> orderDetails = orderDetailsViewDtoMap.get(inspectionViewDto.getModelId());
                if (CollUtil.isNotEmpty(orderDetails)){
                    Long number = orderDetails.stream().map(OrderDetailsViewDto::getNumber).reduce(Long::sum).get();
                    inspectionViewDto.setNumber(number);
                }
            }
            // 班组名称
            if (hangerLineViewDtoMap.containsKey(inspectionViewDto.getLineId())){
                HangerLineViewDto hangerLineViewDto = hangerLineViewDtoMap.get(inspectionViewDto.getLineId());
                inspectionViewDto.setLineName(hangerLineViewDto.getLineName());
            }
            // 款式信息
            if (modelMap.containsKey(inspectionViewDto.getModelId())){
                Model model = modelMap.get(inspectionViewDto.getModelId());
                inspectionViewDto.setStyleClassifyName(model.getStyleClassifyName());
                inspectionViewDto.setModelCode(model.getModelCode());
            }
            // 巡检类型
            if (dataDictionaryDetailViewDtoMap.containsKey(inspectionViewDto.getInspectionTypeCode())){
                inspectionViewDto.setInspectionTypeName(dataDictionaryDetailViewDtoMap.get(inspectionViewDto.getInspectionTypeCode()).getDictName());
            }
        }
    }

    /**
     * 更新
     *
     * @param inspectionModifyDto 检查修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/13 10:10:05
     */
    @Override
    public Boolean update(InspectionModifyDto inspectionModifyDto) {
        biz.update(inspectionModifyDto);
        if (CollUtil.isNotEmpty(inspectionModifyDto.getInspectionDetails())){
            List<InspectionDetailsModifyDto> inspectionDetailsModifyDtos = inspectionModifyDto.getInspectionDetails();
            List<InspectionDetailsModifyDto> list = inspectionDetailsModifyDtos.stream().filter(i -> StrUtil.isNotBlank(i.getId())).toList();
            if (CollUtil.isEmpty(list)){
                // 当前编辑没有id 说明是选择新的尺码的 则删除原有数据
                UpdateWrapper<InspectionDetails> updateWrapper = new UpdateWrapper<>();
                updateWrapper.eq("product_inspection_id", inspectionModifyDto.getId());
                updateWrapper.set("del_flag", Boolean.TRUE);
                inspectionDetailsBiz.update(updateWrapper);
            }
            List<InspectionDetails> inspectionDetails = InspectionDetailsMapper.INSTANCE.modifyDtoList2EntityList(inspectionDetailsModifyDtos);
            inspectionDetailsBiz.updateBatchById(inspectionDetails);
        }
        return Boolean.TRUE;
    }

    /**
     * 未输入则系统自动生产，OS+日期+3位自增数
     *
     * @return {@link String }
     * @author lifuhao
     * @date 2024/09/12 20:34:26
     */
    private String getNumber() {
        int i = 0;
        List<Inspection> inspections = biz.queryList(InspectionQueryDto.builder().build());
        if (CollUtil.isNotEmpty(inspections)){
            i += inspections.stream().sorted(Comparator.comparing(Inspection::getSort, reverseOrder())).findFirst().get().getSort();
        }
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        //生成单号
        String number = "OS" + datePart + String.format("%03d", i);
        List<Inspection> inspectionsList = biz.queryList(InspectionQueryDto.builder().inspectionNumber(number).build());
        if (CollUtil.isNotEmpty(inspectionsList)){
            getNumber();
        }
        return number;
    }
}
