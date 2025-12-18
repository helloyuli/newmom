package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.GetUserDeptInfoDto;
import com.cnatii.mom.common.account.dto.view.AccountUserDeptInfoDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.core.utils.ListBeanUtil;
import com.cnatii.mom.common.core.utils.ListUtils;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.data.dto.view.BasicInfoConfigDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.BasicInfoConfigCodeEnum;
import com.cnatii.mom.common.enums.hanger.YieldApproveReportType;
import com.cnatii.mom.common.report.client.ReportYieldApproveClient;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageEmpDailyOutputDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRouteInfoDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;
import com.cnatii.mom.third.biz.*;
import com.cnatii.mom.third.config.DSKeyConfig;
import com.cnatii.mom.third.entity.*;
import com.cnatii.mom.third.global.DynamicDataSourceService;
import com.cnatii.mom.third.service.WageService;
import com.xxl.job.core.context.XxlJobHelper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Service
@RequiredArgsConstructor
public class WageServiceImpl implements WageService {
    @Resource
    private WageBpPersonSalaryBiz wageBpPersonSalaryBiz;
    @Resource
    private WageRouteInfoBiz wageRouteInfoBiz;
    @Resource
    private WageRoutePriceBiz wageRoutePriceBiz;
    @Resource
    private WageEmpDailyOutputBiz wageEmpDailyOutputBiz;
    @Resource
    private DataBasicInfoConfigClient dataBasicInfoConfigClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private DynamicDataSourceService dynamicDataSourceService;
    @Resource
    private DeptMapBiz deptMapBiz;
    @Resource
    private ReportYieldApproveClient reportYieldApproveClient;

    @Override
    public void pushWageDailyOutput(List<YieldApproveViewDto> dataList) {
        if (CollUtil.isEmpty(dataList)) {
            return;
        }
        String tenantId = dataList.get(0).getTenantId();
        dataList.stream().collect(Collectors.groupingBy(YieldApproveViewDto::getReportType))
                .forEach((reportType, list) -> {
                    if (YieldApproveReportType.IN_LINE.getCode().equals(reportType) ||
                            YieldApproveReportType.OFF_LINE.getCode().equals(reportType)) {

                        List<String> idList = handleHanger(tenantId, dataList);
                        XxlJobHelper.log("成功处理车缝条数：" + idList.size());
                    } else if (YieldApproveReportType.CROP.getCode().equals(reportType)) {
                        List<ThirdWageEmpDailyOutputDto> wageList = list.stream()
                                .map(data -> ThirdWageEmpDailyOutputDto.builder()
                                        .dataKey(data.getId())
                                        .articleNo(data.getArticleNo())
                                        //账单日期
                                        .outputDate(data.getBillDate().atStartOfDay().toInstant(ZoneOffset.of("+8")).toEpochMilli())
                                        .groupNo(data.getDeptCode())
                                        .groupNm(data.getDeptName())
                                        .jobNo(data.getUserWorkCode())
                                        .empNm(data.getUserName())
                                        .routeType("1")
                                        .routeTypeNm("车缝")
                                        .routeNo(data.getProcessLibCode().trim())
                                        .routeExplain(data.getProcessLibName())
                                        .qty(data.getPresentNum())
                                        .disabled("0")
                                        .build()).toList();
                        pushWageDailyOutput(tenantId, wageList);
                        //更新状态
                        reportYieldApproveClient.batchUpdateApproveStatusEnd(list.stream().map(YieldApproveViewDto::getId).toList());
                        XxlJobHelper.log("成功处理配套条数：" + list.size());
                    }
                });
    }

