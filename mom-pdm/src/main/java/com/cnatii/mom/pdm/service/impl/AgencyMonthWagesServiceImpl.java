package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.pdm.MonthWagesSyncStatus;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.AgencyMonthWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.AgencyMonthWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.AgencyMonthWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.AgencyMonthWagesViewDto;
import com.cnatii.mom.common.third.client.ThirdWageClient;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.pdm.biz.AgencyMonthWagesBiz;
import com.cnatii.mom.pdm.entity.AgencyMonthWages;
import com.cnatii.mom.pdm.mapper.AgencyMonthWagesMapper;
import com.cnatii.mom.pdm.service.AgencyMonthWagesService;
import com.cnatii.mom.pdm.vo.input.AgencyMonthWagesSyncVo;
import com.cnatii.mom.pdm.vo.poi.EasyAgencyMonthWagesVo;
import com.cnatii.mom.pdm.vo.poi.ExportAgencyMonthWagesVo;
import com.cnatii.mom.pdm.vo.query.AgencyMonthWagesQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.ZoneOffset;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 研发机构月工资表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Service
public class AgencyMonthWagesServiceImpl implements AgencyMonthWagesService {
    @Resource
    private AgencyMonthWagesBiz biz;
    @Resource
    private ThirdWageClient thirdWageClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private DataDictionaryDetailClient dictionaryDetailClient;


