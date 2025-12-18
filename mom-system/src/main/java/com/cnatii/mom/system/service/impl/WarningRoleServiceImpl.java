package com.cnatii.mom.system.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.system.GroupFinishWarningRoleItem;
import com.cnatii.mom.common.enums.system.GroupWarningRoleItem;
import com.cnatii.mom.common.enums.system.ProcessWarningRoleItem;
import com.cnatii.mom.common.enums.system.WarningRoleEnum;
import com.cnatii.mom.common.system.dto.add.WarningRoleTimeAddDto;
import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.biz.WarningRoleBiz;
import com.cnatii.mom.system.biz.WarningRoleTimeBiz;
import com.cnatii.mom.system.entity.WarningRole;
import com.cnatii.mom.system.entity.WarningRoleTime;
import com.cnatii.mom.system.mapper.WarningRoleMapper;
import com.cnatii.mom.system.mapper.WarningRoleTimeMapper;
import com.cnatii.mom.system.service.WarningRoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.*;


/**
 * <p>
 * 消息预警规则表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
@Service
public class WarningRoleServiceImpl implements WarningRoleService {

    @Resource
    private WarningRoleBiz biz;

    @Resource
    private WarningRoleTimeBiz warningRoleTimeBiz;

    @Resource
    private AccountUserClient accountUserClient;

    /**
     * 批量添加时间间隔
     *
     * @param modifyDto 修改数据
     * @return {@link WarningRoleViewDto }
     */
    @Override
    public WarningRoleViewDto batchAddTime(WarningRoleModifyDto modifyDto) {
        //1. 获取当前规则
        WarningRole warningRole = biz.queryById(modifyDto.getId());
        WarningRoleViewDto warningRoleViewDto = WarningRoleMapper.INSTANCE.entity2ViewDto(warningRole);
        //2. 校验预警工时是否存在交叉
        if (CollUtil.isNotEmpty(modifyDto.getTimeList())) {
            //写入起止时间
            for (WarningRoleTimeAddDto timeAddDto : modifyDto.getTimeList()) {
                timeAddDto.setWarningRoleId(modifyDto.getId());
                timeAddDto.setWarningRoleCode(warningRole.getRoleCode());
                timeAddDto.setStartTime(LocalTime.of(Integer.parseInt(timeAddDto.getTimeArea().get(0)), 0,0));
                timeAddDto.setEndTime(LocalTime.of(Integer.parseInt(timeAddDto.getTimeArea().get(1)), 0,0));
            }
            //根据创建时间排序
            modifyDto.getTimeList().sort(Comparator.comparing(WarningRoleTimeAddDto::getStartTime));
            LocalTime beforeStartTime = null;
            LocalTime beforeEndTime = null;
            for (WarningRoleTimeAddDto timeAddDto : modifyDto.getTimeList()) {
                //判断
                if (beforeStartTime != null && beforeEndTime != null) {
                    if (beforeEndTime.isAfter(timeAddDto.getStartTime())) {
                        throw new CheckedException("存在交叉的时间区间，请查验");
                    }
                }
                //重新赋值
                beforeStartTime = timeAddDto.getStartTime();
                beforeEndTime = timeAddDto.getEndTime();
            }
            //计算时间间隔总计
            warningRoleViewDto.setSumAreaHour(modifyDto.getTimeList().stream().mapToLong(time -> LocalDateTimeUtil.between(time.getStartTime().atDate(LocalDate.now()), time.getEndTime().atDate(LocalDate.now()),ChronoUnit.HOURS)).sum());
            //先删后插
            warningRoleTimeBiz.remove(new LambdaQueryWrapper<WarningRoleTime>().eq(WarningRoleTime::getWarningRoleId, modifyDto.getId()));
            //插入数据
            warningRoleTimeBiz.batchAdd(modifyDto.getTimeList());
        }
        return warningRoleViewDto;
    }

    /**
     * 根据主键查询目标数据
     *
     * @param id 身份证件
     * @return {@link WarningRoleViewDto }
     */
    @Override
    public WarningRoleViewDto queryById(String id) {

        WarningRole warningRole = biz.queryById(id);
        WarningRoleViewDto warningRoleViewDto = WarningRoleMapper.INSTANCE.entity2ViewDto(warningRole);
        if (warningRoleViewDto == null) {
            return null;
        }
        initVoResult(warningRoleViewDto);
        return warningRoleViewDto;
    }

    /**
     * 通过规则代码获取预警规则详情
     *
     * @param roleCode 角色代码
     * @return {@link WarningRoleViewDto }
     */
    @Override
    public WarningRoleViewDto queryByRoleCode(String roleCode) {
        if (StrUtil.isBlank(roleCode)) {
            return null;
        }
        WarningRole warningRole = biz.queryByModel(WarningRoleQueryDto.builder().roleCode(roleCode).build());
        WarningRoleViewDto warningRoleViewDto = WarningRoleMapper.INSTANCE.entity2ViewDto(warningRole);
        if (warningRoleViewDto == null) {
            return null;
        }
        initVoResult(warningRoleViewDto);
        return warningRoleViewDto;
    }

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleViewDto }>
     */
    @Override
    public List<WarningRoleViewDto> queryList(WarningRoleQueryDto queryDto) {
        List<WarningRole> warningRoles = biz.queryList(queryDto);
        if (CollUtil.isEmpty(warningRoles)) {
            return  null;
        }
        List<WarningRoleViewDto> viewDtoList = WarningRoleMapper.INSTANCE.entityList2ViewDtoList(warningRoles);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 根据预警表主键查询预警时间列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleViewDto }>
     */
    @Override
    public List<WarningRoleTimeViewDto> queryTimeList(WarningRoleQueryDto queryDto) {
        List<WarningRoleTime> warningRoleTimes = warningRoleTimeBiz.queryList(WarningRoleTimeQueryDto.builder().warningRoleId(queryDto.getId()).build());
        List<WarningRoleTimeViewDto> viewDtoList = WarningRoleTimeMapper.INSTANCE.entityList2ViewDtoList(warningRoleTimes);
        initTimeListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 初始化列表查询
     *
     * @param viewDtoList 查看dto列表
     */
    private void initTimeListResult(List<WarningRoleTimeViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (WarningRoleTimeViewDto viewDto : viewDtoList) {
                List<String> timeArea = new ArrayList<>();
                timeArea.add(String.valueOf(viewDto.getStartTime().getHour()));
                timeArea.add(String.valueOf(viewDto.getEndTime().getHour()));
                viewDto.setTimeArea(timeArea);
            }
            //添加行号
            for (int i = 0; i < viewDtoList.size(); i++) {
                viewDtoList.get(i).setRowNo(i + 1);
            }
        }
    }

    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<WarningRoleViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            for (WarningRoleViewDto viewDto : viewDtoList) {
                if (WarningRoleEnum.PROCESS_WARNING.getCode().equals(viewDto.getRoleCode())) {
                    List<Map<String, String>> roleItemList = new ArrayList<>();
                    for (ProcessWarningRoleItem value : ProcessWarningRoleItem.values()) {
                        Map<String, String> roleItem = new HashMap<>();
                        roleItem.put("key", value.getCode());
                        roleItem.put("title", value.getName());
                        roleItemList.add(roleItem);
                    }
                    viewDto.setRoleItemList(roleItemList);
                }
                if (WarningRoleEnum.GROUP_WARNING.getCode().equals(viewDto.getRoleCode())) {
                    List<Map<String, String>> roleItemList = new ArrayList<>();
                    for (GroupWarningRoleItem value : GroupWarningRoleItem.values()) {
                        Map<String, String> roleItem = new HashMap<>();
                        roleItem.put("key", value.getCode());
                        roleItem.put("title", value.getName());
                        roleItemList.add(roleItem);
                   }
                    viewDto.setRoleItemList(roleItemList);
                }
                if (WarningRoleEnum.GROUP_FINISH_WARNING.getCode().equals(viewDto.getRoleCode())) {
                    List<Map<String, String>> roleItemList = new ArrayList<>();
                    for (GroupFinishWarningRoleItem value : GroupFinishWarningRoleItem.values()) {
                        Map<String, String> roleItem = new HashMap<>();
                        roleItem.put("key", value.getCode());
                        roleItem.put("title", value.getName());
                        roleItemList.add(roleItem);
                    }
                    viewDto.setRoleItemList(roleItemList);
                }
            }
        }
    }


    /**
     * 初始化对象查询结果
     *
     * @param warningRoleViewDto 警告角色视图dto
     */
    private void initVoResult(WarningRoleViewDto warningRoleViewDto){
        if (warningRoleViewDto != null) {
            //获取人员对象
            if (CollUtil.isNotEmpty(warningRoleViewDto.getNoticeUser())) {
                List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto.builder().idList(warningRoleViewDto.getNoticeUser()).build());
                if (CollUtil.isNotEmpty(userViewDtoList)) {
                    List<Map<String, Object>> userVoList = new ArrayList<>();
                    for (AccountUserViewDto accountUserViewDto : userViewDtoList) {
                        Map<String, Object> userVo = new HashMap<>();
                        userVo.put("id", accountUserViewDto.getId());
                        userVo.put("name", accountUserViewDto.getName());
                        userVoList.add(userVo);
                    }
                    warningRoleViewDto.setNoticeUserVoList(userVoList);
                }
            }
            //写入提醒时间段
            List<WarningRoleTime> warningRoleTimes = warningRoleTimeBiz.queryList(WarningRoleTimeQueryDto.builder().warningRoleId(warningRoleViewDto.getId()).build());
            if (CollUtil.isNotEmpty(warningRoleTimes)) {
                long sumAreaHour = 0L;
                warningRoleTimes.sort(Comparator.comparing(WarningRoleTime::getStartTime));
                warningRoleViewDto.setTimeList(WarningRoleTimeMapper.INSTANCE.entityList2ViewDtoList(warningRoleTimes));
                for (WarningRoleTimeViewDto warningRoleTimeViewDto : warningRoleViewDto.getTimeList()) {
                    List<String> timeList = new ArrayList<>();
                    timeList.add(String.valueOf(warningRoleTimeViewDto.getStartTime().getHour()));
                    timeList.add(String.valueOf(warningRoleTimeViewDto.getEndTime().getHour()));
                    warningRoleTimeViewDto.setTimeArea(timeList);
                    //计算当前时间区间的总时长
                    sumAreaHour = sumAreaHour + LocalDateTimeUtil.between(warningRoleTimeViewDto.getStartTime().atDate(LocalDate.now()), warningRoleTimeViewDto.getEndTime().atDate(LocalDate.now()), ChronoUnit.HOURS);
                }
                warningRoleViewDto.setSumAreaHour(sumAreaHour);
            }
        }
    }
}
