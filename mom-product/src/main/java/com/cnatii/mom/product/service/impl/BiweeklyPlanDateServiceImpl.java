package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.client.HangerLineClient;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanAddDto;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanDateAddDto;
import com.cnatii.mom.common.product.dto.add.BiweeklyPlanItemAddDto;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanDateModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.InstructFormCropSortViewDto;
import com.cnatii.mom.product.biz.BiweeklyPlanBiz;
import com.cnatii.mom.product.biz.BiweeklyPlanDateBiz;
import com.cnatii.mom.product.biz.BiweeklyPlanItemBiz;
import com.cnatii.mom.product.biz.InstructFormCropSortBiz;
import com.cnatii.mom.product.entity.BiweeklyPlan;
import com.cnatii.mom.product.entity.BiweeklyPlanDate;
import com.cnatii.mom.product.entity.BiweeklyPlanItem;
import com.cnatii.mom.product.entity.InstructFormCropSort;
import com.cnatii.mom.product.service.*;
import com.cnatii.mom.product.vo.input.BiweeklyPlanDatePutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiBiweeklyPlanDateNumberVo;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 双周计划日期关联表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@Service
@Slf4j
@Transactional(rollbackFor = Exception.class)
public class BiweeklyPlanDateServiceImpl implements BiweeklyPlanDateService {


    @Resource
    private BiweeklyPlanBiz biweeklyPlanBiz;

    @Resource
    private BiweeklyPlanDateBiz biz;
    @Resource
    private BiweeklyPlanItemBiz biweeklyPlanItemBiz;

    @Resource
    private BiweeklyPlanItemService biweeklyPlanItemService;

    @Resource
    private CalendarSettingDeptService calendarSettingDeptService;

    @Resource
    private HangerLineClient hangerLineClient;

    @Resource
    private BiweeklyPlanService biweeklyPlanService;

    @Resource
    private InstructFormCropSortService instructFormCropSortService;

    @Resource
    private InstructFormCropSortBiz instructFormCropSortBiz;

    @Resource
    private AccountDeptClient accountDeptClient;


    //双周计划按照日期目标产量总件数
    @Override
    public String biweePlanImportDate(MultipartFile file, String biweeklyPlanId, String deptId, List<LocalDate> plantTimeList) {


        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<EasyPoiBiweeklyPlanDateNumberVo> importList = new ArrayList<>();
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiBiweeklyPlanDateNumberVo.class , params);

        } catch (Exception e) {
            log.error("款式导入失败：" + e.getMessage());
            throw new ServiceException(e.getMessage());
        }

        checkImportData(importList);

        //日期+ 目标数量
        Map<LocalDate, Integer> dateAndNumberMap = importList.stream().collect(Collectors.toMap(EasyPoiBiweeklyPlanDateNumberVo::getBiweeklyDate, EasyPoiBiweeklyPlanDateNumberVo::getTargetNumber));


        //如果第一次进来按照新增处理的话，没有主数据id的
        if (StrUtil.isBlank(biweeklyPlanId) || "0".equals(biweeklyPlanId)){
            //新增计划数据
//            List<HangerLineViewDto> lineViewDtos = checkLineExists(deptId);
//
//
//            HangerLineViewDto lineViewDto = lineViewDtos.get(0);
//            String lineName = lineViewDto.getLineName();
//            String lineCode = lineViewDto.getLineCode();
//            String lineId = lineViewDto.getId();

            AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(deptId).build());
            if (ObjectUtil.isEmpty(accountDeptViewDto)){
                throw new CheckedException("部门不存在");
            }

            //更新一下历史的状态 -->需要拿到一个最新的数据
            checkHistoryData(deptId);

            //主数据时间范围
            LocalDate plantStartTime = plantTimeList.get(0);
            LocalDate plantEndTime = plantTimeList.get(plantTimeList.size() -1 );

            //保存计划主数据
            String newBiweeklyPlanId = IdUtil.getSnowflakeNextIdStr();
            BiweeklyPlanAddDto planAddDto = BiweeklyPlanAddDto.builder().build();
            planAddDto.setId(newBiweeklyPlanId);
