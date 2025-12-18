package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserCountDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.account.UserTypeEnum;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyUserSummaryQueryDto;
import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.common.system.dto.query.SystemWorkQueryDto;
import com.cnatii.mom.common.system.dto.view.SystemWorkViewDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyUserSummaryViewDto;
import com.cnatii.mom.system.biz.SystemFunctionBiz;
import com.cnatii.mom.system.biz.SystemWorkBiz;
import com.cnatii.mom.system.dao.SystemWorkDao;
import com.cnatii.mom.system.dao.UserUsedDailyDao;
import com.cnatii.mom.system.entity.SystemWork;
import com.cnatii.mom.system.mapper.SystemWorkMapper;
import com.cnatii.mom.system.service.SystemWorkService;
import com.cnatii.mom.system.service.UserUsedDailyService;
import com.cnatii.mom.system.vo.export.UserUsedMenuVo;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * <p>
 * 系统运行报表 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-30
 */
@Service
@Slf4j
public class SystemWorkServiceImpl implements SystemWorkService {
    @Resource
    private SystemWorkDao systemWorkDao;
    @Resource
    private SystemWorkBiz biz;
    @Resource
    private UserUsedDailyDao userUsedDailyDao;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private UserUsedDailyService userUsedDailyService;
    @Resource
    private SystemFunctionBiz systemFunctionBiz;