    /**
     * @param file  文件
     * @param month 月份
     * @return {@link Boolean }
     */
    @Override
    public Boolean importExcel(MultipartFile file, String month) {
        if (StrUtil.isBlank(month)) {
            throw new ServiceException("请选择月份");
        }

        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ExportAgencyMonthWagesVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ExportAgencyMonthWagesVo.class, params);
        } catch (Exception e) {
            throw new ServiceException("导入Excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new ServiceException("没有可以导入的数据");
        }

        // 处理导入数据
        processingImportedData(month, importList);

        return Boolean.TRUE;
    }

    /**
     * 处理导入数据
     *
     * @param month      月份
     * @param importList 导入数据
     */
    private void processingImportedData(String month, List<ExportAgencyMonthWagesVo> importList) {

        List<String> workNoList = importList.stream().map(ExportAgencyMonthWagesVo::getWorkNo).toList();
        List<String> deptNameList = importList.stream().map(ExportAgencyMonthWagesVo::getDeptName).toList();
        Map<String, List<AccountUserViewDto>> accountUserViewDtoMap = getAccountUserViewDtoMap(workNoList);
        // 获取部门数据
        Map<String, List<AccountDeptViewDto>> accountDeptViewDtoMap = getAccountDeptViewDtoMap(deptNameList);

        // 获取机构类型 /岗位类型
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.AGENCY_TYPE.getCode()).build());
        Map<String, List<DataDictionaryDetailViewDto>> dataDictionaryDetailViewDtoMap = CollUtil.isEmpty(dataDictionaryDetailViewDtos) ? new HashMap<>() :
                dataDictionaryDetailViewDtos.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictName));

        // 查询当前的月份信息
        List<AgencyMonthWages> monthWagesList = biz.queryList(AgencyMonthWagesQueryDto.builder().month(month).build());
        // 根据当前数据对应的员工工号
        Map<String, AgencyMonthWages> agencyMonthWagesMap = CollUtil.isEmpty(monthWagesList) ? new HashMap<>() : monthWagesList.stream().collect(Collectors
                .toMap(AgencyMonthWages::getWorkNo, Function.identity(), (v1, v2) -> v1));

        Set<String> workNoSet = new HashSet<>();
        List<String> errorWorkNoList = new ArrayList<>();
        List<AgencyMonthWages> updateList = new ArrayList<>();
        List<AgencyMonthWages> addList = new ArrayList<>();
        int errorCount = 1;
        for (ExportAgencyMonthWagesVo wagesVo : importList) {
            errorCount++;
            String errMessage = checkError(month, wagesVo, errorCount);
            if (StringUtils.isNotBlank(errMessage)) {
                errorWorkNoList.add(errMessage);
                continue;
            }
            if (!accountUserViewDtoMap.containsKey(wagesVo.getUserName() + "-" + wagesVo.getWorkNo())) {
                errorWorkNoList.add("第" + errorCount + "行工号姓名系统中不存在！");
                continue;
            }
            if (!accountDeptViewDtoMap.containsKey(wagesVo.getDeptName())) {
                errorWorkNoList.add("第" + errorCount + "行所属班组系统中不存在！" + wagesVo.getDeptName());
                continue;
            }
            if (!dataDictionaryDetailViewDtoMap.containsKey(wagesVo.getAgencyName())) {
                errorWorkNoList.add("第" + errorCount + "行职位数据字典不存在！" + wagesVo.getAgencyName());
                continue;
            }
            if (!workNoSet.add(wagesVo.getWorkNo())) {
                errorWorkNoList.add("第" + errorCount + "行" + "工号重复！");
            }

            String workNo = wagesVo.getWorkNo();
            String userName = wagesVo.getUserName();
            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailViewDtoMap.get(wagesVo.getAgencyName()).get(0);
            AccountUserViewDto accountUserViewDto = accountUserViewDtoMap.get(userName + "-" + workNo).get(0);
            AccountDeptViewDto accountDeptViewDto = accountDeptViewDtoMap.get(wagesVo.getDeptName()).get(0);
            if (agencyMonthWagesMap.containsKey(workNo)) {
                // 已经存在 走修改逻辑
                AgencyMonthWages monthWages = agencyMonthWagesMap.get(wagesVo.getWorkNo());
                // 已同步或已审核的数据 不做更新处理
                if (MonthWagesSyncStatus.YES_SYNCED.getCode().equals(monthWages.getSyncStatus()) ||
                        MonthWagesSyncStatus.REVIEWED.getCode().equals(monthWages.getSyncStatus())) {
                    continue;
                }
                BeanUtils.copyProperties(wagesVo, monthWages);
                monthWages.setDeptId(accountDeptViewDto.getId());
                monthWages.setDeptCode(accountDeptViewDto.getDeptCode());
                monthWages.setUserId(accountUserViewDto.getId());
                monthWages.setAgencyCode(dataDictionaryDetailViewDto.getDictCode());
                // 获取各个工资项
                calculateSalary(monthWages);
                updateList.add(monthWages);
            } else {
                // 不存在 走新增逻辑
                AgencyMonthWages agencyMonthWages = new AgencyMonthWages();
                BeanUtils.copyProperties(wagesVo, agencyMonthWages);
                agencyMonthWages.setMonth(month);
                agencyMonthWages.setDeptId(accountDeptViewDto.getId());
                agencyMonthWages.setDeptCode(accountDeptViewDto.getDeptCode());
                agencyMonthWages.setUserId(accountUserViewDto.getId());
                agencyMonthWages.setAgencyCode(dataDictionaryDetailViewDto.getDictCode());
                calculateSalary(agencyMonthWages);
                addList.add(agencyMonthWages);
            }
        }

        if (CollUtil.isNotEmpty(errorWorkNoList)) {
            throw new ServiceException(StrUtil.join(",", errorWorkNoList));
        }
        if (CollUtil.isNotEmpty(addList)) {
            List<AgencyMonthWagesAddDto> agencyMonthWagesAddDtos = AgencyMonthWagesMapper.INSTANCE.entityList2AddDtoList(addList);
            biz.batchAdd(agencyMonthWagesAddDtos);
        }
        if (CollUtil.isNotEmpty(updateList)) {
            biz.updateBatchById(updateList);
        }
    }

    private static String checkError(String month, ExportAgencyMonthWagesVo wagesVo, int errorCount) {
        if (StrUtil.isBlank(wagesVo.getWorkNo())) {
            return ("第" + errorCount + "行工号为空！");
        }
        if (wagesVo.getBillDate() == null) {
            return ("第" + errorCount + "行账单日期为空！");
        }
        // 判断账单日期是否属于指定的年月份
        // 判断账单日期是否属于month这个年月份
        if (!YearMonth.parse(month).equals(YearMonth.from(wagesVo.getBillDate()))) {
            return ("第" + errorCount + "行账单日期不在当前指定月份内！");
        }
        return null;
    }

    private Map<String, List<AccountUserViewDto>> getAccountUserViewDtoMap(List<String> workNoList) {
        Map<String, List<AccountUserViewDto>> accountUserViewDtoMap = new HashMap<>();
        // 获取系统员工数据
        if (CollUtil.isNotEmpty(workNoList)) {
            List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().workNoList(workNoList).build());
            accountUserViewDtoMap = CollUtil.isEmpty(accountUserViewDtos) ? new HashMap<>() :
                    accountUserViewDtos.stream().collect(Collectors.groupingBy(s -> s.getName() + "-" + s.getWorkNo()));
        }
        return accountUserViewDtoMap;
    }

    private Map<String, List<AccountDeptViewDto>> getAccountDeptViewDtoMap(List<String> deptNameList) {
        Map<String, List<AccountDeptViewDto>> accountDeptViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(deptNameList)) {
            List<AccountDeptViewDto> accountDeptViewDtoList = accountDeptClient.getAll(AccountDeptQueryDto.builder().nameList(deptNameList).build());
            accountDeptViewDtoMap = CollUtil.isEmpty(accountDeptViewDtoList) ? new HashMap<>() : accountDeptViewDtoList.stream().collect(Collectors.groupingBy(s -> s.getName()));
        }
        return accountDeptViewDtoMap;
    }

    /**
     * 导出Excel
     *
     * @param queryDto 查询条件
     * @param response 响应
     */
    @Override
    public void exportExcel(AgencyMonthWagesQueryDto queryDto, HttpServletResponse response) {
        // 校验是否传月份数据
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new ServiceException("请选择月份");
        }

        // 查询工资表
        List<AgencyMonthWages> monthWagesList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(monthWagesList)) {
            throw new ServiceException("当前月份数据不存在");
        }

        // 数据转换
        List<EasyAgencyMonthWagesVo> agencyMonthWagesVoList = new ArrayList<>(monthWagesList.size());
        monthWagesList.forEach(monthWages -> {
            EasyAgencyMonthWagesVo easyAgencyMonthWagesVo = BeanUtil.copyProperties(monthWages, EasyAgencyMonthWagesVo.class);
            easyAgencyMonthWagesVo.setSyncStatusName(MonthWagesSyncStatus.getNameByCode(monthWages.getSyncStatus()));
            agencyMonthWagesVoList.add(easyAgencyMonthWagesVo);
        });

        ExcelUtil.exportExcel(agencyMonthWagesVoList, "研发工资表" + queryDto.getMonth(), EasyAgencyMonthWagesVo.class, response);
    }

    /**
     * 查询研发机构月工资表分页
     *
     * @param queryAgencyMonthWagesDto
     * @return
     */
    @Override
    public PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto) {
        PageInfo<AgencyMonthWagesViewDto> pageInfo = biz.queryAgencyMonthWagesPage(queryAgencyMonthWagesDto);
        if (pageInfo == null) {
            return null;
        }
        pageInfo.getList().forEach(monthWages -> {

            monthWages.setSyncStatusName(MonthWagesSyncStatus.getNameByCode(monthWages.getSyncStatus()));
            if (MonthWagesSyncStatus.PENDING_REVIEW.getCode().equals(monthWages.getSyncStatus())) {
                monthWages.setBtnsStatus(0);
            } else {
                monthWages.setBtnsStatus(1);
            }
        });
        return pageInfo;
    }

    /**
     * 查询研发机构月工资表合计分页
     *
     * @param queryAgencyMonthWagesDto
     * @param mergeNode
     * @return
     */
    @Override
    public PageInfo<AgencyMonthWagesViewDto> queryAgencyMonthWagesAndTotalPage(AgencyMonthWagesQueryDto queryAgencyMonthWagesDto, ObjectNode mergeNode) {
        PageInfo<AgencyMonthWagesViewDto> pageInfo = biz.queryAgencyMonthWagesPage(queryAgencyMonthWagesDto);
        if (pageInfo == null) {
            return null;
        }
        // 分值/元
        BigDecimal scorePerYuanTotal = BigDecimal.ZERO;
        // 固定薪资
        BigDecimal fixedPayTotal = BigDecimal.ZERO;
        // 计件薪资
        BigDecimal pieceRateSalaryTotal = BigDecimal.ZERO;
        // 加班时间
        BigDecimal overtimeHoursTotal = BigDecimal.ZERO;
        // 加班单价
        Integer overtimeUnitPriceTotal = 0;
        // 加班工资
        BigDecimal overtimePayTotal = BigDecimal.ZERO;
        // 补贴
        BigDecimal subsidyTotal = BigDecimal.ZERO;
        // 扣款
        BigDecimal deductionTotal = BigDecimal.ZERO;
        // 最终工资
        BigDecimal finalSalaryTotal = BigDecimal.ZERO;
        for (AgencyMonthWagesViewDto monthWages : pageInfo.getList()) {
            // 累加各项数据
            scorePerYuanTotal = scorePerYuanTotal.add(monthWages.getScorePerYuan() != null ? monthWages.getScorePerYuan() : BigDecimal.ZERO);
            fixedPayTotal = fixedPayTotal.add(monthWages.getFixedPay() != null ? monthWages.getFixedPay() : BigDecimal.ZERO);
            pieceRateSalaryTotal = pieceRateSalaryTotal.add(monthWages.getPieceRateSalary() != null ? monthWages.getPieceRateSalary() : BigDecimal.ZERO);
            overtimePayTotal = overtimePayTotal.add(monthWages.getOvertimePay() != null ? monthWages.getOvertimePay() : BigDecimal.ZERO);
            subsidyTotal = subsidyTotal.add(monthWages.getSubsidy() != null ? monthWages.getSubsidy() : BigDecimal.ZERO);
            deductionTotal = deductionTotal.add(monthWages.getDeduction() != null ? monthWages.getDeduction() : BigDecimal.ZERO);
            finalSalaryTotal = finalSalaryTotal.add(monthWages.getFinalSalary() != null ? monthWages.getFinalSalary() : BigDecimal.ZERO);
            overtimeHoursTotal = overtimeHoursTotal.add(monthWages.getOvertimeHours() != null ? monthWages.getOvertimeHours() : BigDecimal.ZERO);
            if (monthWages.getOvertimeUnitPrice() != null) {
                overtimeUnitPriceTotal += monthWages.getOvertimeUnitPrice();
            }

            monthWages.setSyncStatusName(MonthWagesSyncStatus.getNameByCode(monthWages.getSyncStatus()));
            if (MonthWagesSyncStatus.PENDING_REVIEW.getCode().equals(monthWages.getSyncStatus())) {
                monthWages.setBtnsStatus(0);
            } else {
                monthWages.setBtnsStatus(1);
            }
        }

        // 合计
        mergeNode.put("billDate", "合计");
//        mergeNode.put("scorePerYuan", scorePerYuanTotal);
        mergeNode.put("fixedPay", fixedPayTotal);
        mergeNode.put("pieceRateSalary", pieceRateSalaryTotal);
        mergeNode.put("overtimeHours", overtimeHoursTotal);
        mergeNode.put("overtimeUnitPrice", overtimeUnitPriceTotal);
        mergeNode.put("overtimePay", overtimePayTotal);
        mergeNode.put("subsidy", subsidyTotal);
        mergeNode.put("deduction", deductionTotal);
        mergeNode.put("finalSalary", finalSalaryTotal);
        return pageInfo;
    }

    /**
     * 更新研发机构月工资表
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(AgencyMonthWagesModifyDto modifyDto) {
        // 扣款为null默认置为0
        if (modifyDto.getDeduction() == null) {
            modifyDto.setDeduction(BigDecimal.ZERO);
        }
        AgencyMonthWages agencyMonthWages = AgencyMonthWagesMapper.INSTANCE.modifyDto2Entity(modifyDto);
        calculateSalary(agencyMonthWages);
        modifyDto.setFinalSalary(agencyMonthWages.getFinalSalary());
        return biz.update(modifyDto);
    }

    /**
     * 删除研发机构月工资表(批量)
     *
     * @param queryAgencyMonthWagesVo
     * @return
     */
    @Override
    public Boolean deleteBatch(AgencyMonthWagesQueryVo queryAgencyMonthWagesVo) {
        if (CollUtil.isEmpty(queryAgencyMonthWagesVo.getIdList())) {
            throw new ServiceException("请选择要删除的信息");
        }
        List<AgencyMonthWages> agencyMonthWagesList = biz.queryList(AgencyMonthWagesQueryDto.builder()
                .id(queryAgencyMonthWagesVo.getId())
                .idList(queryAgencyMonthWagesVo.getIdList())
                .build());
        if (agencyMonthWagesList.stream().anyMatch(s -> !MonthWagesSyncStatus.PENDING_REVIEW.getCode().equals(s.getSyncStatus()))) {
            throw new ServiceException("请选择待审核的数据进行删除");
        }

        UpdateWrapper<AgencyMonthWages> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("del_flag", Boolean.TRUE);
        updateWrapper.in("id", queryAgencyMonthWagesVo.getIdList());
        return biz.update(updateWrapper);
    }

    /**
     * 发机构月工资审核提交(支持批量和单个)
     *
     * @param queryDto
     * @return
     */
    @Override
    public Boolean review(AgencyMonthWagesQueryDto queryDto) {
        List<AgencyMonthWages> agencyMonthWagesList = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(agencyMonthWagesList)) {
            agencyMonthWagesList.forEach(agencyMonthWages -> {
                agencyMonthWages.setSyncStatus(MonthWagesSyncStatus.REVIEWED.getCode());
            });
            biz.updateBatchById(agencyMonthWagesList);
        }

        return Boolean.TRUE;
    }

    /**
     * 研发机构月工资反审核提交(支持批量和单个)
     *
     * @param queryDto
     * @return
     */
    @Override
    public Boolean antiReview(AgencyMonthWagesQueryDto queryDto) {
        List<AgencyMonthWages> agencyMonthWagesList = biz.queryList(queryDto);
        if (CollUtil.isNotEmpty(agencyMonthWagesList)) {
            List<String> deleteList = new ArrayList<>();
            agencyMonthWagesList.forEach(agencyMonthWages -> {
                if (MonthWagesSyncStatus.YES_SYNCED.getCode().equals(agencyMonthWages.getSyncStatus())) {
                    deleteList.add(agencyMonthWages.getId());
                }
                agencyMonthWages.setSyncStatus(MonthWagesSyncStatus.PENDING_REVIEW.getCode());
            });
            if (CollUtil.isNotEmpty(deleteList)) {
                thirdWageClient.deleteWageBpPersonSalary(agencyMonthWagesList.get(0).getTenantId(), deleteList);
            }
            biz.updateBatchById(agencyMonthWagesList);
        }

        return Boolean.TRUE;
    }

    @Override
    public Boolean syncToFinanceSystem(AgencyMonthWagesSyncVo syncVo) {
        List<AgencyMonthWages> agencyMonthWagesList = biz.queryList(AgencyMonthWagesQueryDto.builder()
                .idList(syncVo.getIdList())
                .build());
        if (CollUtil.isEmpty(agencyMonthWagesList) ||
                agencyMonthWagesList.stream().anyMatch(s -> !MonthWagesSyncStatus.REVIEWED.getCode().equals(s.getSyncStatus()))) {
            throw new ServiceException("请选择已审核的数据进行同步");
        }
        List<ThirdWageBpPersonSalaryDto> list = agencyMonthWagesList.stream().map(s -> ThirdWageBpPersonSalaryDto.builder()
                .outputDate(s.getBillDate().atStartOfDay().toInstant(ZoneOffset.of("+8")).toEpochMilli())
                .dataKey(s.getId())
                .empNo(s.getWorkNo())
                .empNm(s.getUserName())
                .salary(s.getPieceRateSalary())
                .groupNm(s.getDeptName())
                .groupNo(s.getDeptCode())
                .disabled("0")
                .build()).toList();
        thirdWageClient.pushWageBpPersonSalary(agencyMonthWagesList.get(0).getTenantId(), list);
        for (AgencyMonthWages agencyMonthWage : agencyMonthWagesList) {
            agencyMonthWage.setSyncStatus(MonthWagesSyncStatus.YES_SYNCED.getCode());
            agencyMonthWage.setIsSkipAutoFill(Boolean.TRUE);
        }
        biz.updateBatchById(agencyMonthWagesList);
        return Boolean.TRUE;
    }


    /**
     * 计算工资
     *
     * @param monthWages 研发机构月工资表
     */
    private void calculateSalary(AgencyMonthWages monthWages) {
        BigDecimal fixedPay = monthWages.getFixedPay();
        BigDecimal pieceRateSalary = monthWages.getPieceRateSalary();
        BigDecimal overtimePay = monthWages.getOvertimePay();
        BigDecimal subsidy = monthWages.getSubsidy();
        BigDecimal deduction = monthWages.getDeduction();

        // 计算最终工资
        BigDecimal finalSalary = BigDecimal.ZERO;
        if (fixedPay != null) {
            finalSalary = finalSalary.add(fixedPay);
        }
        if (pieceRateSalary != null) {
            finalSalary = finalSalary.add(pieceRateSalary);
        }
        if (overtimePay != null) {
            finalSalary = finalSalary.add(overtimePay);
        }
        if (subsidy != null) {
            finalSalary = finalSalary.add(subsidy);
        }
        if (deduction != null) {
            finalSalary = finalSalary.subtract(deduction);
        }

        // 设置最终工资
        monthWages.setFinalSalary(finalSalary);
    }
}
