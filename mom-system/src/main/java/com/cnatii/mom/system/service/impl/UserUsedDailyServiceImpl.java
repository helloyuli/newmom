package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountMenuClient;
import com.cnatii.mom.common.account.dto.query.AccountMenuQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.account.MenuTypeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.cnatii.mom.common.system.dto.view.UserUsedMenuViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.system.biz.SystemFunctionMenuMapBiz;
import com.cnatii.mom.system.biz.UserUsedDailyBiz;
import com.cnatii.mom.system.dao.UserUsedDailyDao;
import com.cnatii.mom.system.entity.SystemFunctionMenuMap;
import com.cnatii.mom.system.service.UserUsedDailyService;
import com.cnatii.mom.system.vo.export.UserUsedMenuVo;
import com.cnatii.mom.system.vo.export.UserUsedSummaryVo;
import com.cnatii.mom.system.vo.query.UserUsedDailyQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-09-10
 */
@Service
public class UserUsedDailyServiceImpl implements UserUsedDailyService {
    @Resource
    private UserUsedDailyBiz biz;
    @Resource
    private UserUsedDailyDao userUsedDailyDao;
    @Resource
    private AccountMenuClient accountMenuClient;
    @Resource
    private SystemFunctionMenuMapBiz systemFunctionMenuMapBiz;

    @Override
    public PageInfo<UserUsedDailyViewDto> queryUserUsedDailySummaryPage(UserUsedDailyQueryDto queryUserUsedDailyDto) {
        return biz.queryUserUsedDailySummaryPage(queryUserUsedDailyDto);
    }

    @Override
    public void exportReport(UserUsedDailyQueryVo param, HttpServletResponse response) {
        if (CollUtil.isEmpty(param.getUsedDates()) || param.getUsedDates().size() != 2) {
            throw new CheckedException("导出时间区间不能为空");
        }
        String startDayDate = param.getUsedDates().get(0);
        String endDayDate = param.getUsedDates().get(1);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDayDate, dateTimeFormatter);
        LocalDate end = LocalDate.parse(endDayDate, dateTimeFormatter);
        String tenantId = LoginHelper.getTenantId();
        List<UserUsedSummaryVo> list = userUsedDailyDao.selectUserUseMenuFunction(UserUsedDailyUserSummaryQueryDto
                .builder()
                .tenantId(tenantId)
                .startTime(start)
                .endTime(end)
                .build());
        List<AccountMenuViewDto> menuViewDtos = accountMenuClient.queryList(AccountMenuQueryDto.builder()
                .tenantId(tenantId)
                .menuTypeList(Arrays.asList(MenuTypeEnum.FUNCTION.getCode(), MenuTypeEnum.REPORT.getCode(), MenuTypeEnum.MANAGEREPORT.getCode())).build());

