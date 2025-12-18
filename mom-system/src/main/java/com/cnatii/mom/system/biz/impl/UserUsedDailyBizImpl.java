package com.cnatii.mom.system.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.system.dto.add.UserUsedDailyAddDto;
import com.cnatii.mom.common.system.dto.query.UserUsedDailyQueryDto;
import com.cnatii.mom.common.system.dto.view.UserUsedDailyViewDto;
import com.cnatii.mom.system.biz.UserUsedDailyBiz;
import com.cnatii.mom.system.dao.UserUsedDailyDao;
import com.cnatii.mom.system.entity.UserUsedDaily;
import com.cnatii.mom.system.mapper.UserUsedDailyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
public class UserUsedDailyBizImpl extends ServiceImpl<UserUsedDailyDao, UserUsedDaily> implements UserUsedDailyBiz {

    private final UserUsedDailyDao dao;

    @Autowired(required = false)
    public UserUsedDailyBizImpl(UserUsedDailyDao dao) {
        this.dao = dao;
    }


    /**
     * 批量新增信息
     *
     * @param addUserUsedDailyDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<UserUsedDailyAddDto> addUserUsedDailyDtoList) {
        List<UserUsedDaily> infoList = UserUsedDailyMapper.INSTANCE.addDtoList2Entity(addUserUsedDailyDtoList);
        VOUtil.fillCreateListSpecial(infoList);
        for (UserUsedDaily info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setUserName(StringUtils.defaultString(info.getUserName()));
            info.setModuleName(StringUtils.defaultString(info.getModuleName()));
            info.setFunctionName(StringUtils.defaultString(info.getFunctionName()));
            info.setFunctionPath(StringUtils.defaultString(info.getFunctionPath()));
        }
        return this.saveBatch(infoList);
    }

    @Override
    public List<UserUsedDaily> querySummaryList(UserUsedDailyQueryDto queryUserUsedDailyDto) {
        // 1、查询列表信息
        return dao.selectList(buildQueryWrapperBySummary(queryUserUsedDailyDto));
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    @Override
    public List<UserUsedDaily> queryList(UserUsedDailyQueryDto queryUserUsedDailyDto) {

        // 1、查询列表信息
        return dao.selectList(buildQueryWrapper(queryUserUsedDailyDto));
    }


    /**
     * 分页查询列表
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<UserUsedDailyViewDto> queryUserUsedDailySummaryPage(UserUsedDailyQueryDto queryUserUsedDailyDto) {
        if (queryUserUsedDailyDto.getIndex() != null && queryUserUsedDailyDto.getSize() != null) {
            PageHelper.startPage(queryUserUsedDailyDto.getIndex(), queryUserUsedDailyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }
        QueryWrapper<UserUsedDaily> queryWrapper = buildQueryWrapperBySummary(queryUserUsedDailyDto);
        List<UserUsedDaily> infoList = dao.selectList(queryWrapper);
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<UserUsedDaily> srcPageInfo = new PageInfo<>(infoList);

        return UserUsedDailyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    private static final DateTimeFormatter DATE_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 组装查询条件信息
     *
     * @param queryUserUsedDailyDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<UserUsedDaily> buildQueryWrapper(UserUsedDailyQueryDto queryUserUsedDailyDto) {
        //处理时间
        if (CollUtil.isNotEmpty(queryUserUsedDailyDto.getUsedDates())) {
            String startDayDate = queryUserUsedDailyDto.getUsedDates().get(0);
            String endDayDate = queryUserUsedDailyDto.getUsedDates().get(1);

            if (StrUtil.isNotBlank(startDayDate)) {
                queryUserUsedDailyDto.setStartUsedDate(LocalDate.parse(startDayDate, DATE_TTER));
            }

            if (StrUtil.isNotBlank(endDayDate)) {
                queryUserUsedDailyDto.setEndUsedDate(LocalDate.parse(endDayDate, DATE_TTER));
            }
        }

        return QueryWrapperUtil.buildQueryWrapper(queryUserUsedDailyDto);
    }

    private QueryWrapper<UserUsedDaily> buildQueryWrapperBySummary(UserUsedDailyQueryDto queryUserUsedDailyDto) {
        QueryWrapper<UserUsedDaily> queryWrapper = buildQueryWrapper(queryUserUsedDailyDto);
        queryWrapper.select("work_no as workNo", "user_name as userName", "user_type as userType", "module_name as moduleName", "function_path", "function_name", "sum(click_frequency) as clickFrequency");
        queryWrapper.groupBy("work_no", "user_name", "user_type", "module_name", "function_path", "function_name");
        return queryWrapper;
    }
}