    @Override
    public PageInfo<SystemWorkViewDto> queryPage(SystemWorkQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        QueryWrapper<SystemWork> queryWrapper = new QueryWrapper<>();
        queryWrapper.orderByDesc("id");
        // 1、查询品牌表列表信息
        List<SystemWork> infoList = systemWorkDao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SystemWork> srcPageInfo = new PageInfo<>(infoList);
        return SystemWorkMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean delete(String id) {
        return biz.removeById(id);
    }

    @Override
    public void modify(SystemWorkViewDto dto) {
        SystemWork entity = biz.getById(dto.getId());
        if (entity == null) {
            throw new ServiceException("修改的数据不存在");
        }
        entity = SystemWorkMapper.INSTANCE.view2EntityDto(dto);
        handleRate(entity);
        biz.updateById(entity);
    }

    private static void handleRate(SystemWork entity) {
        entity.setEffectiveUserTotal(entity.getEffectiveInternalUser() + entity.getEffectiveExternalUser());
        DecimalFormat df = new DecimalFormat("#.##");
        if (entity.getActiveDayTotal() != null && entity.getActiveDayTotal() != 0) {
            entity.setDailyUsageFrequency(entity.getUsageFunctionTotal() / entity.getActiveDayTotal());
        }
        if (entity.getOrgUserTotal() != null && entity.getOrgUserTotal() != 0) {
            String orgUserRate = df.format(((double) entity.getSystemUserTotal() * 100 / entity.getOrgUserTotal()));
            entity.setOrgUserRate(orgUserRate + "%");
        }
        if (entity.getSystemUserTotal() != null && entity.getSystemUserTotal() != 0) {
            String userActiveRate = df.format(((double) entity.getEffectiveUserTotal() * 100 / entity.getSystemUserTotal()));
            entity.setUserActiveRate(userActiveRate + "%");
        }
        if (entity.getMenuTotal() != null && entity.getMenuTotal() != 0) {
            String menuUsageRate = df.format(((double) entity.getEffectiveMenuTotal() * 100 / entity.getMenuTotal()));
            entity.setMenuUsageRate(menuUsageRate + "%");
        }
        if (entity.getFunctionTotal() != null && entity.getFunctionTotal() != 0) {
            String functionUsageRate = df.format(((double) entity.getEffectiveFunctionTotal() * 100 / entity.getFunctionTotal()));
            entity.setFunctionUsageRate(functionUsageRate + "%");
        }

    }

    @Override
    public void init(SystemWorkAddDto addDto) {
        LocalDate date = addDto.getDate();
        if (date == null) {
            date = LocalDate.now().minusMonths(1);
        }
        LocalDate start = date.minusDays(date.getDayOfMonth() - 1);
        LocalDate end = date.plusMonths(1).minusDays(date.getDayOfMonth());
        UserUsedDailyUserSummaryQueryDto queryDto = UserUsedDailyUserSummaryQueryDto
                .builder()
                .tenantId(addDto.getTenantId())
                .startTime(start)
                .endTime(end)
                .build();
        SystemWork entity = SystemWork.builder()
                .usedDate(date.format(DateTimeFormatter.ofPattern("yyyyMM")))
                .build();
        entity.setTenantId(addDto.getTenantId());
        Integer activeDay = userUsedDailyDao.selectUsedDateCount(queryDto);
        if (activeDay == null || activeDay == 0) {
            throw new ServiceException("当前日期没有数据:" + queryDto);
        }
        entity.setActiveDay(activeDay);
        //计算菜单数据
        handleMenuData(queryDto, entity);
        //计算用户数据
        handleUserData(queryDto, entity);
        //计算功能使用频率
        handleDailyUsageFrequency(queryDto, entity);
        //计算百分比
        handleRate(entity);
        VOUtil.fillCreateSpecial(entity);
        biz.save(entity);
    }

    private void handleDailyUsageFrequency(UserUsedDailyUserSummaryQueryDto queryDto, SystemWork entity) {
        Integer activeDayTotal = userUsedDailyDao.selectUserDaySummary(queryDto);
        Integer usageFunctionTotal = userUsedDailyDao.selectClickFrequencySummary(queryDto);
        entity.setUsageFunctionTotal(usageFunctionTotal);
        entity.setActiveDayTotal(activeDayTotal);
    }

    private void handleUserData(UserUsedDailyUserSummaryQueryDto queryDto, SystemWork entity) {
        List<UserUsedDailyUserSummaryViewDto> userSummary = userUsedDailyDao.selectUserTypeCount(queryDto);
        //统计外部用户数量
        int effectiveExternalUser = userSummary.stream().filter(s -> UserTypeEnum.EXTERNAL.getCode().toString().equals(s.getUserType())).mapToInt(s -> s.getQuantity()).sum();
        entity.setEffectiveExternalUser(effectiveExternalUser);
        //统计内部用户数量
        int effectiveInternalUser = userSummary.stream().filter(s -> !UserTypeEnum.EXTERNAL.getCode().toString().equals(s.getUserType())).mapToInt(s -> s.getQuantity()).sum();
        entity.setEffectiveInternalUser(effectiveInternalUser);

        List<AccountUserCountDto> userList = accountUserClient.getUserCount(queryDto.getTenantId());
        int sum = userList.stream().filter(s -> !s.getUserType().equals(UserTypeEnum.EXTERNAL.getCode()))
                .mapToInt(AccountUserCountDto::getUserCount).sum();
        entity.setSystemUserTotal(sum);
        StringBuilder message = new StringBuilder();
        for (AccountUserCountDto accountUserCountDto : userList) {
            message.append("用户类型: ")
                    .append(accountUserCountDto.getUserType())
                    .append(", 数量: ")
                    .append(accountUserCountDto.getUserCount())
                    .append("\n");
        }
        entity.setUserTotal(message.toString());
    }

    private void handleMenuData(UserUsedDailyUserSummaryQueryDto queryDto, SystemWork entity) {
        List<UserUsedMenuVo> dataList = userUsedDailyService.getUsedMenuReport(queryDto.getTenantId(), queryDto.getStartTime(), queryDto.getEndTime());
        entity.setEffectiveMenuTotal((int) dataList.stream().filter(s -> s.getQuantity() != 0).count());
        entity.setMenuTotal(dataList.size());

        long count = systemFunctionBiz.count();
        Integer effectiveFunctionTotal = userUsedDailyDao.selectUseFunctionCount(queryDto);
        entity.setFunctionTotal((int) count);
        entity.setEffectiveFunctionTotal(effectiveFunctionTotal);
    }
}