    private List<String> handleHanger(String tenantId, List<YieldApproveViewDto> dataList) {
        List<ThirdDeptMap> thirdDeptMapViewDtos = deptMapBiz.list(new LambdaQueryWrapper<ThirdDeptMap>()
                .eq(ThirdDeptMap::getTenantId, tenantId));
        List<ThirdWageEmpDailyOutputDto> list = new ArrayList<>();
        //按照产线ID分组
        Map<String, List<YieldApproveViewDto>> lineIdMap = dataList.stream().collect(Collectors.groupingBy(YieldApproveViewDto::getLineId));
        for (String lineId : lineIdMap.keySet()) {
            ThirdDeptMap thirdDeptMapViewDto = thirdDeptMapViewDtos.stream()
                    .filter(s -> s.getLineId().equals(lineId)).findFirst().orElse(null);
            if (thirdDeptMapViewDto == null) {
                //如果没有映射表，则取第一个数据的部门信息
                YieldApproveViewDto dto = lineIdMap.get(lineId).get(0);
                thirdDeptMapViewDto = ThirdDeptMap.builder()
                        .wageCode(dto.getDeptCode())
                        .wageName(dto.getDeptName())
                        .build();
            }
            List<YieldApproveViewDto> yieldApproveViewDtoList = lineIdMap.get(lineId);
            checkDeptMap(yieldApproveViewDtoList, thirdDeptMapViewDto);
            for (YieldApproveViewDto data : yieldApproveViewDtoList) {
                list.add(ThirdWageEmpDailyOutputDto.builder()
                        .dataKey(data.getId())
                        .articleNo(data.getArticleNo())
                        //账单日期
                        .outputDate(data.getBillDate().atStartOfDay().toInstant(ZoneOffset.of("+8")).toEpochMilli())
                        .groupNo(thirdDeptMapViewDto.getWageCode())
                        .groupNm(thirdDeptMapViewDto.getWageName())
                        .jobNo(data.getUserWorkCode())
                        .empNm(data.getUserName())
                        //吊挂都是车缝
                        .routeType("1")
                        .routeTypeNm("车缝")
                        .routeNo(data.getProcessLibCode().trim())
                        .routeExplain(data.getProcessLibName())
                        .qty(data.getPresentNum())
                        .disabled("0")
                        .build());
            }
        }
        List<String> idList = list.stream().map(ThirdWageEmpDailyOutputDto::getDataKey).toList();
        pushWageDailyOutput(tenantId, list);
        //更新状态
        reportYieldApproveClient.batchUpdateApproveStatusEnd(idList);
        return idList;
    }

    private static void checkDeptMap(List<YieldApproveViewDto> yieldApproveViewDtoList, ThirdDeptMap thirdDeptMapViewDto) {
        List<YieldApproveViewDto> list = yieldApproveViewDtoList.stream().filter(s -> StringUtils.isNotBlank(s.getDeptCode())).toList();
        if (list.size() != yieldApproveViewDtoList.size()) {
            XxlJobHelper.log("存在报工数据部门编码为空，请检查报工数据");
        }
        list.stream().collect(Collectors.groupingBy(YieldApproveViewDto::getDeptCode)).forEach(
                (deptCode, list1) -> {
                    if (!thirdDeptMapViewDto.getWageCode().equals(deptCode)) {
                        XxlJobHelper.log(" 工资系统小组映射表部门编码不一致：" +
                                "映射表部门编码：" + thirdDeptMapViewDto.getWageCode() + ",报工部门编码：" + deptCode +
                                "数据ID：" + list1.stream().map(YieldApproveViewDto::getId).collect(Collectors.joining(",")));
                    }
                }
        );
    }

    @Override
    public void pushWageBpPersonSalary(String tenantId, List<ThirdWageBpPersonSalaryDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        String dsKey = getWageDSKey(tenantId);
        List<WageBpPersonSalary> entityList = ListBeanUtil.copyListProperties(list, WageBpPersonSalary::new);
        dynamicDataSourceService.execute(dsKey, () -> {
            // 调用具体的业务逻辑
            //切割每次最多500条
            List<List<WageBpPersonSalary>> data = ListUtils.splitList(entityList, 500);
            for (List<WageBpPersonSalary> datum : data) {
                pushWageBpPersonSalary(datum);
            }
            return true;
        });
    }

    @Override
    public void deleteWageBpPersonSalary(String tenantId, List<String> idList) {
        if (CollUtil.isEmpty(idList)) {
            return;
        }
        String dsKey = getWageDSKey(tenantId);
        dynamicDataSourceService.execute(dsKey, () -> {
            WageBpPersonSalary data = new WageBpPersonSalary();
            data.setDisabled("1");
            data.setUpdateDatetime(System.currentTimeMillis());
            wageBpPersonSalaryBiz.update(data, new LambdaQueryWrapper<WageBpPersonSalary>()
                    .in(WageBpPersonSalary::getDataKey, idList));
            return true;
        });
    }