        for (UserUsedSummaryVo useMenuDatum : list) {
            AccountMenuViewDto accountMenuViewDto = menuViewDtos.stream().filter(s -> s.getTargetId().equals(useMenuDatum.getMenuCode())).findFirst().orElse(null);
            if (accountMenuViewDto != null) {
                useMenuDatum.setMenuName(accountMenuViewDto.getTitle());
                useMenuDatum.setMenuTypeName(MenuTypeEnum.getNameByCode(accountMenuViewDto.getMenuType()));
            }
        }
        //导出数据
        ExcelUtil.exportExcel(list, "用户菜单功能使用明细表", UserUsedSummaryVo.class, response);
    }

    @Override
    public void exportSummaryReport(UserUsedDailyQueryVo param, HttpServletResponse response) {
        if (CollUtil.isEmpty(param.getUsedDates()) || param.getUsedDates().size() != 2) {
            throw new CheckedException("导出时间区间不能为空");
        }
        String startDayDate = param.getUsedDates().get(0);
        String endDayDate = param.getUsedDates().get(1);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDayDate, dateTimeFormatter);
        LocalDate end = LocalDate.parse(endDayDate, dateTimeFormatter);
        String tenantId = LoginHelper.getTenantId();
        List<UserUsedSummaryVo> list = userUsedDailyDao.selectUserUseMenu(UserUsedDailyUserSummaryQueryDto
                .builder()
                .tenantId(tenantId)
                .startTime(start)
                .endTime(end)
                .build());
        List<AccountMenuViewDto> menuViewDtos = accountMenuClient.queryList(AccountMenuQueryDto.builder()
                .tenantId(tenantId)
                .menuTypeList(Arrays.asList(MenuTypeEnum.FUNCTION.getCode(), MenuTypeEnum.REPORT.getCode(), MenuTypeEnum.MANAGEREPORT.getCode())).build());

        for (UserUsedSummaryVo useMenuDatum : list) {
            AccountMenuViewDto accountMenuViewDto = menuViewDtos.stream().filter(s -> s.getTargetId().equals(useMenuDatum.getMenuCode())).findFirst().orElse(null);
            if (accountMenuViewDto != null) {
                useMenuDatum.setMenuName(accountMenuViewDto.getTitle());
                useMenuDatum.setMenuTypeName(MenuTypeEnum.getNameByCode(accountMenuViewDto.getMenuType()));
            }
        }
        //导出数据
        ExcelUtil.exportExcel(list, "用户菜单使用汇总表", UserUsedSummaryVo.class, response);
    }

    @Override
    public void exportMenuReport(UserUsedDailyQueryVo param, HttpServletResponse response) {
        if (CollUtil.isEmpty(param.getUsedDates()) || param.getUsedDates().size() != 2) {
            throw new CheckedException("导出时间区间不能为空");
        }
        String startDayDate = param.getUsedDates().get(0);
        String endDayDate = param.getUsedDates().get(1);
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate start = LocalDate.parse(startDayDate, dateTimeFormatter);
        LocalDate end = LocalDate.parse(endDayDate, dateTimeFormatter);
        List<UserUsedMenuVo> list = getUsedMenuReport(LoginHelper.getTenantId(), start, end);
        //导出数据
        ExcelUtil.exportExcel(list, "菜单使用情况", UserUsedMenuVo.class, response);
    }

    @Override
    public List<UserUsedMenuVo> getUsedMenuReport(String tenantId, LocalDate start, LocalDate end) {
        List<UserUsedMenuViewDto> useMenuData = userUsedDailyDao.selectUseMenuData(UserUsedDailyUserSummaryQueryDto
                .builder()
                .tenantId(tenantId)
                .startTime(start)
                .endTime(end)
                .build());
        List<AccountMenuViewDto> accountMenuViewDtos = accountMenuClient.queryList(AccountMenuQueryDto.builder()
                .tenantId(tenantId)
                .menuTypeList(Arrays.asList(MenuTypeEnum.FUNCTION.getCode(), MenuTypeEnum.REPORT.getCode(), MenuTypeEnum.MANAGEREPORT.getCode())).build());

        List<SystemFunctionMenuMap> mapList = systemFunctionMenuMapBiz.list();
        List<UserUsedMenuVo> list = new ArrayList<>();
        for (AccountMenuViewDto accountMenuViewDto : accountMenuViewDtos) {
            UserUsedMenuVo userUsedMenuVo = new UserUsedMenuVo();
            userUsedMenuVo.setMenuCode(accountMenuViewDto.getTargetId());
            userUsedMenuVo.setMenuName(accountMenuViewDto.getTitle());
            userUsedMenuVo.setMenuTypeName(MenuTypeEnum.getNameByCode(accountMenuViewDto.getMenuType()));
            userUsedMenuVo.setQuantity(useMenuData.stream().filter(s -> s.getMenuCode().equals(accountMenuViewDto.getTargetId())).mapToInt(s -> s.getQuantity()).sum());
            userUsedMenuVo.setFunctionQuantity(mapList.stream().filter(s -> s.getMenuCode().equals(accountMenuViewDto.getTargetId())).count());
            list.add(userUsedMenuVo);
        }
        return list;
    }
}
