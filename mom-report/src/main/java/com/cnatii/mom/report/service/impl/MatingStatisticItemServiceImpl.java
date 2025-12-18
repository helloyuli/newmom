package com.cnatii.mom.report.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.data.WorkshopPhaseEnum;
import com.cnatii.mom.common.enums.report.MatingStatisticStatus;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.client.InstructFormClient;
import com.cnatii.mom.common.product.client.InstructFormCropSortClient;
import com.cnatii.mom.common.product.client.ProductModelPartClient;
import com.cnatii.mom.common.product.client.ProductModelWorkshopCourseClient;
import com.cnatii.mom.common.product.dto.query.InstructFormCropSortQueryDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopCourseQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import com.cnatii.mom.report.biz.MatingStatisticItemBiz;
import com.cnatii.mom.report.biz.MatingStatisticMainBiz;
import com.cnatii.mom.report.dao.MatingStatisticDao;
import com.cnatii.mom.report.dao.MatingStatisticDetailDao;
import com.cnatii.mom.report.entity.MatingStatistic;
import com.cnatii.mom.report.entity.MatingStatisticDetail;
import com.cnatii.mom.report.entity.MatingStatisticItem;
import com.cnatii.mom.report.entity.MatingStatisticMain;
import com.cnatii.mom.report.service.MatingStatisticItemService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 报工记录表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@Slf4j
@Service
public class MatingStatisticItemServiceImpl implements MatingStatisticItemService {
    @Resource
    private MatingStatisticItemBiz itemBiz;
    @Resource
    private MatingStatisticDetailDao detailDao;
    @Resource
    private ProductModelWorkshopCourseClient workshopCourseClient;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ProductModelPartClient modelPartClient;
    @Resource
    private InstructFormClient instructFormClient;
    @Resource
    private InstructFormCropSortClient instructFormCropSortClient;
    @Resource
    private MatingStatisticMainBiz biz;
    @Resource
    private MatingStatisticDao matingStatisticDao;

    @Override
    public void matingStatisticItemAnalysis(ReportMatingStatisticQueryDto param) {
        log.info("开始进行配套报表分析：start:" + param.getStartCreateTime() + ";end:" + param.getEndCreateTime());

        List<MatingStatisticDetail> list = detailDao.selectList(new LambdaQueryWrapper<MatingStatisticDetail>()
                .gt(MatingStatisticDetail::getNumber, 0)
                .gt(MatingStatisticDetail::getUpdateTime, param.getStartCreateTime())
                .le(MatingStatisticDetail::getUpdateTime, param.getEndCreateTime()));
        log.info("配套报表分析条数：{}", list.size());

        Map<String, List<MatingStatisticDetail>> collect = list.stream().collect(Collectors
                //款号+租户+指令单号
                .groupingBy(s -> s.getModelId() + "-" + s.getTenantId() + "-" + s.getInstructFormCode()));
        List<MatingStatisticItem> updateList = new ArrayList<>();
        for (String keyString : collect.keySet()) {
            MatingStatisticDetail fire = collect.get(keyString).get(0);
            //确定是否需要初始化所有裁片和工段
            List<MatingStatisticItem> allItemList = itemBiz.list(new LambdaQueryWrapper<MatingStatisticItem>()
                    .eq(MatingStatisticItem::getModelId, fire.getModelId())
                    .eq(MatingStatisticItem::getTenantId, fire.getTenantId())
                    .eq(MatingStatisticItem::getInstructFormCode, fire.getInstructFormCode()));
            //判断是否需要初始化款式数据
            initData(fire, allItemList);

            //刷新MatingStatisticItem
            refreshMatingStatisticItem(collect, updateList, keyString, allItemList);
            //刷新MatingStatisticMain
            refreshMatingStatisticMainByWorkshop(collect, keyString, allItemList);
            //刷新MatingStatistic
            refreshMatingStatistic(fire);

        }
    }