    /**
     * 推送员工每日产量信息。
     *
     * @param entityList 员工每日产量实体列表
     */
    private void pushWageBpPersonSalary(List<WageBpPersonSalary> entityList) {
        // 如果列表为空，直接返回
        if (entityList == null || entityList.isEmpty()) {
            return;
        }
        long date = System.currentTimeMillis();
        // 提取所有实体的数据键值，用于后续查询数据库中的旧数据
        final List<String> keys = entityList.stream().map(WageBpPersonSalary::getDataKey).collect(Collectors.toList());
        // 根据数据键值查询数据库中的旧数据
        List<WageBpPersonSalary> oldList = wageBpPersonSalaryBiz.list(new LambdaQueryWrapper<WageBpPersonSalary>()
                .in(WageBpPersonSalary::getDataKey, keys));

        // 分别准备新增和更新的数据列表
        List<WageBpPersonSalary> addList = new ArrayList<>();
        List<WageBpPersonSalary> updateList = new ArrayList<>();
        // 遍历新数据列表，根据数据键值匹配旧数据，分别处理新增和更新的情况
        for (WageBpPersonSalary entity : entityList) {
            WageBpPersonSalary old = oldList.stream().filter(s -> s.getDataKey().equals(entity.getDataKey()))
                    .findFirst()
                    .orElse(null);
            // 如果是新增数据
            if (old == null) {
                entity.setCreateDatetime(date);
                entity.setUpdateDatetime(date);
                addList.add(entity);
            } else {
                // 如果是更新数据，保留旧的ID和创建时间，更新修改时间
                entity.setId(old.getId());
                entity.setCreateDatetime(old.getCreateDatetime());
                entity.setUpdateDatetime(date);
                updateList.add(entity);
            }
        }
        // 分别处理新增和更新的数据
        if (!addList.isEmpty()) {
            for (WageBpPersonSalary wageEmpDailyOutput : addList) {
                wageBpPersonSalaryBiz.save(wageEmpDailyOutput);
            }
        }
        if (!updateList.isEmpty()) {
            wageBpPersonSalaryBiz.updateBatchById(updateList, 1000);
        }
    }

    private void pushWageDailyOutput(String tenantId, List<ThirdWageEmpDailyOutputDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        String dsKey = getWageDSKey(tenantId);
        dynamicDataSourceService.execute(dsKey, () -> {
            // 调用具体的业务逻辑
            return pushWageDailyOutputPush(tenantId, list);
        });
    }

    private static String getWageDSKey(String tenantId) {
        String dsKey;
        if (TenantEnum.CHANGTING.getCode().equals(tenantId)) {
            dsKey = DSKeyConfig.WAGE_CHANG_TING;
        } else if (TenantEnum.TONGAN.getCode().equals(tenantId)) {
            dsKey = DSKeyConfig.WAGE_TONG_AN;
        } else {
            throw new ServiceException("不支持的租户ID: " + tenantId);
        }
        return dsKey;
    }

    @Override
    public void pushWageRouteInfo(String tenantId, List<ThirdWageRouteInfoDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        String dsKey;
        if (TenantEnum.CHANGTING.getCode().equals(tenantId)) {
            dsKey = DSKeyConfig.WAGE_CHANG_TING2_SUN_RISE;
        } else if (TenantEnum.TONGAN.getCode().equals(tenantId)) {
            dsKey = DSKeyConfig.WAGE_TONG_AN2_SUN_RISE;
        } else {
            throw new ServiceException("不支持的租户ID: " + tenantId);
        }
        dynamicDataSourceService.execute(dsKey, () -> {
            // 调用具体的业务逻辑
            pushWageRouteInfo(list);
            return null;
        });
    }

    @Override
    public void pushWageRoutePrice(String tenantId, List<ThirdWageRoutePriceDto> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        String dsKey = getWageDSKey(tenantId);
        dynamicDataSourceService.execute(dsKey, () -> {
            // 调用具体的业务逻辑
            return pushWageRoutePrice(list);
        });
    }


