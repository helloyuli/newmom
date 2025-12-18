
package com.cnatii.mom.pdm.remote;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyNatureQueryDto;
import com.cnatii.mom.common.pdm.dto.query.AgencySalaryQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyNatureViewDto;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.cnatii.mom.pdm.entity.AgencyNature;
import com.cnatii.mom.pdm.entity.AgencySalary;
import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.cnatii.mom.pdm.service.AgencyNatureService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * <p>
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@RestController
@RequestMapping("/remote/pdm_agency_month_wages")
@RequiredArgsConstructor
public class AgencyMonthWagesRemote {

    @Resource
    private AgencyMonthWagesBiz wagesBiz;

    @Resource
    private SeamingReportUserSummaryHoursWagesBiz hoursWagesBiz;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private AccountDeptClient deptClient;

    @Resource
    private DataDictionaryDetailClient detailClient;

    @Resource
    private AgencyNatureBiz agencyNatureBiz;

    @Resource
    private AgencySalaryBiz agencySalaryBiz;


    /**
     * 统计和研发机构月工资表
     *
     * @param addDto 添加参数
     */
    @PostMapping("/statisticsWages")
    public void statisticsWages(@RequestBody AgencyMonthWagesAddDto addDto) {
        // 当前月份
        String month = addDto.getMonth();
        if (StrUtil.isBlank(month)) {
            // 取当前月份
            month = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        }

        List<AgencyMonthWages> monthWagesList = wagesBiz.queryList(AgencyMonthWagesQueryDto.builder().month(month).build());
        if (CollUtil.isNotEmpty(monthWagesList)) {
            throw new ServiceException("当前月份数据已存在");
        }

        List<String> timeList = getTimeList(month);

        // 查询报工工时表
        List<SeamingReportUserSummaryHoursWages> summaryHoursWagesList = hoursWagesBiz.queryList(SeamingReportUserSummaryHoursWagesQueryDto
                .builder().timeList(timeList).build());
        if (CollUtil.isEmpty(summaryHoursWagesList)) {
            throw new ServiceException("没有查询到对应的工时统计记录");
        }

        // 根据员工进行分组
        Map<String, List<SeamingReportUserSummaryHoursWages>> summaryHoursWagesGroup = summaryHoursWagesList.stream()
                .collect(Collectors.groupingBy(SeamingReportUserSummaryHoursWages::getAssistUserId));

        List<AgencyNature> agencyNatureList = agencyNatureBiz.queryList(AgencyNatureQueryDto.builder().build());
        if (CollUtil.isEmpty(agencyNatureList)) {
            throw new ServiceException("没有查询到对应的研发岗位信息");
        }
        List<String> assistUserIdList = agencyNatureList.stream().map(AgencyNature::getUserId).distinct().toList();
        List<AccountUserViewDto> assistUserList = userClient.queryList(AccountUserQueryDto.builder()
                .idList(assistUserIdList).build());
        if (CollUtil.isEmpty(assistUserList)) {
            throw new ServiceException("没有查询到对应的员工信息");
        }
        // 匹配部门
        List<AccountDeptViewDto> deptViewDtoList = deptClient.getAll(AccountDeptQueryDto.builder().build());
        if (CollUtil.isEmpty(deptViewDtoList)) {
            throw new ServiceException("没有查询到对应的部门信息");
        }
        Map<String, String> deptViewDtoMap = deptViewDtoList.stream()
                .collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));

        Map<String, AccountUserViewDto> assistUserMap = assistUserList.stream()
                .collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));

        // 查询数据字典机构数据
        List<DataDictionaryDetailViewDto> detailViewDtoList = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode()).build());
        if (CollUtil.isEmpty(detailViewDtoList)) {
            throw new ServiceException("没有查询到对应的数据字典机构数据");
        }

        // 查询机构信息
        List<DataDictionaryDetailViewDto> detailViewDtosList = detailClient.queryList(DataDictionaryDetailQueryDto
                .builder().dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode()).build());
        Map<String, String> detailViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(detailViewDtosList)) {
            detailViewDtoMap = detailViewDtosList.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode, DataDictionaryDetailViewDto::getDictName));
        }

        // 查询机构薪资
        List<AgencySalary> agencySalaryList = agencySalaryBiz.queryList(AgencySalaryQueryDto.builder().build());
        Map<String, AgencySalary> agencySalaryMap = new HashMap<>();
        if (CollUtil.isNotEmpty(agencySalaryList)) {
            agencySalaryMap = agencySalaryList.stream().collect(Collectors.toMap(AgencySalary::getAgencyCode, Function.identity()));
        }

        // 分组进行
        Map<String, List<AgencyNature>> agencyNatureGroup = agencyNatureList.stream().collect(Collectors.groupingBy(AgencyNature::getUserId));
        Map<String, String> finalDetailViewDtoMap = detailViewDtoMap;
        Map<String, AgencySalary> finalAgencySalaryMap = agencySalaryMap;
        List<AgencyMonthWagesAddDto> addDtoList = new ArrayList<>();
        String finalMonth = month;
        String tenantId = TenantEnum.TONGAN.getCode();
        agencyNatureGroup.forEach((userId, list) -> {
            // 初始化工资
            AgencyMonthWagesAddDto wagesAddDto = createWagesAddDto(userId, assistUserMap, deptViewDtoMap);
            wagesAddDto.setTenantId(tenantId);

            // 计算加班小时数
            List<SeamingReportUserSummaryHoursWages> summaryHoursWages = summaryHoursWagesGroup.get(userId);
            BigDecimal totalHours = calculateTotalHours(summaryHoursWages);
            wagesAddDto.setOvertimeHours(totalHours);

            // 计算机构信息和薪资
            initAgencyNature(list, finalDetailViewDtoMap, finalAgencySalaryMap, wagesAddDto);

            // 设置加班单价和加班工资
            wagesAddDto.setOvertimeUnitPrice(25);
            BigDecimal overtimePay = wagesAddDto.getOvertimeHours().multiply(new BigDecimal(25));
            wagesAddDto.setOvertimePay(overtimePay);

            // 计算最终工资
            BigDecimal finalSalary = wagesAddDto.getFixedPay()
                    .add(wagesAddDto.getPieceRateSalary())
                    .add(overtimePay);
            wagesAddDto.setFinalSalary(finalSalary);
            wagesAddDto.setMonth(finalMonth);

            // 添加到结果列表
            addDtoList.add(wagesAddDto);
        });
        if (CollUtil.isNotEmpty(addDtoList)) {
            VOUtil.fillCreateListSpecial(addDtoList);
            wagesBiz.batchAdd(addDtoList);
        }
    }

    /**
     *  初始化机构信息
     *
     * @param list 机构信息
     * @param finalDetailViewDtoMap 机构字典
     * @param finalAgencySalaryMap 机构薪资
     * @param wagesAddDto 工资参数
     */
    private static void initAgencyNature(List<AgencyNature> list, Map<String, String> finalDetailViewDtoMap, Map<String, AgencySalary> finalAgencySalaryMap, AgencyMonthWagesAddDto wagesAddDto) {
        Set<String> agencyCodeSet = new HashSet<>();
        Set<String> agencyNameSet = new HashSet<>();

        BigDecimal fixedSalary = BigDecimal.ZERO;
        BigDecimal pieceSalary = BigDecimal.ZERO;

        for (AgencyNature agencyNature : list) {
            String agencyCode = agencyNature.getAgencyCode();

            // 获取机构名称
            String agencyName = finalDetailViewDtoMap.getOrDefault(agencyCode, "");
            agencyCodeSet.add(agencyCode);
            agencyNameSet.add(agencyName);

            // 获取薪资信息
            AgencySalary agencySalary = finalAgencySalaryMap.get(agencyCode);
            if (agencySalary != null && agencySalary.getFixedSalary() != null) {
                BigDecimal salaryAmount = agencySalary.getFixedSalary();
                if (agencySalary.getSalaryType() == 1) {
                    fixedSalary = fixedSalary.add(salaryAmount);
                } else {
                    pieceSalary = pieceSalary.add(salaryAmount);
                }
            }
        }

        wagesAddDto.setAgencyCode(String.join(",", agencyCodeSet));
        wagesAddDto.setAgencyName(String.join(",", agencyNameSet));
        wagesAddDto.setFixedPay(fixedSalary);
        wagesAddDto.setPieceRateSalary(pieceSalary);
    }

    /**
     *  获取时间列表
     *
     * @param month 月份
     * @return {@link List }<{@link String }>
     */
    private static List<String> getTimeList(String month) {
        // 根据当前月份计算出当前月的第一天和最后一天 例：2025-09-01 00:00:00-2025-09-30 23:59:59
        // 根据当前月份计算出第一天和最后一天
        String firstDayOfMonth = month + "-01 00:00:00";
        String lastDayOfMonth = DateUtil.endOfMonth(DateUtil.parse(firstDayOfMonth, "yyyy-MM-dd HH:mm:ss"))
                .toString("yyyy-MM-dd 23:59:59");
        return List.of(firstDayOfMonth, lastDayOfMonth);
    }


    /**
     *  计算机构薪资
     *
     * @param agencyNatureList 机构信息
     * @param detailViewDtoMap 机构字典
     * @param agencySalaryMap 机构薪资
     * @return {@link Map }<{@link String }, {@link Object }>
     */
    private Map<String, Object> calculateAgencySalary(List<AgencyNature> agencyNatureList,
                                                      Map<String, String> detailViewDtoMap,
                                                      Map<String, AgencySalary> agencySalaryMap) {
        Map<String, String> agencyCodeToNameMap = new HashMap<>();
        BigDecimal fixedSalary = BigDecimal.ZERO;
        BigDecimal pieceSalary = BigDecimal.ZERO;

        for (AgencyNature agencyNature : agencyNatureList) {
            String agencyCode = agencyNature.getAgencyCode();
            String agencyName = detailViewDtoMap.getOrDefault(agencyCode, "");
            agencyCodeToNameMap.put(agencyCode, agencyName);

            AgencySalary agencySalary = agencySalaryMap.get(agencyCode);
            if (agencySalary != null && agencySalary.getFixedSalary() != null) {
                if (agencySalary.getSalaryType() == 1) {
                    fixedSalary = fixedSalary.add(agencySalary.getFixedSalary());
                } else {
                    pieceSalary = pieceSalary.add(agencySalary.getFixedSalary());
                }
            }
        }

        Map<String, Object> result = new HashMap<>();
        result.put("fixedSalary", fixedSalary);
        result.put("pieceSalary", pieceSalary);
        result.put("agencyCodeToNameMap", agencyCodeToNameMap);
        return result;
    }


    /**
     *  计算总工时
     *
     * @param userId 用户id
     * @param assistUserMap 辅助用户字典
     * @param deptViewDtoMap 部门字典
     * @return {@link AgencyMonthWagesAddDto }
     */
    private AgencyMonthWagesAddDto createWagesAddDto(String userId,
                                                     Map<String, AccountUserViewDto> assistUserMap,
                                                     Map<String, String> deptViewDtoMap) {
        AgencyMonthWagesAddDto wagesAddDto = new AgencyMonthWagesAddDto();
        wagesAddDto.setUserId(userId);
        AccountUserViewDto viewDto = assistUserMap.get(userId);
        if (viewDto != null) {
            wagesAddDto.setUserName(viewDto.getName());
            wagesAddDto.setWorkNo(viewDto.getWorkNo());
            wagesAddDto.setDeptId(viewDto.getDeptId());
            wagesAddDto.setDeptName(deptViewDtoMap.getOrDefault(viewDto.getDeptId(), ""));
        }
        return wagesAddDto;
    }


    /**
     *  计算总工时
     *
     * @param summaryHoursWages 工时信息
     * @return {@link BigDecimal }
     */
    private BigDecimal calculateTotalHours(List<SeamingReportUserSummaryHoursWages> summaryHoursWages) {
        if (CollUtil.isEmpty(summaryHoursWages)) {
            return BigDecimal.ZERO;
        }
        return summaryHoursWages.stream()
                .map(SeamingReportUserSummaryHoursWages::getHours)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

}