//            planAddDto.setHangerLineId(lineId);
//            planAddDto.setHangerLineCode(lineCode);
//            planAddDto.setHangerLineName(lineName);
            planAddDto.setDeptId(deptId);
            planAddDto.setDeptName(accountDeptViewDto.getName());
            planAddDto.setPlantType(1);
            planAddDto.setPlantRefreshTime(LocalDate.now());
            planAddDto.setLastStatus(Boolean.TRUE);
            planAddDto.setPlantNumber(0);
            planAddDto.setPlantEndTime(plantEndTime);
            planAddDto.setPlantStartTime(plantStartTime);
            //保存数据
            Boolean saveFlag = biweeklyPlanBiz.add(planAddDto);


            //保存日期数据
            ArrayList<BiweeklyPlanDateAddDto> planDateAddDtos = new ArrayList<>();
            for (LocalDate localDate : plantTimeList) {
                DayOfWeek dayOfWeek = localDate.getDayOfWeek();
                BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

                planDateAddDto.setProductBiweeklyPlanId(newBiweeklyPlanId);
                planDateAddDto.setPlantTime(localDate);
                planDateAddDto.setWeek(dayOfWeek.getValue());
                //默认计划为0
                planDateAddDto.setDatePlantNumber(0);
                planDateAddDto.setDeptId(deptId);

                planDateAddDto.setTargetNumber(dateAndNumberMap.get(localDate));

                planDateAddDtos.add(planDateAddDto);
            }
            Boolean aBoolean = biz.batchAdd(planDateAddDtos);
            if (!aBoolean || !saveFlag){
                throw new ServiceException("保存失败");
            }

            return newBiweeklyPlanId;


        }else {
            //更新计划数据
            //查询校验双周计划关联时间 --->  查询范内的时间日期
            BiweeklyPlanDateQueryDto planDateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanId(biweeklyPlanId).build();
            planDateQueryDto.setStartPlantTime(plantTimeList.get(0));
            planDateQueryDto.setEndPlantTime(plantTimeList.get(plantTimeList.size()-1));
            List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(planDateQueryDto);

            Map<LocalDate, BiweeklyPlanDate> biweeklyPlanDateMap = new HashMap<>();
            if (CollUtil.isNotEmpty(biweeklyPlanDates)){
                biweeklyPlanDateMap = biweeklyPlanDates.stream().collect(Collectors.toMap(BiweeklyPlanDate::getPlantTime, Function.identity(), (k1, k2) -> k2));
            }

            List<BiweeklyPlanDate> updatePlanDates = new ArrayList<>();
            List<BiweeklyPlanDate> addPlanDates = new ArrayList<>();
            //遍历传过来的日期时间
            initPlantTime(biweeklyPlanId, plantTimeList, dateAndNumberMap, biweeklyPlanDateMap, updatePlanDates, addPlanDates);

/*            for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {

                LocalDate plantTime = biweeklyPlanDate.getPlantTime();
                Integer targetNumber = dateAndNumberMap.get(plantTime);
                biweeklyPlanDate.setTargetNumber(targetNumber);
            }*/

            boolean updateFlg = true;
            boolean addFlg = true;
            if (CollUtil.isNotEmpty(updatePlanDates)){
                 updateFlg = biz.updateBatchById(updatePlanDates);
            }
            if (CollUtil.isNotEmpty(addPlanDates)){
                 addFlg = biz.saveOrUpdateBatch(addPlanDates);
            }

//            boolean updateFlg = biz.updateBatchById(biweeklyPlanDates);
            if (!updateFlg || !addFlg){
                throw new ServiceException("更新失败");
            }
            return biweeklyPlanId;
        }
    }

    /**
     * 初始工厂时间
     *
     * @param biweeklyPlanId      双周计划id
     * @param plantTimeList       工厂时间表
     * @param dateAndNumberMap    日期和数字图
     * @param biweeklyPlanDateMap 双周计划日期图
     * @param updatePlanDates     更新计划日期
     * @param addPlanDates        添加计划日期
     */
    private void initPlantTime(String biweeklyPlanId, List<LocalDate> plantTimeList, Map<LocalDate, Integer> dateAndNumberMap, Map<LocalDate, BiweeklyPlanDate> biweeklyPlanDateMap, List<BiweeklyPlanDate> updatePlanDates, List<BiweeklyPlanDate> addPlanDates) {
        for (LocalDate plantTime : plantTimeList) {
            Integer targetNumber = dateAndNumberMap.get(plantTime);
            if (targetNumber == null){
                continue;
            }

            if (CollUtil.isNotEmpty(biweeklyPlanDateMap)){
                BiweeklyPlanDate biweeklyPlanDate = biweeklyPlanDateMap.get(plantTime);

                //有历史数据更新，没新增
                if (ObjectUtil.isNotEmpty(biweeklyPlanDate)){
                    biweeklyPlanDate.setTargetNumber(targetNumber);
                    updatePlanDates.add(biweeklyPlanDate);
                }else {

                    BiweeklyPlanDate planDate = BiweeklyPlanDate.builder().build();
                    addPlanDates.add(planDate);


                    DayOfWeek dayOfWeek = plantTime.getDayOfWeek();

                    planDate.setProductBiweeklyPlanId(biweeklyPlanId);
                    planDate.setPlantTime(plantTime);
                    planDate.setWeek(dayOfWeek.getValue());
                    //默认0
                    planDate.setDatePlantNumber(0);
                    planDate.setTargetNumber(targetNumber);

                }
            }else {

                //没有历史数据直接新增
                BiweeklyPlanDate planDate = BiweeklyPlanDate.builder().build();
                addPlanDates.add(planDate);


                DayOfWeek dayOfWeek = plantTime.getDayOfWeek();

                planDate.setProductBiweeklyPlanId(biweeklyPlanId);
                planDate.setPlantTime(plantTime);
                planDate.setWeek(dayOfWeek.getValue());
                //默认0
                planDate.setDatePlantNumber(0);
                planDate.setTargetNumber(targetNumber);
            }
        }
    }

    /**
     * 检查线路是否存在
     *
     * @param hangerLineId 吊架线id
     * @return {@link List }<{@link HangerLineViewDto }>
     */
    private List<HangerLineViewDto> checkLineExists(String hangerLineId) {
        List<HangerLineViewDto> lineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().id(hangerLineId).build());
        if (CollUtil.isEmpty(lineViewDtos)){
            throw new ServiceException("查询不到产线数据");
        }
        return lineViewDtos;
    }

    /**
     * 检查历史数据
     *
     * @param deptId 线路id
     */
    private void checkHistoryData(String deptId) {
        List<BiweeklyPlan> biweeklyPlanList = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().deptId(deptId).build());
        if (CollUtil.isNotEmpty(biweeklyPlanList)){
            throw new ServiceException("已有计划数据，需刷新");
        }
    }

    /**
     * 检查导入数据
     *
     * @param importList 进口清单
     */
    private static void checkImportData(List<EasyPoiBiweeklyPlanDateNumberVo> importList) {
        if (CollUtil.isEmpty(importList)){
            throw new ServiceException("导入数据为空");
        }

        //校验里面日期数据
        importList.forEach(f -> {
            if (f.getBiweeklyDate() == null || f.getTargetNumber() == null){
                throw new ServiceException("数据都得必填");
            }
        });
    }

    /**
     * 双周计划日期顺延
     * @param productBiweeklyPlanDateId
     * @return
     */
    @Override
    public Boolean datePostpone(String productBiweeklyPlanDateId) {

        BiweeklyPlanDate biweeklyPlanDate = biz.queryById(productBiweeklyPlanDateId);
        if (ObjectUtil.isEmpty(biweeklyPlanDate)){
            throw new ServiceException("传入日期为空");
        }
        //双周计划主数据
        BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryById(biweeklyPlanDate.getProductBiweeklyPlanId());

        //双周计划对应的日期
        BiweeklyPlanDateQueryDto dateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanId(biweeklyPlanDate.getProductBiweeklyPlanId()).deptId(biweeklyPlanDate.getDeptId()).build();
        dateQueryDto.setSortColumn("+plantTime");
        List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(dateQueryDto);


        //过滤后面的日期
        List<BiweeklyPlanDate> planDates = biweeklyPlanDates.stream().filter(f -> f.getPlantTime().compareTo(biweeklyPlanDate.getPlantTime()) >= 0).toList();
        if (CollUtil.isEmpty(planDates)){
            throw new ServiceException("查询日期有误,顺延失败");
        }

        //查询开始时间(也要向后一天，因为是顺延的) ----> 开始时间取最后一天的，顺延也以最后一天为主
        BiweeklyPlanDate endPlantDate = planDates.get(planDates.size() - 1);
        LocalDate startPlantTime = endPlantDate.getPlantTime().plusDays(1);
        //查询结束时间 默认向后推送7天,防止刚好顺延的一天放假了
        LocalDate endLocalDate = endPlantDate.getPlantTime().plusDays(7);


        CalendarSettingDeptQueryDto settingDeptQueryDto = CalendarSettingDeptQueryDto.builder().build();
        settingDeptQueryDto.setDeptWorkDateInterval(Arrays.asList(startPlantTime,endLocalDate));
        settingDeptQueryDto.setAccountDeptId(biweeklyPlan.getHangerLineId());

        List<LocalDate> localDates = calendarSettingDeptService.filterDeptCalendar(settingDeptQueryDto);

        //跳过第一条数据，往后每一天对应的是正常的更新日期
        List<LocalDate> dateList = new ArrayList<>(planDates.stream().map(BiweeklyPlanDate::getPlantTime).skip(1).toList());

        //新增一条空的日期数据 -- > 1 2 3 4  如果 3顺延的话，3的数据更改为 3 4 顺延 45，  新增3数据
        BiweeklyPlanDate newDateEntity = BiweeklyPlanDate.builder().build();
        BeanUtil.copyProperties(biweeklyPlanDate,newDateEntity);
        newDateEntity.setId(null);
        newDateEntity.setTargetNumber(0);
        newDateEntity.setDatePlantNumber(0);
        biz.save(newDateEntity);

        List<String> biweeklyPlanDateIdList = planDates.stream().map(BiweeklyPlanDate::getId).toList();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(biweeklyPlanDateIdList).build());
        if (CollUtil.isEmpty(biweeklyPlanItems)){
            throw new ServiceException("没有计划详细顺序号数据不可顺延");
        }

        Map<String, List<BiweeklyPlanItem>> dateIdItemGroupMap = biweeklyPlanItems.stream().collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));

        //其余的数据进行顺延
        if (localDates.size() > 1){
            //顺延是需要顺延已经被选择的数据，理论上来说，每次要以最后一天为标准
            dateList.addAll(localDates);

            //顺延日期
            for (int i = 0; i < planDates.size(); i++) {
                BiweeklyPlanDate planDate = planDates.get(i);
                planDate.setPlantTime(dateList.get(i));
                planDate.setWeek(planDate.getPlantTime().getDayOfWeek().getValue());

            }

            //修改计划结束日期
            biweeklyPlan.setPlantEndTime(planDates.get(planDates.size()-1).getPlantTime());
            biweeklyPlanBiz.updateById(biweeklyPlan);

            //修改计划详情的日期数据
            ArrayList<BiweeklyPlanItem> planItemArrayList = new ArrayList<>();
            planDates.forEach(f ->{
                List<BiweeklyPlanItem> planItems = dateIdItemGroupMap.get(f.getId());
                if (CollUtil.isNotEmpty(planItems)){
                    planItems.forEach(f1 ->{
                        f1.setPlantTime(f.getPlantTime());
                    });
                    planItemArrayList.addAll(planItems);
                }
            });
           biweeklyPlanItemBiz.updateBatchById(planItemArrayList);

            return biz.updateBatchById(planDates);

        }else {
            //特殊情况 （向后查询90天）
            endLocalDate = endLocalDate.plusDays(90);
            settingDeptQueryDto.setDeptWorkDateInterval(Arrays.asList(startPlantTime,endLocalDate));

            List<LocalDate> localDateList = calendarSettingDeptService.filterDeptCalendar(settingDeptQueryDto);
            //查询出来的顺延日期大于或者等于需要顺延的日期才可以设置，不然继续将结束时间往后面加
            if (localDateList.size() > 1){
                dateList.addAll(localDates);
                //顺延日期
                for (int i = 0; i < planDates.size(); i++) {
                    BiweeklyPlanDate planDate = planDates.get(i);
                    planDate.setPlantTime(dateList.get(i));
                    planDate.setWeek(planDate.getPlantTime().getDayOfWeek().getValue());

                }

                //修改计划结束日期
                biweeklyPlan.setPlantEndTime(planDates.get(planDates.size()-1).getPlantTime());
                biweeklyPlanBiz.updateById(biweeklyPlan);

                //修改计划详情的日期数据
                planDates.forEach(f ->{
                    List<BiweeklyPlanItem> planItems = dateIdItemGroupMap.get(f.getId());
                    planItems.forEach(f1 ->{
                        f1.setPlantTime(f.getPlantTime());
                    });
                });
                biweeklyPlanItemBiz.updateBatchById(biweeklyPlanItems);

                return biz.updateBatchById(planDates);


            }else {
                throw new ServiceException("顺延日期90天后全是假期,有异常");
            }
        }
    }

    /**
     * 更新双周计划日期数据（如果没有则直接新增最新计划数据）
     * 防止数据是第一次新增过来的
     * @param dateModifyDto
     * @return
     */
    @Override
    public String updatePlanDate(BiweeklyPlanDateModifyDto dateModifyDto) {

        if (StrUtil.isNotBlank(dateModifyDto.getId())){
            Boolean aBoolean = biz.update(dateModifyDto);

            String id = dateModifyDto.getId();
            BiweeklyPlanDate biweeklyPlanDate = biz.queryById(id);

            return biweeklyPlanDate.getProductBiweeklyPlanId();
        }else if (StrUtil.isNotBlank(dateModifyDto.getProductBiweeklyPlanId())){
            //因为前端改成不需要刷新,所以需要再查一遍,不然没id
            BiweeklyPlanDate biweeklyPlanDate = biz.queryByModel(BiweeklyPlanDateQueryDto.builder().plantTime(dateModifyDto.getPlantTime()).productBiweeklyPlanId(dateModifyDto.getProductBiweeklyPlanId()).build());
            if (ObjectUtil.isNotEmpty(biweeklyPlanDate)){
                dateModifyDto.setId(biweeklyPlanDate.getId());
                biz.update(dateModifyDto);
                return biweeklyPlanDate.getProductBiweeklyPlanId();
            }
        }

        if (StrUtil.isBlank(dateModifyDto.getDeptId())){
            throw new ServiceException("部门id不能为空");
        }


//        List<HangerLineViewDto> lineViewDtos = checkLineExists(dateModifyDto.getHangerLineId());
//
//
//        HangerLineViewDto lineViewDto = lineViewDtos.get(0);
//        String lineName = lineViewDto.getLineName();
//        String lineCode = lineViewDto.getLineCode();
//        String lineId = lineViewDto.getId();

        List<LocalDate> plantTimeList = dateModifyDto.getPlantTimeList();
        if (CollUtil.isEmpty(plantTimeList)){
            throw new ServiceException("未传计划日期");
        }
        //主数据时间范围
        LocalDate plantStartTime = plantTimeList.get(0);
        LocalDate plantEndTime = plantTimeList.get(plantTimeList.size() -1 );

        //更新一下历史的状态 -->需要拿到一个最新的数据
//        List<BiweeklyPlan> biweeklyPlanList = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().hangerLineId(lineId).build());
//        if (CollUtil.isNotEmpty(biweeklyPlanList)) {
//            biweeklyPlanList.forEach(f -> {
//                f.setLastStatus(Boolean.FALSE);
//            });
//            biweeklyPlanBiz.updateBatchById(biweeklyPlanList);
//        }

        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(dateModifyDto.getDeptId()).build());
        if (Objects.isNull(accountDeptViewDto)){
            throw new CheckedException("部门信息不存在");
        }

        //保存计划主数据
        String biweeklyPlanId =dateModifyDto.getProductBiweeklyPlanId();

        if (StrUtil.isBlank(biweeklyPlanId)){

            //校验是否已存计划数据
            checkHistoryData(dateModifyDto.getDeptId());

            biweeklyPlanId =  IdUtil.getSnowflakeNextIdStr();
            BiweeklyPlanAddDto planAddDto = BiweeklyPlanAddDto.builder().build();
            planAddDto.setId(biweeklyPlanId);
//            planAddDto.setHangerLineId(lineId);
//            planAddDto.setHangerLineCode(lineCode);
//            planAddDto.setHangerLineName(lineName);
            planAddDto.setDeptName(accountDeptViewDto.getName());
            planAddDto.setDeptId(accountDeptViewDto.getId());
            planAddDto.setPlantType(1);
            planAddDto.setPlantRefreshTime(LocalDate.now());
            planAddDto.setLastStatus(Boolean.TRUE);
            planAddDto.setPlantNumber(0);
            planAddDto.setPlantEndTime(plantEndTime);
            planAddDto.setPlantStartTime(plantStartTime);
            //保存数据
            Boolean saveFlag = biweeklyPlanBiz.add(planAddDto);

            //保存日期数据
            ArrayList<BiweeklyPlanDateAddDto> planDateAddDtos = new ArrayList<>();
            for (LocalDate localDate : plantTimeList) {
                DayOfWeek dayOfWeek = localDate.getDayOfWeek();
                BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

                planDateAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
                planDateAddDto.setPlantTime(localDate);
                planDateAddDto.setWeek(dayOfWeek.getValue());
                //默认0
                planDateAddDto.setDatePlantNumber(0);
                if (localDate.compareTo(dateModifyDto.getPlantTime()) == 0){
                    planDateAddDto.setTargetNumber(dateModifyDto.getTargetNumber());
                }else {
                    planDateAddDto.setTargetNumber(0);
                }
                planDateAddDtos.add(planDateAddDto);
            }
            Boolean aBoolean = biz.batchAdd(planDateAddDtos);
            if (!aBoolean || !saveFlag){
                throw new ServiceException("保存失败");
            }
        }else {
            LocalDate localDate = dateModifyDto.getPlantTime();
            DayOfWeek dayOfWeek = localDate.getDayOfWeek();
            BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

            planDateAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
            planDateAddDto.setPlantTime(localDate);
            planDateAddDto.setWeek(dayOfWeek.getValue());
            //默认0
            planDateAddDto.setDatePlantNumber(0);
            planDateAddDto.setTargetNumber(dateModifyDto.getTargetNumber());
            String add = biz.add(planDateAddDto);
            if (StrUtil.isBlank(add)){
                throw new ServiceException("保存失败");
            }
        }


        return biweeklyPlanId;

    }

    /**
     * 批量修改双周计划日期数据
     * @param dateModifyDto
     * @return
     */
    @Override
    public String batchUpdatePlanDate(BiweeklyPlanDateModifyDto dateModifyDto) {

        if (CollUtil.isEmpty(dateModifyDto.getPlantTimeList()) || dateModifyDto.getTargetNumber() == null || dateModifyDto.getTargetNumber() <= 0){
            throw new ServiceException("时间或者目标产量为传入");
        }
        if (StrUtil.isBlank(dateModifyDto.getDeptId())){
            throw new ServiceException("班组不能为空");
        }

        //已有主计划id,直接保存数据
        if (StrUtil.isNotBlank(dateModifyDto.getProductBiweeklyPlanId())){


            List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(BiweeklyPlanDateQueryDto.builder().plantTimeList(dateModifyDto.getPlantTimeList()).deptId(dateModifyDto.getDeptId()).productBiweeklyPlanId(dateModifyDto.getProductBiweeklyPlanId()).build());
            //当前日期全部新增
            if (CollUtil.isEmpty(biweeklyPlanDates)){

                List<BiweeklyPlanDateAddDto> planDateAddDtos = dateModifyDto.getPlantTimeList().stream().map(localDate -> {
                    DayOfWeek dayOfWeek = localDate.getDayOfWeek();
                    BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

                    planDateAddDto.setProductBiweeklyPlanId(dateModifyDto.getProductBiweeklyPlanId());
                    planDateAddDto.setPlantTime(localDate);
                    planDateAddDto.setWeek(dayOfWeek.getValue());
                    //默认0
                    planDateAddDto.setDatePlantNumber(0);
                    planDateAddDto.setTargetNumber(dateModifyDto.getTargetNumber());
                    planDateAddDto.setDeptId(dateModifyDto.getDeptId());

                    return planDateAddDto;
                }).collect(Collectors.toList());

                biz.batchAdd(planDateAddDtos);

                return dateModifyDto.getProductBiweeklyPlanId();
            }

            //当前日期有部分更新或者新增
            Map<LocalDate, BiweeklyPlanDate> planDateMap = biweeklyPlanDates.stream().collect(Collectors.toMap(BiweeklyPlanDate::getPlantTime, Function.identity()));

            for (LocalDate localDate : dateModifyDto.getPlantTimeList()) {
                BiweeklyPlanDate biweeklyPlanDate = planDateMap.get(localDate);
                if (ObjectUtil.isNotEmpty(biweeklyPlanDate)){
                    biweeklyPlanDate.setTargetNumber(dateModifyDto.getTargetNumber());
                    biweeklyPlanDate.setDeptId(dateModifyDto.getDeptId());
                    biz.updateById(biweeklyPlanDate);
                }else {
                    DayOfWeek dayOfWeek = localDate.getDayOfWeek();
                    BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

                    planDateAddDto.setProductBiweeklyPlanId(dateModifyDto.getProductBiweeklyPlanId());
                    planDateAddDto.setPlantTime(localDate);
                    planDateAddDto.setWeek(dayOfWeek.getValue());
                    //默认0
                    planDateAddDto.setDatePlantNumber(0);
                    planDateAddDto.setDeptId(dateModifyDto.getDeptId());
                    planDateAddDto.setTargetNumber(dateModifyDto.getTargetNumber());

                    biz.add(planDateAddDto);
                }
            }
            return dateModifyDto.getProductBiweeklyPlanId();
        }


//        List<HangerLineViewDto> lineViewDtos = checkLineExists(dateModifyDto.getHangerLineId());
//
//        HangerLineViewDto lineViewDto = lineViewDtos.iterator().next();
//        String lineName = lineViewDto.getLineName();
//        String lineCode = lineViewDto.getLineCode();
//        String lineId = lineViewDto.getId();

        List<LocalDate> plantTimeList = dateModifyDto.getPlantTimeList();
        if (CollUtil.isEmpty(plantTimeList)){
            throw new ServiceException("未传计划日期");
        }

        AccountDeptViewDto accountDeptViewDto = accountDeptClient.queryById(AccountDeptQueryDto.builder().id(dateModifyDto.getDeptId()).build());
        if (Objects.isNull(accountDeptViewDto)){
            throw new CheckedException("部门信息不存在");
        }

        //主数据时间范围

        //校验是否已存计划数据
        checkHistoryData(dateModifyDto.getDeptId());

        String biweeklyPlanId =  IdUtil.getSnowflakeNextIdStr();
        BiweeklyPlanAddDto planAddDto = BiweeklyPlanAddDto.builder().build();
        planAddDto.setId(biweeklyPlanId);
//        planAddDto.setHangerLineId(lineId);
//        planAddDto.setHangerLineCode(lineCode);
//        planAddDto.setHangerLineName(lineName);
        planAddDto.setDeptId(accountDeptViewDto.getId());
        planAddDto.setDeptName(accountDeptViewDto.getName());
        planAddDto.setPlantType(1);
        planAddDto.setPlantRefreshTime(LocalDate.now());
        planAddDto.setLastStatus(Boolean.TRUE);
        planAddDto.setPlantNumber(0);
        planAddDto.setPlantEndTime(plantTimeList.get(0));
        planAddDto.setPlantStartTime(plantTimeList.get(plantTimeList.size()-1));
        //保存数据
        Boolean saveFlag = biweeklyPlanBiz.add(planAddDto);


        //保存日期数据
        ArrayList<BiweeklyPlanDateAddDto> planDateAddDtos = new ArrayList<>();
        for (LocalDate localDate : plantTimeList) {
            DayOfWeek dayOfWeek = localDate.getDayOfWeek();
            BiweeklyPlanDateAddDto planDateAddDto = BiweeklyPlanDateAddDto.builder().build();

            planDateAddDto.setProductBiweeklyPlanId(biweeklyPlanId);
            planDateAddDto.setPlantTime(localDate);
            planDateAddDto.setWeek(dayOfWeek.getValue());
            //默认0
            planDateAddDto.setDatePlantNumber(0);
            planDateAddDto.setDeptId(dateModifyDto.getDeptId());
            planDateAddDto.setTargetNumber(dateModifyDto.getTargetNumber());
            planDateAddDtos.add(planDateAddDto);
        }
        Boolean aBoolean = biz.batchAdd(planDateAddDtos);
        if (!aBoolean || !saveFlag){
            throw new ServiceException("保存失败");
        }


        return biweeklyPlanId;

    }

    /**
     * 双周计划明细顺延
     *
     * @param datePutVo 产品双周计划项目明细id
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/12/13 17:01:33
     */
    @Override
    public Boolean datePostponeItem(BiweeklyPlanDatePutVo datePutVo) {

        if (StrUtil.isBlank(datePutVo.getDeptId())){
            throw new ServiceException("部门id不能为空");
        }

        BiweeklyPlanItem biweeklyPlanItem = biweeklyPlanItemBiz.queryById(datePutVo.getProductBiweeklyPlanItemId());
        if (ObjectUtil.isEmpty(biweeklyPlanItem)){
            throw new ServiceException("传入明细数据不存在");
        }
        //双周计划主数据
        BiweeklyPlan biweeklyPlan = biweeklyPlanBiz.queryById(biweeklyPlanItem.getProductBiweeklyPlanId());

        //获取当前日期数据
        BiweeklyPlanDate biweeklyPlanDate = biz.queryById(biweeklyPlanItem.getProductBiweeklyPlanDateId());

        //双周计划对应的日期
        BiweeklyPlanDateQueryDto dateQueryDto = BiweeklyPlanDateQueryDto.builder().productBiweeklyPlanId(biweeklyPlan.getId()).deptId(biweeklyPlanItem.getDeptId()).build();
        dateQueryDto.setSortColumn("+plantTime");
        List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(dateQueryDto);

        //过滤后面的日期
        List<BiweeklyPlanDate> planDates = biweeklyPlanDates.stream().filter(f -> f.getPlantTime().compareTo(biweeklyPlanDate.getPlantTime()) > 0 ).toList();
        if (CollUtil.isEmpty(planDates)){
            throw new ServiceException("查询日期有误,顺延失败");
        }

        ArrayNode plantDateListNode = JsonUtils.createJson().arrayNode();
        ArrayNode plantDateListNewNode = JsonUtils.createJson().arrayNode();
        planDates.forEach(f ->{
            if (f.getTargetNumber() != null && f.getTargetNumber() > 0){
                plantDateListNewNode.add(f.getPlantTime().toString());
            }
            plantDateListNode.add(f.getPlantTime().toString());
        });
        List<String> biweeklyPlanDateIds = planDates.stream().map(BiweeklyPlanDate::getId).distinct().toList();

        // 查询后面的日期对应的明细数据 修改对应顺序号 要确保顺延还是按照当前预排的顺序执行
        updateBiweekPlanDateSortNum(datePutVo, biweeklyPlanDateIds,biweeklyPlanItem,biweeklyPlanDate,biweeklyPlanDates);

        // 当前预排产明细日期下面的日期 全部清除排产信息 并重新预排
        ObjectNode objectNode = JsonUtils.createJson();
        objectNode.put("productBiweeklyPlanId", biweeklyPlan.getId());
        objectNode.put("styleId", datePutVo.getStyleId());
        objectNode.put("deptId", datePutVo.getDeptId());
        objectNode.put("hangerLineId", datePutVo.getHangerLineId());
        objectNode.set("plantDateList", plantDateListNode);
        biweeklyPlanItemService.batchDeleteDateList(objectNode);

        // 删除当前的预排产明细
        biweeklyPlanItemService.deleteOne(datePutVo.getProductBiweeklyPlanItemId());

        // 批量清除预排数据之后 再反查下 待排信息
        List<InstructFormCropSortViewDto> instructFormCropSortViewDtos = instructFormCropSortService.querySortList(InstructFormCropSortQueryDto.builder()
                .instructFormId(datePutVo.getInstructFormId()).planStatus(1).styleId(datePutVo.getStyleId()).build());

        if (CollUtil.isEmpty(instructFormCropSortViewDtos)){
            throw new ServiceException("顺延失败,当前排产单无待排产信息");
        }

        ArrayNode instructFormCropSortListNode = JsonUtils.createJson().arrayNode();
        instructFormCropSortViewDtos.forEach(f -> {
            f.setCreateTime(null);
            f.setUpdateTime(null);
            instructFormCropSortListNode.addPOJO(f);
        });

        // 重新预排
        ObjectNode createNode = JsonUtils.createJson();
        createNode.put("productInstructFormId", datePutVo.getInstructFormId());
        createNode.put("productBiweeklyPlanId", biweeklyPlan.getId());
        createNode.put("hangerLineId", datePutVo.getHangerLineId());
        createNode.put("deptId", datePutVo.getDeptId());
        createNode.set("biweeklyInstructFormSortList",instructFormCropSortListNode);
        createNode.set("plantDateList", plantDateListNewNode);
        biweeklyPlanService.beforehandScheduling(createNode);

        return Boolean.TRUE;
    }

    private void updateBiweekPlanDateSortNum(BiweeklyPlanDatePutVo datePutVo, List<String> biweeklyPlanDateIds,BiweeklyPlanItem biweeklyPlanItem,BiweeklyPlanDate biweeklyPlanDate,List<BiweeklyPlanDate> biweeklyPlanDates) {
        // 获取顺延当日和后面的日期
        List<BiweeklyPlanDate> planDates = biweeklyPlanDates.stream().filter(f -> f.getPlantTime().compareTo(biweeklyPlanDate.getPlantTime()) >= 0 ).toList();
        // 查询顺延后面日期的所有排产明细数据
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanDateIdList(biweeklyPlanDateIds).build());
        Map<String, List<BiweeklyPlanItem>> biweeklyPlanItemMap = new HashMap<>();
        Map<String, InstructFormCropSort> instructFormCropSortHashMap = new HashMap<>();
        // 查询每个预排产明细数据对应的导入顺序号 并排序 然后按照排产日期分组
        if (CollUtil.isNotEmpty(biweeklyPlanItems)){
            // 被顺延的要单独处理 因为一个排产日期下面可能有多个明细数据 单独处理对应要顺延的数据就行
            biweeklyPlanItems.add(biweeklyPlanItem);
            List<String> instructFormCropSortIds = biweeklyPlanItems.stream().map(BiweeklyPlanItem::getInstructFormCropSortId).toList();
            if (CollUtil.isNotEmpty(instructFormCropSortIds)){
                List<InstructFormCropSort> instructFormCropSorts = instructFormCropSortBiz.queryList(InstructFormCropSortQueryDto.builder().idList(instructFormCropSortIds).build());
                if (CollUtil.isNotEmpty(instructFormCropSorts)){
                    instructFormCropSortHashMap = instructFormCropSorts.stream().collect(Collectors.toMap(InstructFormCropSort::getId, Function.identity()));
                }
            }

            // 赋值顺序号
            for (BiweeklyPlanItem b : biweeklyPlanItems) {
                if (instructFormCropSortHashMap.containsKey(b.getInstructFormCropSortId())){
                    b.setBiweeklyPlanSortNum(instructFormCropSortHashMap.get(b.getInstructFormCropSortId()).getBiweeklyPlanSortNum());
                }
            }

            // 分组 按照排产日期分组
            biweeklyPlanItemMap = biweeklyPlanItems.stream().sorted(Comparator.comparing(BiweeklyPlanItem::getBiweeklyPlanSortNum)).collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));
        }

        // 最终需要累加顺序号的排产信息
        List<InstructFormCropSort> instructFormCropSorts = new ArrayList<>();
        // 查询未排的顺序号信息
        InstructFormCropSortQueryDto instructFormCropSortQueryDto = InstructFormCropSortQueryDto.builder().instructFormId(datePutVo.getInstructFormId()).planStatus(1).build();
        instructFormCropSortQueryDto.setSortColumn("+biweeklyPlanSortNum");
        List<InstructFormCropSort> instructFormCropSortList = instructFormCropSortBiz.queryList(instructFormCropSortQueryDto);

        // 按照顺序排列好 未排产的明细数据 放到最后
        Map<String, InstructFormCropSort> finalInstructFormCropSortHashMap = instructFormCropSortHashMap;
        for (BiweeklyPlanDate planDate : planDates) {
            if (biweeklyPlanItemMap.containsKey(planDate.getId())){
                List<BiweeklyPlanItem> biweeklyPlanItemList = biweeklyPlanItemMap.get(planDate.getId());
                biweeklyPlanItemList.forEach(f -> {
                    if (finalInstructFormCropSortHashMap.containsKey(f.getInstructFormCropSortId())){
                        InstructFormCropSort instructFormCropSort = finalInstructFormCropSortHashMap.get(f.getInstructFormCropSortId());
                        instructFormCropSorts.add(instructFormCropSort);
                    }
                });
            }
        }
        instructFormCropSorts.addAll(instructFormCropSortList);

        // 比如当前要顺延的顺序号是 65 然后后面日期的排产明细数据的顺序号全部跟着累加 66，67，68，69，70 最后在累加未排产的数据 71，72，73，74，75
        if (CollUtil.isNotEmpty(instructFormCropSorts)){
            Integer biweeklyPlanSortNum = instructFormCropSorts.get(0).getBiweeklyPlanSortNum();
            for (InstructFormCropSort instructFormCropSort : instructFormCropSorts) {
                biweeklyPlanSortNum++;
                instructFormCropSort.setBiweeklyPlanSortNum(biweeklyPlanSortNum);
            }
            instructFormCropSortBiz.updateBatchById(instructFormCropSorts);
        }
    }

    @Override
    public void fixHistoryData() {
        // 查询双周计划数据deptId为空的
        BiweeklyPlanDateQueryDto biweeklyPlanDateQueryDto = BiweeklyPlanDateQueryDto.builder().isNullDeptId(true).build();
        List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(biweeklyPlanDateQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanDates)){
            throw new ServiceException("修复失败，没有deptId为空的双周计划date数据");
        }
        List<String> biweeklyPlanDateIds = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getId).distinct().toList();
        List<String> planIdList = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getProductBiweeklyPlanId).distinct().toList();

        // 查询对应的明细数据
        Map<String, List<BiweeklyPlanItem>> bieekyPlanItemMap = new HashMap<>();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(planIdList).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItems)){
            bieekyPlanItemMap = biweeklyPlanItems.stream().filter(detail -> StrUtil.isNotBlank(detail.getDeptId())).collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));
        }

        List<BiweeklyPlanDate> updateBiweeklyPlanDateList = new ArrayList<>();
        for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {
            if (bieekyPlanItemMap.containsKey(biweeklyPlanDate.getId())){
                BiweeklyPlanItem biweeklyPlanItem = bieekyPlanItemMap.get(biweeklyPlanDate.getId()).get(0);
                biweeklyPlanDate.setDeptId(biweeklyPlanItem.getDeptId());
                updateBiweeklyPlanDateList.add(biweeklyPlanDate);
            }
        }

        if (CollUtil.isNotEmpty(updateBiweeklyPlanDateList)){
            biz.updateBatchById(biweeklyPlanDates);
        }

    }

    @Override
    public void fixHistoryData2() {
        // 查询双周计划数据deptId为空的
        BiweeklyPlanDateQueryDto biweeklyPlanDateQueryDto = BiweeklyPlanDateQueryDto.builder().isNullDeptId(true).build();
        List<BiweeklyPlanDate> biweeklyPlanDates = biz.queryList(biweeklyPlanDateQueryDto);
        if (CollUtil.isEmpty(biweeklyPlanDates)){
            throw new ServiceException("修复失败，没有deptId为空的双周计划date数据");
        }
        List<String> planIdList = biweeklyPlanDates.stream().map(BiweeklyPlanDate::getProductBiweeklyPlanId).distinct().toList();


        // 产线
        Map<String, List<HangerLineViewDto>> hangerLineViewDtoMap= new HashMap<>();
        List<HangerLineViewDto> hangerLineViewDtos = hangerLineClient.queryList(HangerLineQueryDto.builder().build());
        if (CollUtil.isNotEmpty(hangerLineViewDtos)){
            hangerLineViewDtoMap = hangerLineViewDtos.stream().filter(f -> StrUtil.isNotBlank(f.getDeptId())).collect(Collectors.groupingBy(HangerLineViewDto::getId));
        }

        // 双周计划主表
        Map<String, BiweeklyPlan> biweeklyPlanMap= new HashMap<>();
        List<BiweeklyPlan> biweeklyPlans = biweeklyPlanBiz.queryList(BiweeklyPlanQueryDto.builder().idList(planIdList).build());
        if (CollUtil.isNotEmpty(biweeklyPlans)){
           biweeklyPlanMap = biweeklyPlans.stream().collect(Collectors.toMap(BiweeklyPlan::getId, Function.identity()));
        }

        // 查询对应的明细数据
        Map<String, List<BiweeklyPlanItem>> bieekyPlanItemMap = new HashMap<>();
        List<BiweeklyPlanItem> biweeklyPlanItems = biweeklyPlanItemBiz.queryList(BiweeklyPlanItemQueryDto.builder().productBiweeklyPlanIdList(planIdList).build());
        if (CollUtil.isNotEmpty(biweeklyPlanItems)){
            bieekyPlanItemMap = biweeklyPlanItems.stream().filter(detail -> StrUtil.isBlank(detail.getDeptId())).collect(Collectors.groupingBy(BiweeklyPlanItem::getProductBiweeklyPlanDateId));
        }

        List<BiweeklyPlanDate> updateBiweeklyPlanDateList = new ArrayList<>();
        List<BiweeklyPlanItem> updateBiweeklyPlanItemList = new ArrayList<>();
        for (BiweeklyPlanDate biweeklyPlanDate : biweeklyPlanDates) {
            if (biweeklyPlanMap.containsKey(biweeklyPlanDate.getProductBiweeklyPlanId())){
                BiweeklyPlan biweeklyPlan = biweeklyPlanMap.get(biweeklyPlanDate.getProductBiweeklyPlanId());
                if (hangerLineViewDtoMap.containsKey(biweeklyPlan.getHangerLineId())){

                    HangerLineViewDto hangerLineViewDto = hangerLineViewDtoMap.get(biweeklyPlan.getHangerLineId()).get(0);
                    String[] deptIds = hangerLineViewDto.getDeptId().split(",");
                    biweeklyPlanDate.setDeptId(deptIds[0]);
                    updateBiweeklyPlanDateList.add(biweeklyPlanDate);

                    if (bieekyPlanItemMap.containsKey(biweeklyPlanDate.getId())){
                        List<BiweeklyPlanItem> biweeklyPlanItemList = bieekyPlanItemMap.get(biweeklyPlanDate.getId());
                        for (BiweeklyPlanItem biweeklyPlanItem : biweeklyPlanItemList) {
                            biweeklyPlanItem.setDeptId(deptIds[0]);
                            updateBiweeklyPlanItemList.add(biweeklyPlanItem);
                        }
                    }

                }
            }
        }

        if (CollUtil.isNotEmpty(updateBiweeklyPlanDateList)){
            biz.updateBatchById(biweeklyPlanDates);
        }
        if (CollUtil.isNotEmpty(updateBiweeklyPlanItemList)){
            biweeklyPlanItemBiz.updateBatchById(updateBiweeklyPlanItemList);
        }
    }

    private static void addItem(BiweeklyPlanDate planDate, BiweeklyPlanItem biweeklyPlanItem, Integer number, List<BiweeklyPlanItemAddDto> addBiweeklyPlanItemDtoList) {
        BiweeklyPlanItemAddDto biweeklyPlanItemAddDto = new BiweeklyPlanItemAddDto();
        BeanUtil.copyProperties(biweeklyPlanItem, biweeklyPlanItemAddDto);
        biweeklyPlanItemAddDto.setPlantTime(planDate.getPlantTime());
        biweeklyPlanItemAddDto.setProductBiweeklyPlanDateId(planDate.getId());
        biweeklyPlanItemAddDto.setCreator(null);
        biweeklyPlanItemAddDto.setCreateName(null);
        biweeklyPlanItemAddDto.setUpdateName(null);
        biweeklyPlanItemAddDto.setUpdateTime(null);
        biweeklyPlanItemAddDto.setNumber(number);
        addBiweeklyPlanItemDtoList.add(biweeklyPlanItemAddDto);
    }

}
