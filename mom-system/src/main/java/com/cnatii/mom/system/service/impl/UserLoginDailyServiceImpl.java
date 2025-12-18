package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.UserStatusEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.common.system.dto.query.UserLoginDailyQueryDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyUserSummaryViewDto;
import com.cnatii.mom.system.biz.UserLoginDailyBiz;
import com.cnatii.mom.system.dao.UserUsedDailyDao;
import com.cnatii.mom.system.entity.UserLoginDaily;
import com.cnatii.mom.system.mapper.UserLoginDailyMapper;
import com.cnatii.mom.system.service.UserLoginDailyService;
import com.cnatii.mom.system.vo.input.poi.EasyPoiUserLoginDailVo;
import com.cnatii.mom.system.vo.output.UserLoginDailyGetVo;
import com.cnatii.mom.system.vo.output.UserLoginSummaryGetVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-12-20
 */
@Service
public class UserLoginDailyServiceImpl implements UserLoginDailyService {
    @Resource
    private UserLoginDailyBiz biz;
    @Resource
    private UserUsedDailyDao userUsedDailyDao;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Override
    public void init(SystemWorkAddDto addDto) {
        LocalDate date = addDto.getDate();
        if (date == null) {
            date = LocalDate.now().minusMonths(1);
        }
        List<AccountUserViewDto> userList = accountUserClient.queryList(AccountUserQueryDto.builder()
                .tenantId(addDto.getTenantId())
                .neStatus(UserStatusEnum.FORBID.getCode())
                .build());
        List<AccountDeptViewDto> deptList = accountDeptClient.getAll(AccountDeptQueryDto.builder()
                .tenantId(addDto.getTenantId())
                .build());
        LocalDate start = date.minusDays(date.getDayOfMonth() - 1);
        LocalDate end = date.plusMonths(1).minusDays(date.getDayOfMonth());
        List<UserUsedDailyUserSummaryViewDto> userSummaryList = userUsedDailyDao.selectUserCount(UserUsedDailyUserSummaryQueryDto
                .builder()
                .tenantId(addDto.getTenantId())
                .startTime(start)
                .endTime(end)
                .build());
        List<UserLoginDaily> addList = new ArrayList<>(userList.size());
        String usedDate = date.format(DateTimeFormatter.ofPattern("yyyyMM"));
        AccountDeptViewDto defaultDept = AccountDeptViewDto.builder()
                .deptCode("")
                .name("")
                .build();
        for (AccountUserViewDto userViewDto : userList) {
            AccountDeptViewDto deptViewDto = deptList.stream()
                    .filter(item -> item.getId().equals(userViewDto.getDeptId())).findFirst()
                    .orElse(defaultDept);
            UserLoginDaily loginDaily = UserLoginDaily.builder()
                    .usedDate(usedDate)
                    .workNo(userViewDto.getWorkNo())
                    .userName(userViewDto.getName())
                    .userType(userViewDto.getUserType())
                    .deptId(userViewDto.getDeptId())
                    .deptCode(deptViewDto.getDeptCode())
                    .deptName(deptViewDto.getName())
                    .usageDays(userSummaryList.stream()
                            .filter(item -> item.getWorkNo().equals(userViewDto.getWorkNo()))
                            .findFirst().map(UserUsedDailyUserSummaryViewDto::getQuantity).orElse(0))
                    .build();
            loginDaily.setTenantId(addDto.getTenantId());
            addList.add(loginDaily);
        }
        VOUtil.fillCreateListSpecial(addList);
        biz.saveBatch(addList);
    }

    @Override
    public List<UserLoginSummaryGetVo> querySummary(UserLoginDailyQueryDto queryUserLoginDailyVo) {
        List<UserLoginSummaryGetVo> summaryList = getUserLoginSummaryGetVos(queryUserLoginDailyVo);
        return summaryList;
    }

    @Override
    public void importExcel(MultipartFile file) {
        List<EasyPoiUserLoginDailVo> importList = ExcelUtil.getImportExcelList(file, EasyPoiUserLoginDailVo.class);
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        List<String> workList = importList.stream().map(EasyPoiUserLoginDailVo::getWorkNo).toList();
        List<UserLoginDaily> list = biz.list(new LambdaQueryWrapper<UserLoginDaily>()
                .eq(UserLoginDaily::getUsedDate, importList.get(0).getUsedDate())
                .in(UserLoginDaily::getWorkNo, workList));
        for (UserLoginDaily userLoginDaily : list) {
            userLoginDaily.setUsageDays(userLoginDaily.getUsageDays() + 1);
        }
        VOUtil.fillUpdateList(list);
        biz.updateBatchById(list);
    }

    private List<UserLoginSummaryGetVo> getUserLoginSummaryGetVos(UserLoginDailyQueryDto queryUserLoginDailyVo) {
        if (StringUtils.isBlank(queryUserLoginDailyVo.getUsedDate())) {
            throw new CheckedException("请选择使用年月");
        }
        List<UserLoginDaily> dataList = biz.queryList(queryUserLoginDailyVo);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("查找不到数据");
        }
        //按照部门分组
        Collection<List<UserLoginDaily>> deptList = dataList.stream().collect(Collectors.groupingBy(s -> s.getDeptId())).values();
        List<UserLoginSummaryGetVo> summaryList = new ArrayList<>();
        DecimalFormat df = new DecimalFormat("#.##");
        for (List<UserLoginDaily> list : deptList) {
            UserLoginSummaryGetVo build = UserLoginSummaryGetVo.builder()
                    .usedDate(queryUserLoginDailyVo.getUsedDate())
                    .deptId(list.get(0).getDeptId())
                    .deptCode(list.get(0).getDeptCode())
                    .deptName(list.get(0).getDeptName())
                    .userTotal(list.size())
                    .usedCount(list.stream().filter(item -> item.getUsageDays() > 0).count())
                    .unUsedCount(list.stream().filter(item -> item.getUsageDays() == 0).count())
                    .build();
            build.setUsedRate(df.format(build.getUsedCount() * 100 / build.getUserTotal()) + "%");
            summaryList.add(build);
        }
        summaryList = summaryList.stream().sorted(Comparator.comparing(s -> s.getDeptCode())).toList();
        return summaryList;
    }

    @Override
    public void exportData(UserLoginDailyQueryDto param, HttpServletResponse response) {
        if (StringUtils.isBlank(param.getUsedDate())) {
            throw new CheckedException("请选择使用年月");
        }
        //2、查询处理
        List<UserLoginDaily> dataList = biz.queryList(param);
        if (CollUtil.isEmpty(dataList)) {
            throw new CheckedException("无数据导出");
        }
        List<UserLoginDailyGetVo> list = UserLoginDailyMapper.INSTANCE.entityList2VoList(dataList);
        //导出数据
        ExcelUtil.exportExcel(list, param.getUsedDate() + "用户登陆明细表", UserLoginDailyGetVo.class, response);
    }

    @Override
    public void exportSummaryData(UserLoginDailyQueryDto param, HttpServletResponse response) {
        List<UserLoginSummaryGetVo> summaryList = getUserLoginSummaryGetVos(param);
        //导出数据
        ExcelUtil.exportExcel(summaryList, param.getUsedDate() + "用户登陆部门汇总表", UserLoginSummaryGetVo.class, response);
    }
}
