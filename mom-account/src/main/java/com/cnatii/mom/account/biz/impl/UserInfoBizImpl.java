package com.cnatii.mom.account.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.account.biz.UserInfoBiz;
import com.cnatii.mom.account.dao.UserInfoDao;
import com.cnatii.mom.account.entity.UserInfo;
import com.cnatii.mom.account.mapper.UserInfoMapper;
import com.cnatii.mom.common.account.dto.add.UserInfoAddDto;
import com.cnatii.mom.common.account.dto.modify.UserInfoModifyDto;
import com.cnatii.mom.common.account.dto.query.UserInfoQueryDto;
import com.cnatii.mom.common.account.dto.view.UserInfoViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author zhuangwj
 * @since 2024-08-30
 */
@Service
public class UserInfoBizImpl extends ServiceImpl<UserInfoDao, UserInfo> implements UserInfoBiz {

    private final UserInfoDao dao;

    @Autowired(required = false)
    public UserInfoBizImpl(UserInfoDao dao) {
        this.dao = dao;
    }


    /**
     * 新增信息
     *
     * @param addUserInfoDto 新增信息
     * @return 新增信息
     */
    @Override
    public Boolean add(UserInfoAddDto addUserInfoDto) {
        UserInfo info = UserInfoMapper.INSTANCE.addDto2Entity(addUserInfoDto);
        if (addUserInfoDto.getIsAutoFillSpecial() != null && addUserInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addUserInfoDto.getIsAutoFill() != null && addUserInfoDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setSex(StringUtils.defaultString(info.getSex()));
        info.setLeavingType(StringUtils.defaultString(info.getLeavingType()));
        info.setMaritalStatus(StringUtils.defaultString(info.getMaritalStatus()));
        info.setPoliticalStatus(StringUtils.defaultString(info.getPoliticalStatus()));
        info.setIdNumber(StringUtils.defaultString(info.getIdNumber()));
        info.setContactNumber(StringUtils.defaultString(info.getContactNumber()));
        info.setNativePlace(StringUtils.defaultString(info.getNativePlace()));
        info.setNation(StringUtils.defaultString(info.getNation()));
        info.setHomeAddress(StringUtils.defaultString(info.getHomeAddress()));
        info.setGraduationSchool(StringUtils.defaultString(info.getGraduationSchool()));
        info.setMajor(StringUtils.defaultString(info.getMajor()));
        info.setEducation(StringUtils.defaultString(info.getEducation()));
        info.setAllDeptPath(StringUtils.defaultString(info.getAllDeptPath()));
        info.setJobType(StringUtils.defaultString(info.getJobType()));
        info.setJobTitle(StringUtils.defaultString(info.getJobTitle()));
        info.setDormitoryType(StringUtils.defaultString(info.getDormitoryType()));
        info.setPositionName(StringUtils.defaultString(info.getPositionName()));
        info.setHighestEducation(StringUtils.defaultString(info.getHighestEducation()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增信息
     *
     * @param addUserInfoDtoList 批量新增信息
     * @return 批量新增信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<UserInfoAddDto> addUserInfoDtoList) {
        List<UserInfo> infoList = UserInfoMapper.INSTANCE.addDtoList2Entity(addUserInfoDtoList);
        if (addUserInfoDtoList.get(0).getIsAutoFill() != null && addUserInfoDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addUserInfoDtoList.get(0).getIsAutoFillSpecial() != null && addUserInfoDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (UserInfo info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setSex(StringUtils.defaultString(info.getSex()));
            info.setLeavingType(StringUtils.defaultString(info.getLeavingType()));
            info.setMaritalStatus(StringUtils.defaultString(info.getMaritalStatus()));
            info.setPoliticalStatus(StringUtils.defaultString(info.getPoliticalStatus()));
            info.setIdNumber(StringUtils.defaultString(info.getIdNumber()));
            info.setContactNumber(StringUtils.defaultString(info.getContactNumber()));
            info.setNativePlace(StringUtils.defaultString(info.getNativePlace()));
            info.setNation(StringUtils.defaultString(info.getNation()));
            info.setHomeAddress(StringUtils.defaultString(info.getHomeAddress()));
            info.setGraduationSchool(StringUtils.defaultString(info.getGraduationSchool()));
            info.setMajor(StringUtils.defaultString(info.getMajor()));
            info.setEducation(StringUtils.defaultString(info.getEducation()));
            info.setAllDeptPath(StringUtils.defaultString(info.getAllDeptPath()));
            info.setJobType(StringUtils.defaultString(info.getJobType()));
            info.setJobTitle(StringUtils.defaultString(info.getJobTitle()));
            info.setDormitoryType(StringUtils.defaultString(info.getDormitoryType()));
            info.setPositionName(StringUtils.defaultString(info.getPositionName()));
            info.setHighestEducation(StringUtils.defaultString(info.getHighestEducation()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新信息
     *
     * @param modifyUserInfoDto 更新信息
     * @return 更新信息
     */
    @Override
    public Boolean update(UserInfoModifyDto modifyUserInfoDto) {
        UserInfo info = UserInfoMapper.INSTANCE.modifyDto2Entity(modifyUserInfoDto);
        if (modifyUserInfoDto.getIsAutoFillSpecial() != null && modifyUserInfoDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyUserInfoDto.getIsAutoFill() != null && modifyUserInfoDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(UserInfo::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserInfo::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询 信息
     *
     * @param queryUserInfoDto 查询dto
     * @return 信息
     */
    @Override
    public UserInfo queryByModel(UserInfoQueryDto queryUserInfoDto) {
        QueryWrapper<UserInfo> queryWrapper = buildQueryWrapper(queryUserInfoDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    @Override
    public UserInfo queryById(String id) {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserInfo::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询列表（不分页）
     *
     * @param queryUserInfoDto 查询dto
     * @return 列表
     */
    @Override
    public List<UserInfo> queryList(UserInfoQueryDto queryUserInfoDto) {

        // 1、查询列表信息
        List<UserInfo> infoList = dao.selectList(buildQueryWrapper(queryUserInfoDto));
        fullData(infoList);
        return infoList;
    }


    /**
     * 分页查询列表
     *
     * @param queryUserInfoDto 查询dto
     * @return 列表
     */
    @Override
    public PageInfo<UserInfoViewDto> queryUserInfoPage(UserInfoQueryDto queryUserInfoDto) {
        if (queryUserInfoDto.getIndex() != null && queryUserInfoDto.getSize() != null) {
            PageHelper.startPage(queryUserInfoDto.getIndex(), queryUserInfoDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询列表信息
        List<UserInfo> infoList = dao.selectList(buildQueryWrapper(queryUserInfoDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }
        fullData(infoList);

        PageInfo<UserInfo> srcPageInfo = new PageInfo<>(infoList);

        return UserInfoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    private static void fullData(List<UserInfo> infoList) {

        LocalDate currentDate = LocalDate.now();
        for (UserInfo userInfo : infoList) {
            //计算年龄
            if (userInfo.getBirthDate() != null) {
                Period period = Period.between(userInfo.getBirthDate(), currentDate);
                userInfo.setAge(period.getYears());
            }
            //计算工龄
            if (userInfo.getEntryDate() != null) {
                Period period = Period.between(userInfo.getEntryDate(), currentDate);
                userInfo.setSeniority(period.getYears() + "年" + period.getMonths() + "月");
            }
        }
    }


    /**
     * 组装查询条件信息
     *
     * @param queryUserInfoDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<UserInfo> buildQueryWrapper(UserInfoQueryDto queryUserInfoDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryUserInfoDto);
    }
}