    private void pushWageRouteInfo(List<ThirdWageRouteInfoDto> list) {
        List<WageRouteInfo> addList = new ArrayList<>();
        List<WageRouteInfo> updateList = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        List<WageRouteInfo> entityList = ListBeanUtil.copyListProperties(list, WageRouteInfo::new);
        for (WageRouteInfo entity : entityList) {
            WageRouteInfo old = wageRouteInfoBiz.getOne(new LambdaQueryWrapper<WageRouteInfo>().eq(WageRouteInfo::getSeqCode, entity.getSeqCode()));
            if (old == null) {
                entity.setInsertTime(now);
                entity.setEditTime(now);
                entity.setSyncTime(now);
                addList.add(entity);
            } else {
                entity.setGuid(old.getGuid());
                entity.setInsertTime(old.getInsertTime());
                entity.setEditTime(now);
                updateList.add(entity);
            }
        }
        if (!addList.isEmpty()) {
            wageRouteInfoBiz.saveBatch(addList, 1000);
        }
        if (!updateList.isEmpty()) {
            wageRouteInfoBiz.updateBatchById(updateList, 1000);
        }
    }


    private boolean pushWageRoutePrice(List<ThirdWageRoutePriceDto> list) {
        long date = System.currentTimeMillis();
        //删除旧数据
        List<String> articleNoList = list.stream().map(ThirdWageRoutePriceDto::getArticleNo).distinct().toList();
        for (String articleNo : articleNoList) {
            wageRoutePriceBiz.updateOldDataByArticleNo(articleNo, date);
        }

        //新增数据
        List<WageRoutePrice> entityList = ListBeanUtil.copyListProperties(list, WageRoutePrice::new);
        List<WageRoutePrice> addList = new ArrayList<>();
        for (WageRoutePrice entity : entityList) {
            entity.setCreateDatetime(date);
            entity.setUpdateDatetime(date);
            if (entity.getPrice() == null) {
                entity.setPrice(new BigDecimal(0));
            }
            addList.add(entity);
        }
        if (!addList.isEmpty()) {
            for (WageRoutePrice wageRoutePrice : addList) {
                wageRoutePriceBiz.save(wageRoutePrice);
            }
        }
        return true;
    }

    private boolean pushWageDailyOutputPush(String tenantId, List<ThirdWageEmpDailyOutputDto> list) {
        if (CollUtil.isEmpty(list)) {
            return false;
        }
        List<WageEmpDailyOutput> entityList = ListBeanUtil.copyListProperties(list, WageEmpDailyOutput::new);

        // 处理充公员工
        handleConfiscateUser(tenantId, entityList);
        // 处理充公部门
        handleConfiscateDept(tenantId, entityList);

        // 查询忽略的工序代码列表
        // 处理忽略的工序
        // code: 工序，name: 货号，exdStr1:部门名称
        List<BasicInfoConfigDto> ignoreProcessCodeList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, BasicInfoConfigCodeEnum.HANGERIGNOREPROCESSCODE.getCode());
        // 如果有忽略的工序代码，进行处理
        int ignoreNum = 0;
        if (CollUtil.isNotEmpty(ignoreProcessCodeList)) {
            // 遍历忽略的工序代码列表
            for (BasicInfoConfigDto configDto : ignoreProcessCodeList) {
                // 根据工序代码过滤实体列表
                List<WageEmpDailyOutput> ignoreData = entityList.stream()
                        .filter(s -> s.getRouteNo().equals(configDto.getCode())).toList();
                // 如果设置了忽略的货号，进一步过滤实体列表
                if (CommonStringUtils.isNotBlank(configDto.getName())) {
                    List<String> articleNoList = Arrays.stream(configDto.getName().split(";")).toList();
                    ignoreData = ignoreData.stream().filter(s -> articleNoList.contains(s.getArticleNo())).toList();
                }
                // 如果设置了忽略的小组，进一步过滤实体列表
                if (CommonStringUtils.isNotBlank(configDto.getExdStr1())) {
                    List<String> lineList = Arrays.stream(configDto.getExdStr1().split(";")).toList();
                    ignoreData = ignoreData.stream().filter(s -> lineList.contains(s.getGroupNm())).toList();
                }
                // 记录日志，显示忽略的工序和数量
                XxlJobHelper.log("忽略工序：" + configDto.getCode() + "，部门：" + configDto.getExdStr1() + "，货号：" + configDto.getName() + "，条数：" + ignoreData.size());
                // 从实体列表中移除忽略的数据
                List<String> ignoreList = ignoreData.stream().map(WageEmpDailyOutput::getDataKey).toList();
                entityList = entityList.stream().filter(s -> !ignoreList.contains(s.getDataKey())).collect(Collectors.toList());
                ignoreNum += ignoreData.size();
            }
        }