    private void refreshMatingStatistic(MatingStatisticDetail fire) {
        MatingStatisticMain data = biz.getOne(new LambdaQueryWrapper<MatingStatisticMain>()
                .eq(MatingStatisticMain::getModelId, fire.getModelId())
                .eq(MatingStatisticMain::getInstructFormCode, fire.getInstructFormCode())
                .eq(MatingStatisticMain::getTenantId, fire.getTenantId())
                .orderByAsc(MatingStatisticMain::getNumber)
                .last("LIMIT 1"), false);
        MatingStatistic matingStatistic = matingStatisticDao.selectOne(new LambdaQueryWrapper<MatingStatistic>()
                .eq(MatingStatistic::getModelId, fire.getModelId())
                .eq(MatingStatistic::getInstructFormCode, fire.getInstructFormCode())
                .eq(MatingStatistic::getTenantId, fire.getTenantId()));
        if (data.getNumber().equals(matingStatistic.getOrderNumber())) {
            matingStatistic.setStatus(MatingStatisticStatus.COMPLETE.getCode());
        }
        matingStatistic.setNumber(data.getNumber());
        matingStatisticDao.updateById(matingStatistic);
    }

    private void refreshMatingStatisticItem(Map<String, List<MatingStatisticDetail>> collect, List<MatingStatisticItem> updateList, String keyString, List<MatingStatisticItem> allItemList) {
        for (List<MatingStatisticDetail> value : collect.get(keyString).stream().collect(Collectors
                .groupingBy(s -> s.getWorkshopId() + "-" + s.getModelPartId())).values()) {
            MatingStatisticDetail detail = value.get(0);
            MatingStatisticItem matingStatisticItem = allItemList.stream()
                    .filter(s -> s.getWorkshopId().equals(detail.getWorkshopId()) &&
                            s.getModelPartId().equals(detail.getModelPartId()))
                    .findFirst()
                    .orElse(null);
            //不存在就是新增的工段
            if (matingStatisticItem == null) {
                matingStatisticItem = MatingStatisticItem.builder()
                        .number(0)
                        .modelPartName(detail.getModelPartName())
                        .modelPartId(detail.getModelPartId())
                        .partCode(detail.getPartCode())
                        .instructFormCode(detail.getInstructFormCode())
                        .modelCode(detail.getModelCode())
                        .modelId(detail.getModelId())
                        .workshopCode(detail.getWorkshopCode())
                        .workshopName(detail.getWorkshopName())
                        .workshopId(detail.getWorkshopId())
                        .build();
                matingStatisticItem.setTenantId(detail.getTenantId());
                VOUtil.fillCreateSpecial(matingStatisticItem);
                itemBiz.save(matingStatisticItem);
                allItemList.add(matingStatisticItem);
            }
            //工段下 顺序号总和
            Integer integer = detailDao.querySumByNextId(detail);
            matingStatisticItem.setNumber(integer);
            updateList.add(matingStatisticItem);
        }
        itemBiz.updateBatchById(updateList);
    }

    private void refreshMatingStatisticMainByWorkshop(Map<String, List<MatingStatisticDetail>> collect, String keyString, List<MatingStatisticItem> allItemList) {
        for (List<MatingStatisticDetail> value : collect.get(keyString).stream().collect(Collectors
                .groupingBy(s -> s.getWorkshopId())).values()) {
            MatingStatisticDetail matingStatisticDetail = value.get(0);
            MatingStatisticMain main = biz.getOne(new LambdaQueryWrapper<MatingStatisticMain>()
                    .eq(MatingStatisticMain::getWorkshopId, matingStatisticDetail.getWorkshopId())
                    .eq(MatingStatisticMain::getTenantId, matingStatisticDetail.getTenantId())
                    .eq(MatingStatisticMain::getModelId, matingStatisticDetail.getModelId())
                    .eq(MatingStatisticMain::getInstructFormCode, matingStatisticDetail.getInstructFormCode()));
            if (main == null) {
                main = getMainData(matingStatisticDetail);
            }
            //查看工段下完成的的裁片有多少，如果少于需要完成的就是0
            int size = (int) allItemList.stream()
                    .filter(s -> s.getWorkshopId().equals(matingStatisticDetail.getWorkshopId())
                            && s.getNumber() > 0).count();
            if (size != main.getModelPartNumber()) {
                main.setNumber(0);
            } else {
                //按照顺序号加裁片加工序计算最小数量
                // item得裁片都有数量，代表都有工序
                Integer sum = detailDao.querySumByNextId(matingStatisticDetail);
                main.setNumber(sum);
            }
            biz.updateById(main);
        }
    }

    private MatingStatisticMain getMainData(MatingStatisticDetail data) {
        MatingStatisticMain matingStatisticMain;
        matingStatisticMain = MatingStatisticMain.builder().number(0)
                .modelCode(data.getModelCode())
                .modelId(data.getModelId())
                .instructFormCode(data.getInstructFormCode())
                .workshopCode(data.getWorkshopCode())
                .workshopName(data.getWorkshopName())
                .workshopId(data.getWorkshopId())
                .number(data.getNumber())
                .build();
        DataWorkshopViewDto workshopViewDto = dataWorkshopClient.queryById(data.getWorkshopId());
        if (workshopViewDto != null) {
            matingStatisticMain.setSort(workshopViewDto.getSort());
            //赋值裁片数
            if (workshopViewDto.getCurrencyStatus()) {
                //加工方案的裁片数
                List<ModelWorkshopCourseViewDto> workshopCourseViewDtoList = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder()
                        .eqModelId(data.getModelId())
                        .dataWorkshopId(data.getWorkshopId())
                        .status(true)
                        .tenantId(data.getTenantId())
                        .build());
                if (CollectionUtil.isEmpty(workshopCourseViewDtoList)) {
                    workshopCourseViewDtoList = new ArrayList<>();
                }
                matingStatisticMain.setModelPartNumber(workshopCourseViewDtoList.size());

            } else {
                //所有裁片
                List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder()
                        .modelId(data.getModelId())
                        .tenantId(data.getTenantId())
                        .build());
                matingStatisticMain.setModelPartNumber(modelPartViewDtos.size());
            }
        }
        matingStatisticMain.setTenantId(data.getTenantId());
        VOUtil.fillCreateSpecial(matingStatisticMain);
        biz.save(matingStatisticMain);
        return matingStatisticMain;
    }

    private List<MatingStatisticMain> initMainData(MatingStatisticDetail fire, List<ModelPartViewDto> modelPartViewDtos) {
        List<MatingStatisticMain> allMainList = new ArrayList<>();
        List<DataWorkshopViewDto> workshopList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder()
                .tenantId(fire.getTenantId())
                .workshopPhase(WorkshopPhaseEnum.CUSTOM.getCode())
                .build());
        List<ModelWorkshopCourseViewDto> workshopCourseViewDtoList = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder()
                .eqModelId(fire.getModelId())
                .status(true)
                .tenantId(fire.getTenantId())
                .build());
        if (CollectionUtil.isEmpty(workshopCourseViewDtoList)) {
            workshopCourseViewDtoList = new ArrayList<>();
        }
        for (DataWorkshopViewDto workshopViewDto : workshopList) {
            int modelPartNumber = modelPartViewDtos.size();
            //加工方案判断是否开启
            if (workshopViewDto.getCurrencyStatus()) {
                List<ModelWorkshopCourseViewDto> courseViewDto = workshopCourseViewDtoList.stream()
                        .filter(s -> s.getDataWorkshopId().equals(workshopViewDto.getId()))
                        .collect(Collectors.toList());
                if (courseViewDto.isEmpty()) {
                    continue;
                } else {
                    modelPartNumber = courseViewDto.size();
                }
            }
            MatingStatisticMain build = MatingStatisticMain.builder()
                    .modelId(fire.getModelId())
                    .modelCode(fire.getModelCode())
                    .instructFormCode(fire.getInstructFormCode())
                    .workshopId(workshopViewDto.getId())
                    .workshopName(workshopViewDto.getName())
                    .workshopCode(workshopViewDto.getCode())
                    .modelPartNumber(modelPartNumber)
                    .sort(workshopViewDto.getSort())
                    .number(0)
                    .build();
            build.setTenantId(fire.getTenantId());
            allMainList.add(build);
        }
        VOUtil.fillCreateListSpecial(allMainList);
        biz.saveBatch(allMainList);
        return allMainList;
    }

    private void init(MatingStatisticDetail fire, List<MatingStatisticMain> allMainList) {
        //初始化主表
        InstructFormViewDto instructFormViewDto = instructFormClient.queryByModel(InstructFormQueryDto.builder()
                .eqInstructFormCode(fire.getInstructFormCode())
                .tenantId(fire.getTenantId())
                .modelCode(fire.getModelCode())
                .build());
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortClient.queryList(InstructFormCropSortQueryDto.builder()
                .eqInstructFormId(instructFormViewDto.getId())
                .eqModelId(fire.getModelId())
                .tenantId(fire.getTenantId())
                .build());
        int sum = instructFormCropSortViewDtos.stream().mapToInt(InstructFormCropSortViewDto::getQuality).sum();
        MatingStatistic build = MatingStatistic.builder()
                .instructFormCode(fire.getInstructFormCode())
                .instructFormId(fire.getInstructFormId())
                .orderNumber(sum)
                .workshopNumber(allMainList.size())
                .nextNumber(instructFormCropSortViewDtos.size())
                .number(0)
                .modelCode(fire.getModelCode())
                .modelId(fire.getModelId())
                .status(MatingStatisticStatus.INIT.getCode())
                .build();
        build.setTenantId(fire.getTenantId());
        matingStatisticDao.insert(build);
    }

    // @Transactional(rollbackFor = Exception.class)
    private void initData(MatingStatisticDetail fire, List<MatingStatisticItem> allItemList) {
        if (!CollectionUtil.isEmpty(allItemList)) {
            return;
        }
        //所有裁片
        List<ModelPartViewDto> modelPartViewDtos = modelPartClient.queryList(ModelPartQueryDto.builder()
                .modelId(fire.getModelId())
                .tenantId(fire.getTenantId())
                .build());
        //初始化主信息
        List<MatingStatisticItem> addList = initItem(fire, modelPartViewDtos);
        allItemList.addAll(addList);
        List<MatingStatisticMain> allMainList = initMainData(fire, modelPartViewDtos);
        init(fire, allMainList);
    }

    /**
     * 初始化所有裁片和工段信息
     *
     * @param fire
     * @return
     */
    private List<MatingStatisticItem> initItem(MatingStatisticDetail fire, List<ModelPartViewDto> modelPartViewDtos) {
        List<MatingStatisticItem> allItemList = new ArrayList<>();

        //刷新固定工段
        List<DataWorkshopViewDto> workshopList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder()
                .currencyStatus(false)
                .workshopPhase(0)
                .tenantId(fire.getTenantId())
                .build());
        for (DataWorkshopViewDto workshopViewDto : workshopList) {
            for (ModelPartViewDto modelPartViewDto : modelPartViewDtos) {
                MatingStatisticItem build = MatingStatisticItem.builder()
                        .modelId(fire.getModelId())
                        .modelCode(fire.getModelCode())
                        .instructFormCode(fire.getInstructFormCode())
                        .modelPartName(modelPartViewDto.getPartName())
                        .modelPartId(modelPartViewDto.getId())
                        .partCode(modelPartViewDto.getPartCode())
                        .workshopId(workshopViewDto.getId())
                        .workshopName(workshopViewDto.getName())
                        .workshopCode(workshopViewDto.getCode())
                        .number(0)
                        .build();
                build.setTenantId(fire.getTenantId());
                allItemList.add(build);
            }
        }


        //刷新配置工段
        List<ModelWorkshopCourseViewDto> workshopCourseViewDtoList = workshopCourseClient.queryList(ModelWorkshopCourseQueryDto.builder()
                .eqModelId(fire.getModelId())
                .status(true)
                .tenantId(fire.getTenantId())
                .build());
        if (CollectionUtil.isEmpty(workshopCourseViewDtoList)) {
            workshopCourseViewDtoList = new ArrayList<>();
        }
        for (ModelWorkshopCourseViewDto courseViewDto : workshopCourseViewDtoList) {
            MatingStatisticItem build = MatingStatisticItem.builder()
                    .modelId(fire.getModelId())
                    .modelCode(fire.getModelCode())
                    .instructFormCode(fire.getInstructFormCode())
                    .modelPartName(courseViewDto.getPartName())
                    .modelPartId(courseViewDto.getModelPartId())
                    .partCode(courseViewDto.getPartCode())
                    .workshopId(courseViewDto.getDataWorkshopId())
                    .workshopName(courseViewDto.getDataWorkshopName())
                    .workshopCode(courseViewDto.getDataWorkshopCode())
                    .number(0)
                    .build();
            build.setTenantId(fire.getTenantId());
            allItemList.add(build);
        }
        VOUtil.fillCreateListSpecial(allItemList);
        itemBiz.saveBatch(allItemList);
        return allItemList;
    }


}