        //切割每次最多500条
        List<List<WageEmpDailyOutput>> data = ListUtils.splitList(entityList, 500);
        for (List<WageEmpDailyOutput> datum : data) {
            pushEmpDailyOutput(datum);
        }
        XxlJobHelper.log("上传条数：" + entityList.size() + ";其中忽略条数：" + ignoreNum);
        return true;
    }

    /**
     * 处理充公部门
     * 根据用户的实际部门代码，将匹配充公部门配置的员工数据替换为充公账号
     *
     * @param tenantId   租户ID
     * @param entityList 员工每日产量列表
     */
    private void handleConfiscateDept(String tenantId, List<WageEmpDailyOutput> entityList) {
        // 处理月薪的账号，转到充公账号
        // code: 部门代码，exdStr1: 充公账号工号，exdStr2: 充公账号姓名
        List<BasicInfoConfigDto> confiscateList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, BasicInfoConfigCodeEnum.CONFISCATEDEPTCODE.getCode());
        // 如果有充公的部门，进行处理
        if (CollUtil.isEmpty(confiscateList)) {
            return;
        }
        // 按照工号分组实体列表
        Map<String, List<WageEmpDailyOutput>> workNoGroupMap = entityList.stream()
                .filter(entity -> StringUtils.isNotBlank(entity.getJobNo()))
                .collect(Collectors.groupingBy(WageEmpDailyOutput::getJobNo));
        if (CollUtil.isEmpty(workNoGroupMap)) {
            return;
        }
        // 提取所有不重复的工号
        List<String> workNoList = new ArrayList<>(workNoGroupMap.keySet());
        // 通过工号获取用户部门信息
        List<AccountUserDeptInfoDto> userDeptInfoList = accountUserClient.getUserDeptInfo(
                GetUserDeptInfoDto.builder()
                        .tenantId(tenantId)
                        .workNoList(workNoList)
                        .build());
        if (CollUtil.isEmpty(userDeptInfoList)) {
            XxlJobHelper.log("未查询到工号对应的部门信息，工号列表：" + String.join(",", workNoList));
            return;
        }
        // 构建工号到部门代码的映射
        Map<String, String> workNoToDeptCodeMap = userDeptInfoList.stream()
                .filter(dto -> StringUtils.isNotBlank(dto.getWorkNo()) && StringUtils.isNotBlank(dto.getDeptCode()))
                .collect(Collectors.toMap(
                        AccountUserDeptInfoDto::getWorkNo,
                        AccountUserDeptInfoDto::getDeptCode,
                        (existing, replacement) -> existing
                ));
        // 构建充公部门代码集合，用于快速匹配
        List<String> confiscateDeptCodeList = confiscateList.stream()
                .map(BasicInfoConfigDto::getCode)
                .filter(StringUtils::isNotBlank)
                .toList();
        // 遍历按工号分组的数据，匹配充公配置
        int confiscateCount = 0;
        for (Map.Entry<String, List<WageEmpDailyOutput>> entry : workNoGroupMap.entrySet()) {
            String workNo = entry.getKey();
            List<WageEmpDailyOutput> wageEmpDailyOutputList = entry.getValue();
            // 获取该工号对应的部门代码
            String deptCode = workNoToDeptCodeMap.get(workNo);
            if (StringUtils.isBlank(deptCode)) {
                continue;
            }
            // 检查部门代码是否在充公配置中
            if (!confiscateDeptCodeList.contains(deptCode)) {
                continue;
            }
            // 找到匹配的充公配置
            BasicInfoConfigDto configDto = confiscateList.stream()
                    .filter(config -> deptCode.equals(config.getCode()))
                    .findFirst()
                    .orElse(null);
            if (configDto == null) {
                continue;
            }
            // 对该工号的所有记录进行充公处理
            for (WageEmpDailyOutput wageEmpDailyOutput : wageEmpDailyOutputList) {
                // 进行充公处理：替换工号和姓名
                wageEmpDailyOutput.setJobNo(configDto.getExdStr1());
                wageEmpDailyOutput.setEmpNm(configDto.getExdStr2());
                confiscateCount++;
            }
        }
        if (confiscateCount > 0) {
            XxlJobHelper.log("充公部门处理完成，处理条数：" + confiscateCount);
        }
    }

    private void handleConfiscateUser(String tenantId, List<WageEmpDailyOutput> entityList) {
        // 处理月薪的账号，转到充公账号
        // code: 组长工号，name: 备注
        List<BasicInfoConfigDto> ignoreUserWorkCodeList = dataBasicInfoConfigClient.queryListByParentCode(tenantId, BasicInfoConfigCodeEnum.HANGERIGNOREUSERWORKCODE.getCode());
        // 如果有充公的员工工号，进行处理
        if (CollUtil.isNotEmpty(ignoreUserWorkCodeList)) {
            // 遍历实体列表，对匹配的员工工号进行替换
            for (WageEmpDailyOutput wageEmpDailyOutput : entityList) {
                ignoreUserWorkCodeList.stream().filter(s -> s.getCode().equals(wageEmpDailyOutput.getJobNo()))
                        .findFirst()
                        .ifPresent(configDto -> {
                            wageEmpDailyOutput.setJobNo(configDto.getExdStr1());
                            wageEmpDailyOutput.setEmpNm(configDto.getExdStr2());
                        });
            }
        }
    }

    /**
     * 推送员工每日产量信息。
     *
     * @param entityList 员工每日产量实体列表
     */
    private void pushEmpDailyOutput(List<WageEmpDailyOutput> entityList) {
        // 如果列表为空，直接返回
        if (entityList == null || entityList.isEmpty()) {
            return;
        }
        long date = System.currentTimeMillis();
        // 提取所有实体的数据键值，用于后续查询数据库中的旧数据
        final List<String> keys = entityList.stream().map(WageEmpDailyOutput::getDataKey).collect(Collectors.toList());
        // 根据数据键值查询数据库中的旧数据
        List<WageEmpDailyOutput> oldList = wageEmpDailyOutputBiz.list(new LambdaQueryWrapper<WageEmpDailyOutput>()
                .in(WageEmpDailyOutput::getDataKey, keys));

        // 分别准备新增和更新的数据列表
        List<WageEmpDailyOutput> addList = new ArrayList<>();
        List<WageEmpDailyOutput> updateList = new ArrayList<>();
        // 遍历新数据列表，根据数据键值匹配旧数据，分别处理新增和更新的情况
        for (WageEmpDailyOutput entity : entityList) {
            WageEmpDailyOutput old = oldList.stream().filter(s -> s.getDataKey().equals(entity.getDataKey()))
                    .findFirst()
                    .orElse(null);
            // 如果是新增数据
            if (old == null) {
                entity.setCreateDatetime(date);
                entity.setUpdateDatetime(date);
                addList.add(entity);
            } else {
                // 如果是更新数据，保留旧的ID和创建时间，更新修改时间
                entity.setId(old.getId());
                entity.setCreateDatetime(old.getCreateDatetime());
                entity.setUpdateDatetime(date);
                updateList.add(entity);
            }
        }
        // 分别处理新增和更新的数据
        if (!addList.isEmpty()) {
            for (WageEmpDailyOutput wageEmpDailyOutput : addList) {
                wageEmpDailyOutputBiz.save(wageEmpDailyOutput);
            }
        }
        if (!updateList.isEmpty()) {
            wageEmpDailyOutputBiz.updateBatchById(updateList, 1000);
        }
    }
}
